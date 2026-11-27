package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.RoutePoint
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin

object RouteGeometry {

    private const val METERS_PER_DEGREE = 111_320.0

    fun distanceMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2)
        return 6_371_000.0 * 2 * atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
    }

    fun distanceMeters(a: RoutePoint, b: RoutePoint): Double =
        distanceMeters(a.lat, a.lon, b.lat, b.lon)

    fun totalLengthMeters(points: List<RoutePoint>): Double {
        if (points.size < 2) return 0.0
        var total = 0.0
        for (index in 0 until points.size - 1) {
            total += distanceMeters(points[index], points[index + 1])
        }
        return total
    }

    /**
     * Distance along the polyline of the nearest point to the fix.
     */
    fun projectProgressMeters(points: List<RoutePoint>, lat: Double, lon: Double): Double {
        if (points.size < 2) return 0.0
        val cosLat = cos(Math.toRadians(lat))
        val px = lon * METERS_PER_DEGREE * cosLat
        val py = lat * METERS_PER_DEGREE
        var bestDistanceSquared = Double.MAX_VALUE
        var bestProgress = 0.0
        var cumulative = 0.0
        for (index in 0 until points.size - 1) {
            val start = points[index]
            val end = points[index + 1]
            val ax = start.lon * METERS_PER_DEGREE * cosLat
            val ay = start.lat * METERS_PER_DEGREE
            val bx = end.lon * METERS_PER_DEGREE * cosLat
            val by = end.lat * METERS_PER_DEGREE
            val dx = bx - ax
            val dy = by - ay
            val lengthSquared = dx * dx + dy * dy
            val t = if (lengthSquared == 0.0) {
                0.0
            } else {
                (((px - ax) * dx + (py - ay) * dy) / lengthSquared).coerceIn(0.0, 1.0)
            }
            val qx = ax + t * dx
            val qy = ay + t * dy
            val distanceSquared = (px - qx).pow(2) + (py - qy).pow(2)
            val segmentLength = distanceMeters(start, end)
            if (distanceSquared < bestDistanceSquared) {
                bestDistanceSquared = distanceSquared
                bestProgress = cumulative + t * segmentLength
            }
            cumulative += segmentLength
        }
        return bestProgress
    }

    fun bearingDegrees(
        fromLat: Double,
        fromLon: Double,
        toLat: Double,
        toLon: Double
    ): Float {
        val dLon = Math.toRadians(toLon - fromLon)
        val y = sin(dLon) * cos(Math.toRadians(toLat))
        val x = cos(Math.toRadians(fromLat)) * sin(Math.toRadians(toLat)) -
            sin(Math.toRadians(fromLat)) * cos(Math.toRadians(toLat)) * cos(dLon)
        return ((Math.toDegrees(atan2(y, x)) + 360.0) % 360.0).toFloat()
    }

    /**
     * Keeps the first and last point and caps the count so a free elevation endpoint stays within its limit.
     */
    fun sampleForElevation(points: List<RoutePoint>, maxSamples: Int = 90): List<RoutePoint> {
        if (points.size < 2) return emptyList()
        val step = ((points.size + maxSamples - 1) / maxSamples).coerceAtLeast(1)
        val sampled = points.filterIndexed { index, _ -> index % step == 0 }
        return if (sampled.last() != points.last()) sampled + points.last() else sampled
    }
}
