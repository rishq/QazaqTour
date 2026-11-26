package com.qazaqtour.app.core.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Entity(tableName = "trails")
data class TrailEntity(
    @PrimaryKey val id: String,
    val name: String,
    val region: String,
    val difficulty: String,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationMinutes: Int,
    val description: String,
    val imageResName: String,
    val gpxAssetPath: String,
    val startLat: Double = 43.1333,
    val startLon: Double = 76.9455,
    val imageUrlsJson: String = "[]",
    val routePointsJson: String = "[]",
    val hasCellSignal: Boolean,
    val hasRestrooms: Boolean,
    val hasWaterSource: Boolean,
    val ecoFeeKzt: Int,
    val offlineReady: Boolean,
    val isSavedOffline: Boolean
) {
    fun toDomain(): Trail {
        val json = Json { ignoreUnknownKeys = true }
        val urls = runCatching { json.decodeFromString<List<String>>(imageUrlsJson) }.getOrDefault(emptyList())
        val pts = runCatching { json.decodeFromString<List<RoutePoint>>(routePointsJson) }.getOrDefault(emptyList())
        return Trail(
            id = id,
            name = name,
            region = runCatching { Region.valueOf(region) }.getOrDefault(Region.ALMATY),
            difficulty = runCatching { Difficulty.valueOf(difficulty) }.getOrDefault(Difficulty.EASY),
            distanceKm = distanceKm,
            elevationGainMeters = elevationGainMeters,
            durationMinutes = durationMinutes,
            description = description,
            imageResName = imageResName,
            gpxAssetPath = gpxAssetPath,
            startLat = startLat,
            startLon = startLon,
            imageUrls = urls,
            routePoints = pts,
            infrastructure = ParkInfrastructure(
                hasCellSignal = hasCellSignal,
                hasRestrooms = hasRestrooms,
                hasWaterSource = hasWaterSource,
                ecoFeeKzt = ecoFeeKzt,
                offlineReady = offlineReady
            ),
            isSavedOffline = isSavedOffline
        )
    }

    companion object {
        fun fromDomain(trail: Trail): TrailEntity {
            val json = Json { ignoreUnknownKeys = true }
            return TrailEntity(
                id = trail.id,
                name = trail.name,
                region = trail.region.name,
                difficulty = trail.difficulty.name,
                distanceKm = trail.distanceKm,
                elevationGainMeters = trail.elevationGainMeters,
                durationMinutes = trail.durationMinutes,
                description = trail.description,
                imageResName = trail.imageResName,
                gpxAssetPath = trail.gpxAssetPath,
                startLat = trail.startLat,
                startLon = trail.startLon,
                imageUrlsJson = json.encodeToString(trail.imageUrls),
                routePointsJson = json.encodeToString(trail.routePoints),
                hasCellSignal = trail.infrastructure.hasCellSignal,
                hasRestrooms = trail.infrastructure.hasRestrooms,
                hasWaterSource = trail.infrastructure.hasWaterSource,
                ecoFeeKzt = trail.infrastructure.ecoFeeKzt,
                offlineReady = trail.infrastructure.offlineReady,
                isSavedOffline = trail.isSavedOffline
            )
        }
    }
}

@Entity(tableName = "recorded_tracks")
data class RecordedTrackEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationSeconds: Long,
    val startedAtMillis: Long,
    val pointsJson: String
)

@Entity(tableName = "eco_reports")
data class EcoReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val note: String,
    val timestampMillis: Long
)

@Dao
interface TrailDao {
    @Query("SELECT * FROM trails")
    fun getAllTrails(): Flow<List<TrailEntity>>

    @Query("SELECT * FROM trails WHERE id = :id")
    suspend fun getTrailById(id: String): TrailEntity?

    @Query("SELECT * FROM trails WHERE isSavedOffline = 1")
    fun getSavedTrails(): Flow<List<TrailEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(trails: List<TrailEntity>)

    @Query("UPDATE trails SET isSavedOffline = :saved WHERE id = :id")
    suspend fun updateSavedStatus(id: String, saved: Boolean)
}

@Dao
interface TrackDao {
    @Query("SELECT * FROM recorded_tracks ORDER BY startedAtMillis DESC")
    fun getAllRecordedTracks(): Flow<List<RecordedTrackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: RecordedTrackEntity): Long

    @Insert
    suspend fun insertEcoReport(report: EcoReportEntity): Long

    @Query("SELECT COUNT(*) FROM eco_reports")
    fun getEcoReportsCount(): Flow<Int>
}

class Converters {
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun fromGeoPointList(value: List<GeoPoint>): String = json.encodeToString(value)

    @TypeConverter
    fun toGeoPointList(value: String): List<GeoPoint> =
        runCatching { json.decodeFromString<List<GeoPoint>>(value) }.getOrDefault(emptyList())
}

@Database(
    entities = [TrailEntity::class, RecordedTrackEntity::class, EcoReportEntity::class],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class QazaqTourDatabase : RoomDatabase() {
    abstract fun trailDao(): TrailDao
    abstract fun trackDao(): TrackDao
}
