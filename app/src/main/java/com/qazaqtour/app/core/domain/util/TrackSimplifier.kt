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

        val keep = BooleanArray(points.size)
        keep[0] = true
        keep[points.lastIndex] = true
        val pending = ArrayDeque<Pair<Int, Int>>()
        pending.addLast(0 to points.lastIndex)
        while (pending.isNotEmpty()) {
            val (start, end) = pending.removeLast()
            if (end - start < 2) continue
            val segment = ProjectedSegment(points[start], points[end])
            var maxDist = 0.0
            var splitIndex = -1
            for (i in start + 1 until end) {
                val dist = segment.distanceTo(points[i])
                if (dist > maxDist) {
                    maxDist = dist
                    splitIndex = i
                }
            }
            if (splitIndex >= 0 && maxDist > epsilon) {
                keep[splitIndex] = true
                pending.addLast(start to splitIndex)
                pending.addLast(splitIndex to end)
            }
        }
        return points.filterIndexed { index, _ -> keep[index] }
    }

    // Project each segment once. Keep the multiplication order for points near the tolerance.
    private class ProjectedSegment(a: GeoPoint, b: GeoPoint) {
        private val longitudeFactor = cos(Math.toRadians((a.latitude + b.latitude) / 2.0))
        private val ax = a.longitude * 111320.0 * longitudeFactor
        private val ay = a.latitude * 110540.0
        private val dx = b.longitude * 111320.0 * longitudeFactor - ax
        private val dy = b.latitude * 110540.0 - ay
        private val lengthSq = dx * dx + dy * dy

        fun distanceTo(p: GeoPoint): Double {
            val px = p.longitude * 111320.0 * longitudeFactor
            val py = p.latitude * 110540.0
            if (lengthSq == 0.0) return hypot(px - ax, py - ay)

            val t = ((px - ax) * dx + (py - ay) * dy) / lengthSq
            val clampedT = t.coerceIn(0.0, 1.0)
            return hypot(px - (ax + clampedT * dx), py - (ay + clampedT * dy))
        }
    }
}
