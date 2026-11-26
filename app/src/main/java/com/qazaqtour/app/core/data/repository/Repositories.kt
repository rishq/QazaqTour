package com.qazaqtour.app.core.data.repository

import android.content.Context
import com.qazaqtour.app.core.data.local.EcoReportEntity
import com.qazaqtour.app.core.data.local.RecordedTrackEntity
import com.qazaqtour.app.core.data.local.TrackDao
import com.qazaqtour.app.core.data.local.TrailDao
import com.qazaqtour.app.core.data.local.TrailEntity
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.RecordedTrack
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

class TrailRepository(
    private val context: Context,
    private val trailDao: TrailDao,
    private val overpassApi: OverpassApi
) {
    private val json = Json { ignoreUnknownKeys = true }

    val allTrails: Flow<List<Trail>> = trailDao.getAllTrails().map { list ->
        list.map { it.toDomain() }.sortedBy { trail ->
            when {
                trail.id.startsWith("osm-") -> 1
                trail.id.startsWith("user-") -> 2
                else -> 0
            }
        }
    }

    val savedTrails: Flow<List<Trail>> = trailDao.getSavedTrails().map { list ->
        list.map { it.toDomain() }
    }

    suspend fun getTrailById(id: String): Trail? = withContext(Dispatchers.IO) {
        trailDao.getTrailById(id)?.toDomain()
    }

    suspend fun toggleSavedOffline(id: String, saved: Boolean) = withContext(Dispatchers.IO) {
        trailDao.updateSavedStatus(id, saved)
    }

    suspend fun seedDatabaseIfEmpty() = withContext(Dispatchers.IO) {
        val existing = trailDao.getAllTrails().first()
        if (existing.isEmpty()) {
            val jsonString = context.assets.open("data/trails_seed.json")
                .bufferedReader()
                .use { it.readText() }
            val seedTrails: List<Trail> = json.decodeFromString(jsonString)
            trailDao.insertAll(seedTrails.map { TrailEntity.fromDomain(it) })
        }
    }

    /**
     * Discovers additional real hiking trails from OpenStreetMap Overpass API
     * for the given Kazakhstan region and caches them into Room for offline use.
     */
    suspend fun discoverTrailsFromOsm(region: Region): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val bbox = when (region) {
                Region.ALMATY -> "43.05,76.80,43.25,77.20"
                Region.KOLSAY -> "42.90,78.20,43.40,79.15"
                Region.BURABAY -> "53.00,70.15,53.15,70.40"
                Region.MANGYSTAU -> "43.35,53.95,43.55,54.25"
                Region.EAST_KZ -> "49.55,86.30,49.85,86.80"
            }
            val query = "[out:json][timeout:6];way[\"highway\"=\"path\"][\"name\"]($bbox);out geom 6;"
            val mirrors = listOf(
                "https://overpass-api.de/api/interpreter",
                "https://maps.mail.ru/osm/tools/overpass/api/interpreter",
                "https://overpass.kumi.systems/api/interpreter"
            )
            var elements: List<com.qazaqtour.app.core.data.remote.OverpassElement> = emptyList()
            var lastError: Throwable? = null
            for (mirror in mirrors) {
                val attempt = runCatching { overpassApi.queryPoisAtUrl(mirror, query).elements }
                if (attempt.isSuccess) {
                    elements = attempt.getOrDefault(emptyList())
                    lastError = null
                    break
                } else {
                    lastError = attempt.exceptionOrNull()
                }
            }
            if (lastError != null && elements.isEmpty()) {
                throw lastError
            }

            val discovered = elements.mapNotNull { el ->
                val name = el.tags["name"]?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
                if (el.geometry.size < 2) return@mapNotNull null
                val pts = el.geometry.take(40).map { RoutePoint(it.lat, it.lon, 1800.0) }
                val distKm = computePathDistanceKm(pts).coerceAtLeast(1.0)
                val estMinutes = (distKm * 22).roundToInt().coerceAtLeast(30)
                Trail(
                    id = "osm-${el.id}",
                    name = name,
                    region = region,
                    difficulty = if (distKm > 12.0) Difficulty.HARD else if (distKm > 6.0) Difficulty.MODERATE else Difficulty.EASY,
                    distanceKm = (distKm * 10).roundToInt() / 10.0,
                    elevationGainMeters = 350,
                    durationMinutes = estMinutes,
                    description = "Маршрут загружен из открытой базы OpenStreetMap (${region.displayName}).",
                    imageResName = "osm_trail",
                    gpxAssetPath = "",
                    startLat = pts.first().lat,
                    startLon = pts.first().lon,
                    routePoints = pts,
                    infrastructure = ParkInfrastructure(
                        hasCellSignal = false,
                        hasRestrooms = false,
                        hasWaterSource = false,
                        ecoFeeKzt = 0,
                        offlineReady = true
                    ),
                    isSavedOffline = false
                )
            }
            if (discovered.isNotEmpty()) {
                trailDao.insertAll(discovered.map { TrailEntity.fromDomain(it) })
            }
            discovered.size
        }
    }

    /**
     * Publishes a user-recorded GPS track as a reusable trail in the catalog (BYOT).
     */
    suspend fun publishRecordedTrackAsTrail(
        title: String,
        region: Region,
        difficulty: Difficulty,
        distanceKm: Double,
        elevationGainMeters: Int,
        durationMinutes: Int,
        points: List<GeoPoint>
    ): Trail = withContext(Dispatchers.IO) {
        val routePoints = points.map { RoutePoint(it.latitude, it.longitude, it.altitudeMeters) }
        val firstPt = routePoints.firstOrNull()
        val trail = Trail(
            id = "user-${System.currentTimeMillis()}",
            name = title.ifBlank { "Мой горный маршрут" },
            region = region,
            difficulty = difficulty,
            distanceKm = ((distanceKm * 10).roundToInt() / 10.0).coerceAtLeast(0.1),
            elevationGainMeters = elevationGainMeters,
            durationMinutes = durationMinutes.coerceAtLeast(10),
            description = "Пользовательский маршрут, записанный с помощью GPS-трекера QazaqTour.",
            imageResName = "user_trail",
            gpxAssetPath = "",
            startLat = firstPt?.lat ?: 43.1333,
            startLon = firstPt?.lon ?: 76.9455,
            routePoints = routePoints,
            infrastructure = ParkInfrastructure(
                hasCellSignal = false,
                hasRestrooms = false,
                hasWaterSource = false,
                ecoFeeKzt = 0,
                offlineReady = true
            ),
            isSavedOffline = true
        )
        trailDao.insertAll(listOf(TrailEntity.fromDomain(trail)))
        trail
    }

    private fun computePathDistanceKm(pts: List<RoutePoint>): Double {
        var total = 0.0
        for (i in 1 until pts.size) {
            val a = pts[i - 1]
            val b = pts[i]
            val dLat = Math.toRadians(b.lat - a.lat)
            val dLon = Math.toRadians(b.lon - a.lon)
            val h = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(a.lat)) * cos(Math.toRadians(b.lat)) *
                sin(dLon / 2) * sin(dLon / 2)
            total += 2 * 6371.0 * asin(sqrt(h))
        }
        return total
    }
}

class TrackingRepository(
    private val trackDao: TrackDao
) {
    private val json = Json { ignoreUnknownKeys = true }

    val history: Flow<List<RecordedTrack>> = trackDao.getAllRecordedTracks().map { entities ->
        entities.map { entity ->
            val points = runCatching {
                json.decodeFromString<List<GeoPoint>>(entity.pointsJson)
            }.getOrDefault(emptyList())
            RecordedTrack(
                id = entity.id,
                title = entity.title,
                distanceKm = entity.distanceKm,
                elevationGainMeters = entity.elevationGainMeters,
                durationSeconds = entity.durationSeconds,
                startedAtMillis = entity.startedAtMillis,
                geoPoints = points
            )
        }
    }

    val ecoReportsCount: Flow<Int> = trackDao.getEcoReportsCount()

    suspend fun saveRecordedTrack(
        title: String,
        distanceKm: Double,
        elevationGainMeters: Int,
        durationSeconds: Long,
        startedAtMillis: Long,
        points: List<GeoPoint>
    ): Long = withContext(Dispatchers.IO) {
        val pointsJson = json.encodeToString(points)
        trackDao.insertTrack(
            RecordedTrackEntity(
                title = title,
                distanceKm = distanceKm,
                elevationGainMeters = elevationGainMeters,
                durationSeconds = durationSeconds,
                startedAtMillis = startedAtMillis,
                pointsJson = pointsJson
            )
        )
    }

    suspend fun submitEcoReport(
        latitude: Double,
        longitude: Double,
        category: String,
        note: String
    ): Long = withContext(Dispatchers.IO) {
        trackDao.insertEcoReport(
            EcoReportEntity(
                latitude = latitude,
                longitude = longitude,
                category = category,
                note = note,
                timestampMillis = System.currentTimeMillis()
            )
        )
    }
}
