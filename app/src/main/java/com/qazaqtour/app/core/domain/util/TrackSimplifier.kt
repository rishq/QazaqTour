package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlin.math.cos
import kotlin.math.hypot

object TrackSimplifier {

    fun simplify(points: List<GeoPoint>, toleranceMeters: Double = 5.0, maxPoints: Int = 1500): List<GeoPoint> {
        if (points.size <= 2) return points
        var currentTol = toleranceMeters
        var simplified = rdp(points, currentTol)
        while (simplified.size > maxPoints && currentTol < 100.0) {
            currentTol *= 1.5
            simplified = rdp(points, currentTol)
        }
        return simplified
    }

    private fun rdp(points: List<GeoPoint>, epsilon: Double): List<GeoPoint> {
        if (points.size < 3) return points

        var maxDist = 0.0
        var index = 0
        val first = points.first()
        val last = points.last()

        for (i in 1 until points.size - 1) {
            val dist = perpendicularDistance(points[i], first, last)
            if (dist > maxDist) {
                maxDist = dist
                index = i
            }
        }

        return if (maxDist > epsilon) {
            val left = rdp(points.subList(0, index + 1), epsilon)
            val right = rdp(points.subList(index, points.size), epsilon)
            left.dropLast(1) + right
        } else {
            listOf(first, last)
        }
    }

    private fun perpendicularDistance(p: GeoPoint, a: GeoPoint, b: GeoPoint): Double {
        val latRad = Math.toRadians((a.latitude + b.latitude) / 2.0)
        val ax = a.longitude * 111320.0 * cos(latRad)
        val ay = a.latitude * 110540.0
        val bx = b.longitude * 111320.0 * cos(latRad)
        val by = b.latitude * 110540.0
        val px = p.longitude * 111320.0 * cos(latRad)
        val py = p.latitude * 110540.0

        val dx = bx - ax
        val dy = by - ay
        val lengthSq = dx * dx + dy * dy
        if (lengthSq == 0.0) {
            return hypot(px - ax, py - ay)
        }

        val t = ((px - ax) * dx + (py - ay) * dy) / lengthSq
        val clampedT = t.coerceIn(0.0, 1.0)
        val projX = ax + clampedT * dx
        val projY = ay + clampedT * dy
        return hypot(px - projX, py - projY)
    }
}
