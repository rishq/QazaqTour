package com.qazaqtour.app.core.domain.model

/**
 * Travel profile for routing and for the active navigation panel.
 */
enum class TravelMode {
    CAR,
    WALK,
    BIKE
}

/**
 * A ready-to-draw route between the user and a destination.
 */
data class RoutePlan(
    val points: List<RoutePoint>,
    val distanceMeters: Double,
    val durationSeconds: Double,
    val mode: TravelMode,
    val elevations: List<Double> = emptyList(),
    val steps: List<RouteStep> = emptyList()
)

/** One OSRM leg step: the maneuver at its start and the road followed for [distanceMeters]. */
data class RouteStep(
    val type: String,
    val modifier: String?,
    val name: String,
    val distanceMeters: Double,
    val exit: Int? = null
)
