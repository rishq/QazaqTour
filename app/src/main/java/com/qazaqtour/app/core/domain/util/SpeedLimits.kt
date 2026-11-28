package com.qazaqtour.app.core.domain.util

import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt

/** A road with an explicit OSM `maxspeed` tag. */
data class SpeedLimitWay(val limitKmh: Int, val geometry: List<Pair<Double, Double>>)

object SpeedLimits {

    /** Only explicit numbers count. Zone codes such as `RU:urban` are not guessed. */
    fun parseKmh(tag: String?): Int? {
        val value = tag?.trim() ?: return null
        val mph = value.endsWith("mph")
        val number = value.removeSuffix("mph").removeSuffix("km/h").trim().toIntOrNull() ?: return null
        if (number !in 1..200) return null
        return if (mph) (number * 1.609344).roundToInt() else number
    }

    /** Limit of the closest way within 20 m that runs along [heading] (either direction). */
    fun match(ways: List<SpeedLimitWay>, lat: Double, lon: Double, heading: Float): Int? {
        val ky = 111_320.0
        val kx = ky * cos(Math.toRadians(lat))
        var best = 20.0
        var limit: Int? = null
        for (way in ways) {
            for (i in 0 until way.geometry.size - 1) {
                val (aLat, aLon) = way.geometry[i]
                val (bLat, bLon) = way.geometry[i + 1]
                val ax = (aLon - lon) * kx
                val ay = (aLat - lat) * ky
                val dx = (bLon - aLon) * kx
                val dy = (bLat - aLat) * ky
                val squared = dx * dx + dy * dy
                if (squared == 0.0) continue
                val t = (-(ax * dx + ay * dy) / squared).coerceIn(0.0, 1.0)
                val distance = hypot(ax + t * dx, ay + t * dy)
                if (distance > best) continue
                val segmentBearing = RouteGeometry.bearingDegrees(aLat, aLon, bLat, bLon)
                val off = abs(heading - segmentBearing) % 180f
                if (minOf(off, 180f - off) > 35f) continue
                best = distance
                limit = way.limitKmh
            }
        }
        return limit
    }
}
