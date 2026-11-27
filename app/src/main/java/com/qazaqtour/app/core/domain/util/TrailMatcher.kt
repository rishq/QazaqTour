package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Trail
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

object TrailMatcher {

    private const val MAX_DISTANCE_METERS = 1500.0

    fun suggest(startLat: Double, startLon: Double, trails: List<Trail>): Trail? {
        if (trails.isEmpty()) return null

        var closestTrail: Trail? = null
        var minDistance = Double.MAX_VALUE

        for (trail in trails) {
            val dist = haversineMeters(startLat, startLon, trail.startLat, trail.startLon)
            if (dist <= MAX_DISTANCE_METERS && dist < minDistance) {
                minDistance = dist
                closestTrail = trail
            }
        }

        return closestTrail
    }

    private fun haversineMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val rLat1 = Math.toRadians(lat1)
        val rLon1 = Math.toRadians(lon1)
        val rLat2 = Math.toRadians(lat2)
        val rLon2 = Math.toRadians(lon2)

        val dLat = rLat2 - rLat1
        val dLon = rLon2 - rLon1

        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(rLat1) * cos(rLat2) *
            sin(dLon / 2) * sin(dLon / 2)

        val c = 2 * asin(sqrt(a))
        return 6371000.0 * c
    }
}
