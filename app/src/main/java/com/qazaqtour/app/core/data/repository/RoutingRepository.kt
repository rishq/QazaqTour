package com.qazaqtour.app.core.data.repository

import com.qazaqtour.app.core.data.remote.RoutingApi
import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.RouteStep
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.domain.util.RouteGeometry
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

class RoutingRepository(
    private val routingApi: RoutingApi
) {
    suspend fun route(
        fromLat: Double,
        fromLon: Double,
        toLat: Double,
        toLon: Double,
        mode: TravelMode
    ): Result<RoutePlan> = withContext(Dispatchers.IO) {
        try {
            val server = when (mode) {
                TravelMode.CAR -> "car"
                TravelMode.WALK -> "foot"
                TravelMode.BIKE -> "bike"
            }
            val coordinates = String.format(
                Locale.US,
                "%.6f,%.6f;%.6f,%.6f",
                fromLon,
                fromLat,
                toLon,
                toLat
            )
            val response = routingApi.route(server = server, coordinates = coordinates)
            val route = response.routes.firstOrNull()
            if (response.code != "Ok" || route == null) {
                return@withContext Result.failure(
                    IllegalStateException(response.message ?: response.code)
                )
            }
            val points = route.geometry?.coordinates.orEmpty().mapNotNull { coordinate ->
                if (coordinate.size < 2) null
                else RoutePoint(lat = coordinate[1], lon = coordinate[0], ele = 0.0)
            }
            if (points.size < 2) {
                return@withContext Result.failure(IllegalStateException("Empty route geometry"))
            }
            Result.success(
                RoutePlan(
                    points = points,
                    distanceMeters = route.distance,
                    durationSeconds = route.duration,
                    mode = mode,
                    steps = route.legs.flatMap { it.steps }.map {
                        RouteStep(it.maneuver.type, it.maneuver.modifier, it.name, it.distance, it.maneuver.exit)
                    }
                )
            )
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Throwable) {
            Result.failure(exception)
        }
    }

    /**
     * Samples up to 90 points so the free elevation endpoint stays within its limit.
     */
    suspend fun elevationProfile(points: List<RoutePoint>): List<Double> = withContext(Dispatchers.IO) {
        val sampled = RouteGeometry.sampleForElevation(points)
        if (sampled.size < 2) return@withContext emptyList()
        val latitudes = sampled.joinToString(",") { String.format(Locale.US, "%.6f", it.lat) }
        val longitudes = sampled.joinToString(",") { String.format(Locale.US, "%.6f", it.lon) }
        try {
            routingApi.elevation(latitudes, longitudes).elevation
        } catch (exception: CancellationException) {
            throw exception
        } catch (_: Throwable) {
            emptyList()
        }
    }
}
