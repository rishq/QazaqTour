package com.qazaqtour.app.core.domain.model

import kotlinx.serialization.Serializable

/**
 * Geographic regions of Kazakhstan covered by QazaqTour.
 */
@Serializable
enum class Region {
    ALMATY,
    KOLSAY,
    BURABAY,
    MANGYSTAU,
    EAST_KZ,
    SOUTH_KZ
}

/**
 * Route difficulty levels suitable for tourists and hikers.
 */
@Serializable
enum class Difficulty {
    EASY,
    MODERATE,
    HARD
}

/**
 * National park and mountain infrastructure status.
 * Addresses key pain points of Kazakhstan tourism (cell coverage, sanitary zones, eco-fees).
 */
@Serializable
data class ParkInfrastructure(
    val hasCellSignal: Boolean,
    val hasRestrooms: Boolean,
    val hasWaterSource: Boolean,
    val ecoFeeKzt: Int,
    val offlineReady: Boolean
)

@Serializable
data class RoutePoint(
    val lat: Double,
    val lon: Double,
    val ele: Double
)

/**
 * Core hiking trail domain entity.
 */
@Serializable
data class Trail(
    val id: String,
    val name: String,
    val region: Region,
    val difficulty: Difficulty,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationMinutes: Int,
    val description: String,
    val imageResName: String,
    val gpxAssetPath: String,
    val startLat: Double = 43.1333,
    val startLon: Double = 76.9455,
    val imageUrls: List<String> = emptyList(),
    val routePoints: List<RoutePoint> = emptyList(),
    val infrastructure: ParkInfrastructure,
    val isSavedOffline: Boolean = false
)

/**
 * Geographical coordinate fix captured by GPS.
 */
@Serializable
data class GeoPoint(
    val latitude: Double,
    val longitude: Double,
    val altitudeMeters: Double,
    val accuracyMeters: Float,
    val timestampMillis: Long
)

/**
 * Real-time active tracking metrics for distance and smoothed elevation.
 */
@Serializable
data class TrackMetrics(
    val distanceMeters: Double = 0.0,
    val elevationGainMeters: Double = 0.0
)

/**
 * Completed hike saved to the user's hiking passport / history.
 */
@Serializable
data class RecordedTrack(
    val id: Long = 0,
    val title: String,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationSeconds: Long,
    val startedAtMillis: Long,
    val geoPoints: List<GeoPoint>
)

/**
 * Citizen science eco-report (litter or infrastructure damage) with geo-tag.
 */
@Serializable
data class EcoReport(
    val id: Long = 0,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val note: String,
    val timestampMillis: Long
)

/**
 * Point of interest on the trail map.
 */
@Serializable
data class MapPoi(
    val id: String,
    val name: String,
    val category: String, // "WATER", "RESTROOM", "CELL_ZONE", "VIEWPOINT"
    val latitude: Double,
    val longitude: Double
)
