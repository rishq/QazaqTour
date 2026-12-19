package com.qazaqtour.app.core.data.repository

import android.content.Context
import com.qazaqtour.app.core.data.local.EcoReportEntity
import com.qazaqtour.app.core.data.local.EcoReportDao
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
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.domain.util.AppLanguage
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.math.roundToInt

import com.qazaqtour.app.R

@Serializable
private data class TrailI18nEntry(
    val name: String,
    val description: String
)

class TrailRepository(
    private val context: Context,
    private val trailDao: TrailDao,
    private val overpassApi: OverpassApi,
    private val userPreferencesDataStore: UserPreferencesDataStore,
    private val trailReviewDao: com.qazaqtour.app.core.data.local.TrailReviewDao? = null
) {
    private val json = Json { ignoreUnknownKeys = true }
    private val seedMutex = Mutex()
    private var lastOsmQueryTime = 0L

    val allTrailRatingStats: Flow<Map<String, com.qazaqtour.app.core.data.local.TrailRatingStats>> =
        trailReviewDao?.getAllTrailRatingStats()?.map { list ->
            list.associateBy { it.trailId }
        } ?: kotlinx.coroutines.flow.flowOf(emptyMap())

    private val i18nMap: Map<String, Map<String, TrailI18nEntry>> by lazy {
        runCatching {
            val str = context.assets.open("data/trails_i18n.json").bufferedReader().use { it.readText() }
            json.decodeFromString<Map<String, Map<String, TrailI18nEntry>>>(str)
        }.getOrDefault(emptyMap())
    }

    /** Warm the translations asset from the app's background scope so the first
     * trail list collection never pays the file read + JSON parse on its own thread. */
    fun preloadI18n() {
        i18nMap
    }

    /**
     * Content has to follow the same locale the UI renders with, so the platform locale is the
     * single source of truth here rather than the stored preference — the language can also be
     * changed from the OS per-app language screen, which never touches the preference.
     */
    private fun Trail.localize(langCode: String = AppLanguage.current().code): Trail {
        // Discovered and recorded trails have no curated translation: their text is generated,
        // so rebuild it from resources instead of keeping the wording captured at insert time.
        generatedDescription()?.let { return copy(description = it) }
        if (langCode == "ru") return this
        val translation = i18nMap[id]?.get(langCode) ?: return this
        return copy(
            name = translation.name,
            description = translation.description
        )
    }

    /** Description for trails whose text is generated rather than authored, in the active language. */
    private fun Trail.generatedDescription(): String? = when {
        id.startsWith("osm-") -> context.getString(R.string.trail_default_osm_desc, osmAreaName())
        id.startsWith("user-") -> context.getString(R.string.trail_default_user_desc)
        else -> null
    }

    /**
     * Area name for an OSM trail. New rows store the bare area, older rows stored the fully
     * rendered sentence, where the area sits inside the trailing parentheses.
     */
    private fun Trail.osmAreaName(): String {
        val text = description.trim()
        val legacyArea = if (text.endsWith(").") && text.contains('(')) {
            text.substringAfterLast('(').removeSuffix(").").trim()
        } else {
            ""
        }
        return legacyArea.ifBlank { text }.ifBlank { name }
    }

    // Keep the latest decoded snapshot per collector. Locale updates only relocalize it.
    val allTrails: Flow<List<Trail>> = combine(
        trailDao.getAllTrails().map { rows -> rows.map(TrailEntity::toDomain) },
        userPreferencesDataStore.languageFlow
    ) { list, _ ->
        val language = AppLanguage.current().code
        list.map { it.localize(language) }.sortedBy { trail ->
            when {
                trail.id.startsWith("osm-") -> 1
                trail.id.startsWith("user-") -> 2
                else -> 0
            }
        }
    }.flowOn(Dispatchers.Default)

    val savedTrails: Flow<List<Trail>> = combine(
        trailDao.getSavedTrails().map { rows -> rows.map(TrailEntity::toDomain) },
        userPreferencesDataStore.languageFlow
    ) { list, _ ->
        val language = AppLanguage.current().code
        list.map { it.localize(language) }
    }.flowOn(Dispatchers.Default)

    suspend fun getTrailById(id: String): Trail? = withContext(Dispatchers.IO) {
        trailDao.getTrailById(id)?.toDomain()?.localize()
    }

    suspend fun toggleSavedOffline(id: String, saved: Boolean) = withContext(Dispatchers.IO) {
        trailDao.updateSavedStatus(id, saved)
    }

    suspend fun seedDatabaseIfEmpty() = withContext(Dispatchers.IO) {
        seedMutex.withLock {
            if (!trailDao.hasTrails()) {
                val jsonString = context.assets.open("data/trails_seed.json")
                    .bufferedReader()
                    .use { it.readText() }
                val seedTrails: List<Trail> = json.decodeFromString(jsonString)
                trailDao.insertAll(seedTrails.map { TrailEntity.fromDomain(it) })
            }
        }
    }

    /**
     * Discovers additional real hiking locations from OpenStreetMap Nominatim API (<1s)
     * for the given Kazakhstan region and caches them into Room for offline use.
     */
    suspend fun discoverTrailsFromOsm(region: Region): Result<Int> = withContext(Dispatchers.IO) {
        try {
            val now = System.currentTimeMillis()
            if (now - lastOsmQueryTime < 1500L) {
                kotlinx.coroutines.delay(1500L - (now - lastOsmQueryTime))
            }
            lastOsmQueryTime = System.currentTimeMillis()

            val searchQuery = when (region) {
                Region.ALMATY -> context.getString(R.string.osm_query_almaty)
                Region.KOLSAY -> context.getString(R.string.osm_query_kolsay)
                Region.BURABAY -> context.getString(R.string.osm_query_burabay)
                Region.MANGYSTAU -> context.getString(R.string.osm_query_mangystau)
                Region.EAST_KZ -> context.getString(R.string.osm_query_east_kz)
                Region.SOUTH_KZ -> context.getString(R.string.osm_query_south_kz)
            }
            val places = overpassApi.searchPlaces(query = searchQuery, limit = 6)
            val existingNames = trailDao.getTrailNames().mapTo(HashSet()) { it.lowercase() }

            val discovered = places.mapNotNull { place ->
                val rawName = place.name.ifBlank { place.displayName.substringBefore(",") }.trim()
                if (rawName.isBlank() || existingNames.contains(rawName.lowercase())) return@mapNotNull null
                val lat = place.lat.toDoubleOrNull() ?: return@mapNotNull null
                val lon = place.lon.toDoubleOrNull() ?: return@mapNotNull null
                val pts = listOf(RoutePoint(lat, lon, 0.0))
                Trail(
                    id = "osm-${place.placeId}",
                    name = rawName,
                    region = region,
                    difficulty = Difficulty.EASY,
                    distanceKm = 0.0,
                    elevationGainMeters = 0,
                    durationMinutes = 0,
                    description = place.displayName.substringBeforeLast(","),
                    imageResName = "osm_trail",
                    gpxAssetPath = "",
                    startLat = lat,
                    startLon = lon,
                    routePoints = pts,
                    infrastructure = ParkInfrastructure(
                        hasCellSignal = false,
                        hasRestrooms = false,
                        hasWaterSource = true,
                        ecoFeeKzt = 0,
                        offlineReady = true
                    ),
                    isSavedOffline = false
                )
            }
            if (discovered.isNotEmpty()) {
                trailDao.insertAll(discovered.map { TrailEntity.fromDomain(it) })
            }
            Result.success(discovered.size)
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Throwable) {
            Result.failure(exception)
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
            name = title.ifBlank { context.getString(R.string.trail_default_user_name) },
            region = region,
            difficulty = difficulty,
            distanceKm = ((distanceKm * 10).roundToInt() / 10.0).coerceAtLeast(0.1),
            elevationGainMeters = elevationGainMeters,
            durationMinutes = durationMinutes.coerceAtLeast(10),
            description = context.getString(R.string.trail_default_user_desc),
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

}

class TrackingRepository(
    private val trackDao: TrackDao,
    private val ecoReportDao: EcoReportDao,
    private val achievementsRepository: com.qazaqtour.app.core.domain.repository.AchievementsRepository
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

    val ecoReportsCount: Flow<Int> = ecoReportDao.getEcoReportsCount()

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
                uuid = java.util.UUID.randomUUID().toString(),
                title = title,
                distanceKm = distanceKm,
                elevationGainMeters = elevationGainMeters,
                durationSeconds = durationSeconds,
                startedAtMillis = startedAtMillis,
                pointsJson = pointsJson,
                updatedAtMillis = System.currentTimeMillis()
            )
        ).also { achievementsRepository.recompute() }
    }

    suspend fun submitEcoReport(
        latitude: Double,
        longitude: Double,
        category: String,
        note: String
    ): Long = withContext(Dispatchers.IO) {
        ecoReportDao.insertEcoReport(
            EcoReportEntity(
                latitude = latitude,
                longitude = longitude,
                category = category,
                note = note,
                timestampMillis = System.currentTimeMillis()
            )
        ).also { achievementsRepository.recompute() }
    }
}
