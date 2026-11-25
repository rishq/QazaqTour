package com.qazaqtour.app.feature.tracker

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.util.TrackMetricsCalculator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Foreground Service that records mountain GPS tracks even with device locked in backpack.
 */
class TrackingForegroundService : Service() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val calculator = TrackMetricsCalculator()

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notification = buildNotification("Запись горного трека активна...")
        startForeground(NOTIFICATION_ID, notification)
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "QazaqTour GPS Tracking",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Уведомления о непрерывной фоновой записи горного маршрута"
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(text: String): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("QazaqTour Трекер")
            .setContentText(text)
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
            .setOngoing(true)
            .build()
    }

    companion object {
        const val CHANNEL_ID = "qazaqtour_tracking_channel"
        const val NOTIFICATION_ID = 1001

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
