package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.RouteStep
import kotlin.math.cos
import kotlin.math.hypot

data class NavProgress(
    val remainingMeters: Double,
    val remainingSeconds: Double,
    /** Next turn, or null when only the arrival is left. */
    val nextStep: RouteStep?,
    val distanceToNextMeters: Double,
    val nextStepIndex: Int,
    val offRoute: Boolean,
    val arrived: Boolean
)

/** Tracks progress of GPS fixes along one route. One instance per route; not thread safe. */
class NavigationEngine(private val route: RoutePlan) {

    private val points: List<RoutePoint> = route.points
    private val cumulative = DoubleArray(points.size).also {
        for (i in 1 until points.size) it[i] = it[i - 1] + RouteGeometry.distanceMeters(points[i - 1], points[i])
    }
    private val length = cumulative.lastOrNull() ?: 0.0

    /** Distance along the polyline at which each step's maneuver happens. */
    private val stepOffsets: DoubleArray = run {
        val total = route.steps.sumOf { it.distanceMeters }
        val scale = if (total > 0.0) length / total else 1.0
        var along = 0.0
        DoubleArray(route.steps.size) { i -> along.also { along += route.steps[i].distanceMeters * scale } }
    }

    private var progress = 0.0
    private var offRouteFixes = 0

    fun update(lat: Double, lon: Double, accuracyMeters: Float): NavProgress {
        val tolerance = maxOf(OFF_ROUTE_METERS, accuracyMeters * 1.5)
        // Search near the last position first so loops and out-and-back routes do not jump.
        var match = project(lat, lon, progress - 100.0, progress + 500.0)
        if (match.second > tolerance) match = project(lat, lon, 0.0, length)

        if (match.second > tolerance) {
            offRouteFixes++
        } else {
            offRouteFixes = 0
            progress = match.first
        }

        val remaining = (length - progress).coerceAtLeast(0.0)
        val next = route.steps.indices.firstOrNull {
            stepOffsets[it] > progress + 5.0 && route.steps[it].isTurn()
        }
        return NavProgress(
            remainingMeters = remaining,
            remainingSeconds = if (length > 0.0) route.durationSeconds * remaining / length else 0.0,
            nextStep = next?.let { route.steps[it] },
            distanceToNextMeters = next?.let { stepOffsets[it] - progress } ?: remaining,
            nextStepIndex = next ?: route.steps.size,
            offRoute = offRouteFixes >= OFF_ROUTE_FIXES,
            arrived = remaining <= ARRIVAL_METERS && match.second <= tolerance
        )
    }

    /** Returns (distance along route, distance from route) of the closest point within the window. */
    private fun project(lat: Double, lon: Double, from: Double, to: Double): Pair<Double, Double> {
        val kx = METERS_PER_DEGREE * cos(Math.toRadians(lat))
        var bestAlong = progress
        var best = Double.MAX_VALUE
        for (i in 0 until points.size - 1) {
            if (cumulative[i + 1] < from || cumulative[i] > to) continue
            val ax = (points[i].lon - lon) * kx
            val ay = (points[i].lat - lat) * METERS_PER_DEGREE
            val dx = (points[i + 1].lon - points[i].lon) * kx
            val dy = (points[i + 1].lat - points[i].lat) * METERS_PER_DEGREE
            val squared = dx * dx + dy * dy
            val t = if (squared == 0.0) 0.0 else (-(ax * dx + ay * dy) / squared).coerceIn(0.0, 1.0)
            val distance = hypot(ax + t * dx, ay + t * dy)
            if (distance < best) {
                best = distance
                bestAlong = cumulative[i] + t * (cumulative[i + 1] - cumulative[i])
            }
        }
        return bestAlong to best
    }

    private fun RouteStep.isTurn(): Boolean = when (type) {
        "depart", "arrive", "notification" -> false
        "new name", "continue" -> modifier != null && modifier != "straight"
        else -> true
    }

    private companion object {
        const val METERS_PER_DEGREE = 111_320.0
        const val OFF_ROUTE_METERS = 40.0
        const val OFF_ROUTE_FIXES = 3
        const val ARRIVAL_METERS = 25.0
    }
}
