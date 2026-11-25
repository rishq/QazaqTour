package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.TrackMetrics
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Calculates cumulative hiking distance and smoothed elevation gain from raw GPS updates.
 *
 * Applies horizontal accuracy filtering and vertical hysteresis to prevent barometer-free
 * GPS altitude drift from inflating elevation metrics on mountain trails.
 *
 * @property maxAccuracyMeters Upper bound of acceptable GPS accuracy radius. Points with worse accuracy are ignored.
 * @property minStepMeters Minimum displacement required to register movement and filter stationary drift.
 * @property elevationHysteresisMeters Deadband threshold to filter GPS altitude noise.
 */
class TrackMetricsCalculator(
    private val maxAccuracyMeters: Float = 25f,
    private val minStepMeters: Double = 2.0,
    private val elevationHysteresisMeters: Double = 3.0
) {
    private var lastAccepted: GeoPoint? = null
    private var lastElevationAnchor: Double? = null
    private var currentMetrics = TrackMetrics()

    /**
     * Ingests a new GPS fix and returns updated session metrics.
     *
     * @param point Raw location fix captured by the foreground tracking service.
     * @return Immutable snapshot of total distance and elevation gain in meters.
     */
    fun processPoint(point: GeoPoint): TrackMetrics {
        if (point.accuracyMeters > maxAccuracyMeters) return currentMetrics

        val previous = lastAccepted
        if (previous == null) {
            lastAccepted = point
            lastElevationAnchor = point.altitudeMeters
            return currentMetrics
        }

        val stepDistance = haversineMeters(previous, point)
        if (stepDistance < minStepMeters) return currentMetrics

        val anchor = lastElevationAnchor ?: point.altitudeMeters
        val altDelta = point.altitudeMeters - anchor
        val addedElevation = if (altDelta >= elevationHysteresisMeters) {
            lastElevationAnchor = point.altitudeMeters
            altDelta
        } else {
            if (altDelta <= -elevationHysteresisMeters) {
                lastElevationAnchor = point.altitudeMeters
            }
            0.0
        }

        lastAccepted = point
        currentMetrics = TrackMetrics(
            distanceMeters = currentMetrics.distanceMeters + stepDistance,
            elevationGainMeters = currentMetrics.elevationGainMeters + addedElevation
        )
        return currentMetrics
    }

    fun reset() {
        lastAccepted = null
        lastElevationAnchor = null
        currentMetrics = TrackMetrics()
    }

    private fun haversineMeters(a: GeoPoint, b: GeoPoint): Double {
        val earthRadius = 6_371_000.0
        val dLat = Math.toRadians(b.latitude - a.latitude)
        val dLon = Math.toRadians(b.longitude - a.longitude)
        val lat1 = Math.toRadians(a.latitude)
        val lat2 = Math.toRadians(b.latitude)
        val h = sin(dLat / 2) * sin(dLat / 2) +
            cos(lat1) * cos(lat2) *
            sin(dLon / 2) * sin(dLon / 2)
        return 2 * earthRadius * asin(sqrt(h))
    }
}
