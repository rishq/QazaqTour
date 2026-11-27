package com.qazaqtour.app.feature.tracker

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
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

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val title = intent?.getStringExtra(EXTRA_TITLE) ?: "QazaqTour Tracker"
        val activeText = intent?.getStringExtra(EXTRA_TEXT) ?: "Track recording active..."
        val pausedText = intent?.getStringExtra(EXTRA_PAUSED_TEXT) ?: "Track recording paused"

        when (intent?.action) {
            ACTION_STOP -> {
                stopLocationUpdates()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_PAUSE -> {
                stopLocationUpdates()
                updateNotification(pausedText, title)
                return START_STICKY
            }
            else -> {
                val notification = buildNotification(activeText, title)
                startForeground(NOTIFICATION_ID, notification)
                startLocationUpdates()
                return START_STICKY
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun startLocationUpdates() {
        if (locationCallback != null) return

        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 3000L)
            .setMinUpdateIntervalMillis(2000L)
            .setMinUpdateDistanceMeters(2f)
            .build()

        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                for (location in result.locations) {
                    val point = GeoPoint(
                        latitude = location.latitude,
                        longitude = location.longitude,
                        altitudeMeters = if (location.hasAltitude()) location.altitude else 0.0,
                        accuracyMeters = location.accuracy,
                        timestampMillis = location.time
                    )
                    addPoint(point)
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

    private fun stopLocationUpdates() {
        locationCallback?.let {
            fusedLocationClient.removeLocationUpdates(it)
        }
        locationCallback = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        stopLocationUpdates()
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "QazaqTour GPS Tracking",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Background GPS route recording notifications"
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun updateNotification(text: String, title: String = "QazaqTour Tracker") {
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(NOTIFICATION_ID, buildNotification(text, title))
    }

    private fun buildNotification(text: String, title: String = "QazaqTour Tracker"): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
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

        fun clearPoints() {
            _recordedPoints.value = emptyList()
        }
    }
}
