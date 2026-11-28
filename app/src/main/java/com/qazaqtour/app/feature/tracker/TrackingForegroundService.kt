package com.qazaqtour.app.feature.tracker

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import com.qazaqtour.app.R
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Foreground Service that records real mountain GPS fixes via FusedLocationProviderClient
 * even when the device screen is locked in a backpack.
 */
class TrackingForegroundService : Service() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var locationCallback: LocationCallback? = null
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private lateinit var restore: Job
    private var latestStartId = 0

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        createNotificationChannel()
        // The disk read runs on IO; every command waits for it before touching the session.
        restore = serviceScope.launch { restoreSession(applicationContext) }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val title = intent?.getStringExtra(EXTRA_TITLE) ?: getString(R.string.tracker_service_title)
        val activeText = intent?.getStringExtra(EXTRA_TEXT) ?: getString(R.string.tracker_service_active)
        val pausedText = intent?.getStringExtra(EXTRA_PAUSED_TEXT) ?: getString(R.string.tracker_service_paused)

        // startForeground() stays synchronous. Work that depends on the restored session
        // runs afterwards, and only if no newer command has arrived.
        latestStartId = startId
        when (intent?.action) {
            ACTION_STOP -> {
                stopLocationUpdates()
                serviceScope.launch {
                    restore.join()
                    _sessionPaused.value = false
                    persist().join()
                    if (latestStartId != startId) return@launch
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    stopSelf(startId)
                }
                return START_NOT_STICKY
            }
            ACTION_PAUSE -> {
                _sessionPaused.value = true
                stopLocationUpdates()
                // PAUSE arrives via startForegroundService(); startForeground() must be called
                // again or the system kills the app if the service was (re)created for it.
                val inForeground = enterForeground(pausedText, title)
                serviceScope.launch {
                    restore.join()
                    if (latestStartId != startId) return@launch
                    _sessionPaused.value = true
                    persist().join()
                    if (!inForeground) stopSelf(startId)
                }
                return START_STICKY
            }
            else -> {
                if (!enterForeground(activeText, title)) {
                    // Background restarts of a location FGS are blocked on Android 12+.
                    stopSelf()
                    return START_NOT_STICKY
                }
                serviceScope.launch {
                    restore.join()
                    if (latestStartId != startId) return@launch
                    // A sticky restart with no explicit action must not silently resume a paused recording.
                    if (intent == null && _sessionPaused.value) {
                        enterForeground(pausedText, title)
                    } else {
                        _sessionPaused.value = false
                        startLocationUpdates()
                    }
                }
                return START_STICKY
            }
        }
    }

    private fun persist(): Job =
        TrackingSessionStore.save(this) { _recordedPoints.value to _sessionPaused.value }

    @SuppressLint("MissingPermission")
    private fun startLocationUpdates() {
        if (locationCallback != null) return

        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 3000L)
            .setMinUpdateIntervalMillis(2000L)
            .setMinUpdateDistanceMeters(2f)
            .build()

        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val now = System.currentTimeMillis()
                for (location in result.locations) {
                    // Cached fixes from FusedLocationProvider must not anchor a new track.
                    if (location.time <= 0L || now - location.time > 10_000L) continue
                    if (!location.hasAltitude()) continue
                    val lat = location.latitude
                    val lon = location.longitude
                    val alt = location.altitude
                    if (!lat.isFinite() || !lon.isFinite() || !alt.isFinite()) continue
                    val point = GeoPoint(
                        latitude = lat,
                        longitude = lon,
                        altitudeMeters = alt,
                        accuracyMeters = location.accuracy,
                        timestampMillis = location.time
                    )
                    addFix(point)
                }
            }
        }
        locationCallback = callback
        runCatching {
            fusedLocationClient.requestLocationUpdates(
                request,
                callback,
                Looper.getMainLooper()
            )
        }
    }

    private fun addFix(point: GeoPoint) {
        addPoint(point)
        if (_recordedPoints.value.size % 5 == 0) persist()
    }

    private fun stopLocationUpdates() {
        locationCallback?.let {
            fusedLocationClient.removeLocationUpdates(it)
        }
        locationCallback = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        stopLocationUpdates()
        serviceScope.cancel()
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                getString(R.string.tracker_service_channel_name),
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = getString(R.string.tracker_service_channel_desc)
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun enterForeground(text: String, title: String): Boolean = runCatching {
        ServiceCompat.startForeground(
            this, NOTIFICATION_ID, buildNotification(text, title),
            ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
        )
    }.isSuccess

    private fun buildNotification(text: String, title: String = "QazaqTour Tracker"): Notification {
        val openApp = packageManager.getLaunchIntentForPackage(packageName)?.let {
            PendingIntent.getActivity(this, 0, it, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        }
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
            .setContentIntent(openApp)
            .setOngoing(true)
            .build()
    }

    companion object {
        const val CHANNEL_ID = "qazaqtour_tracking_channel"
        const val NOTIFICATION_ID = 1001
        const val ACTION_START = "com.qazaqtour.app.ACTION_START_TRACKING"
        const val ACTION_PAUSE = "com.qazaqtour.app.ACTION_PAUSE_TRACKING"
        const val ACTION_STOP = "com.qazaqtour.app.ACTION_STOP_TRACKING"

        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_TEXT = "extra_text"
        const val EXTRA_PAUSED_TEXT = "extra_paused_text"

        private val _recordedPoints = MutableStateFlow<List<GeoPoint>>(emptyList())
        val recordedPoints: StateFlow<List<GeoPoint>> = _recordedPoints.asStateFlow()

        fun addPoint(point: GeoPoint) {
            _recordedPoints.value = _recordedPoints.value + point
        }

        private val _sessionPaused = MutableStateFlow(false)
        /** Whether the current (possibly restored) session is paused. */
        val sessionPaused: StateFlow<Boolean> = _sessionPaused.asStateFlow()

        fun snapshotPoints(): List<GeoPoint> = _recordedPoints.value

        /** Bumped by [clearPoints] so a read that started earlier cannot bring old points back. */
        private var generation = 0

        /** Reloads a session persisted before process death; no-op if one is already in memory. */
        suspend fun restoreSession(context: Context) {
            if (_recordedPoints.value.isNotEmpty()) return
            val before = generation
            val (points, paused) = TrackingSessionStore.load(context) ?: return
            if (generation != before || _recordedPoints.value.isNotEmpty()) return
            _recordedPoints.value = points
            _sessionPaused.value = paused
        }

        fun clearPoints(context: Context? = null) {
            generation++
            _recordedPoints.value = emptyList()
            _sessionPaused.value = false
            if (context != null) TrackingSessionStore.clear(context)
        }

        fun stopService(context: Context) {
            clearPoints(context)
            runCatching {
                val stopIntent = Intent(context, TrackingForegroundService::class.java).apply {
                    action = ACTION_STOP
                }
                context.stopService(stopIntent)
            }
        }
    }
}
