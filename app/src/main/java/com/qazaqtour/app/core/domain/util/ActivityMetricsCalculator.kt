package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class ActivityMetrics(
    val distanceMeters: Double = 0.0,
    val elevationGainMeters: Double = 0.0,
    val movingTimeSeconds: Long = 0L,
    val maxAltitudeMeters: Double? = null,
    val minAltitudeMeters: Double? = null,
    val avgSpeedMps: Double = 0.0
)

class ActivityMetricsCalculator(
    private val maxAccuracyMeters: Float = 25f,
    private val minStepMeters: Double = 2.0,
    private val elevationHysteresisMeters: Double = 3.0,
    private val minMovingSpeedMps: Double = 0.3,
    private val maxMovingSegmentSeconds: Long = 120L
) {

    fun calculate(points: List<GeoPoint>, durationSeconds: Long = 0L): ActivityMetrics {
        val validPoints = points.filter { it.accuracyMeters <= maxAccuracyMeters }
        if (validPoints.size < 2) {
            val singleAlt = validPoints.firstOrNull()?.altitudeMeters
            return ActivityMetrics(
                distanceMeters = 0.0,
                elevationGainMeters = 0.0,
                movingTimeSeconds = 0L,
                maxAltitudeMeters = singleAlt,
                minAltitudeMeters = singleAlt,
                avgSpeedMps = 0.0
            )
        }

        var totalDistance = 0.0
        var totalElevationGain = 0.0
        var totalMovingSeconds = 0L
        var movingDistance = 0.0

        var maxAlt = validPoints.first().altitudeMeters
        var minAlt = validPoints.first().altitudeMeters

        var lastAccepted: GeoPoint? = null
        var lastElevationAnchor: Double? = null

        for (pt in validPoints) {
            if (pt.altitudeMeters > maxAlt) maxAlt = pt.altitudeMeters
            if (pt.altitudeMeters < minAlt) minAlt = pt.altitudeMeters

            val prev = lastAccepted
            if (prev == null) {
                lastAccepted = pt
                lastElevationAnchor = pt.altitudeMeters
                continue
            }

            val stepDist = haversineMeters(prev, pt)
            if (stepDist < minStepMeters) {
                continue
            }

            // Elevation calculation with hysteresis
            val anchor = lastElevationAnchor ?: pt.altitudeMeters
            val altDelta = pt.altitudeMeters - anchor
            if (altDelta >= elevationHysteresisMeters) {
                lastElevationAnchor = pt.altitudeMeters
                totalElevationGain += altDelta
            } else if (altDelta <= -elevationHysteresisMeters) {
                lastElevationAnchor = pt.altitudeMeters
            }

            totalDistance += stepDist

            // Moving time check
            val dtMillis = pt.timestampMillis - prev.timestampMillis
            val dtSeconds = if (dtMillis > 0L) dtMillis / 1000L else 0L
            if (dtSeconds in 1L..maxMovingSegmentSeconds) {
                val speedMps = stepDist / dtSeconds.toDouble()
                if (speedMps >= minMovingSpeedMps) {
                    totalMovingSeconds += dtSeconds
                    movingDistance += stepDist
                }
            }

            lastAccepted = pt
        }

        val avgSpeed = if (totalMovingSeconds > 0) movingDistance / totalMovingSeconds else 0.0

        return ActivityMetrics(
            distanceMeters = totalDistance,
            elevationGainMeters = totalElevationGain,
            movingTimeSeconds = totalMovingSeconds,
            maxAltitudeMeters = maxAlt,
            minAltitudeMeters = minAlt,
            avgSpeedMps = avgSpeed
        )
    }

    private fun haversineMeters(p1: GeoPoint, p2: GeoPoint): Double {
        val lat1 = Math.toRadians(p1.latitude)
        val lon1 = Math.toRadians(p1.longitude)
        val lat2 = Math.toRadians(p2.latitude)
        val lon2 = Math.toRadians(p2.longitude)

        val dLat = lat2 - lat1
        val dLon = lon2 - lon1

        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(lat1) * cos(lat2) *
            sin(dLon / 2) * sin(dLon / 2)

        val c = 2 * asin(sqrt(a))
        return 6371000.0 * c
    }
}
