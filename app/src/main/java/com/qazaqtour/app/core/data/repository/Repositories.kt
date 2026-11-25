package com.qazaqtour.app.core.data.repository

import android.content.Context
import com.qazaqtour.app.core.data.local.EcoReportEntity
import com.qazaqtour.app.core.data.local.RecordedTrackEntity
import com.qazaqtour.app.core.data.local.TrackDao
import com.qazaqtour.app.core.data.local.TrailDao
import com.qazaqtour.app.core.data.local.TrailEntity
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.RecordedTrack
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class TrailRepository(
    private val context: Context,
    private val trailDao: TrailDao
) {
    private val json = Json { ignoreUnknownKeys = true }

    val allTrails: Flow<List<Trail>> = trailDao.getAllTrails().map { list ->
        list.map { it.toDomain() }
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
