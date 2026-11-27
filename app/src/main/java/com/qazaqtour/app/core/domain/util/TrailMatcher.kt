package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Trail

object TrailMatcher {

    private const val MAX_DISTANCE_METERS = 1500.0

    fun suggest(startLat: Double, startLon: Double, trails: List<Trail>): Trail? {
        if (trails.isEmpty()) return null

        var closestTrail: Trail? = null
        var minDistance = Double.MAX_VALUE

        for (trail in trails) {
            val dist = GeoMath.haversineMeters(startLat, startLon, trail.startLat, trail.startLon)
            if (dist <= MAX_DISTANCE_METERS && dist < minDistance) {
                minDistance = dist
                closestTrail = trail
            }
        }

        return closestTrail
    }

}
