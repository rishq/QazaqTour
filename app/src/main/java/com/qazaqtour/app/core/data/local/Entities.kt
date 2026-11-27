package com.qazaqtour.app.core.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.UUID

private val entityJson = Json { ignoreUnknownKeys = true }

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
        val urls = runCatching { entityJson.decodeFromString<List<String>>(imageUrlsJson) }.getOrDefault(emptyList())
        val pts = runCatching { entityJson.decodeFromString<List<RoutePoint>>(routePointsJson) }.getOrDefault(emptyList())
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
                imageUrlsJson = entityJson.encodeToString(trail.imageUrls),
                routePointsJson = entityJson.encodeToString(trail.routePoints),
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

@Entity(
    tableName = "recorded_tracks",
    indices = [
        Index(value = ["uuid"], unique = true),
        Index("startedAtMillis"),
        Index("trailId")
    ]
)
data class RecordedTrackEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val uuid: String = UUID.randomUUID().toString(),
    val userId: String = "local",
    val title: String,
    val activityType: String = "HIKE",
    val trailId: String? = null,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationSeconds: Long,
    val movingTimeSeconds: Long? = null,
    val maxAltitudeMeters: Double? = null,
    val minAltitudeMeters: Double? = null,
    val startedAtMillis: Long,
    val pointsJson: String,
    val notes: String = "",
    val rating: Int? = null,
    val updatedAtMillis: Long = 0L,
    val deletedAtMillis: Long? = null
)

@Entity(tableName = "eco_reports")
data class EcoReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String = "local",
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val note: String,
    val timestampMillis: Long
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val userId: String = "local",
    val displayName: String,
    val bio: String = "",
    val city: String = "",
    val avatarFile: String? = null,
    val fitnessLevel: String = "MODERATE",
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Entity(tableName = "trail_lists")
data class TrailListEntity(
    @PrimaryKey val id: String,
    val userId: String = "local",
    val type: String, // FAVORITES | WANT_TO_DO | CUSTOM
    val name: String = "",
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val deletedAtMillis: Long? = null
)

@Entity(
    tableName = "trail_list_items",
    primaryKeys = ["listId", "trailId"],
    foreignKeys = [
        ForeignKey(
            entity = TrailListEntity::class,
            parentColumns = ["id"],
            childColumns = ["listId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("trailId")
    ]
)
data class TrailListItemEntity(
    val listId: String,
    val trailId: String,
    val addedAtMillis: Long
)

@Entity(
    tableName = "trail_completions",
    indices = [
        Index("trailId"),
        Index("activityId")
    ]
)
data class TrailCompletionEntity(
    @PrimaryKey val id: String,
    val userId: String = "local",
    val trailId: String,
    val completedAtMillis: Long,
    val activityId: Long? = null,
    val source: String, // MANUAL | ACTIVITY
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val deletedAtMillis: Long? = null
)

@Entity(
    tableName = "trail_reviews",
    indices = [
        Index("trailId")
    ]
)
data class TrailReviewEntity(
    @PrimaryKey val id: String,
    val userId: String = "local",
    val trailId: String,
    val authorName: String,
    val rating: Int,
    val text: String = "",
    val visitedAtMillis: Long? = null,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val deletedAtMillis: Long? = null,
    val isSeed: Int = 0
)

@Entity(
    tableName = "user_photos",
    indices = [
        Index("activityId"),
        Index("reviewId"),
        Index("trailId")
    ]
)
data class UserPhotoEntity(
    @PrimaryKey val id: String,
    val userId: String = "local",
    val fileName: String,
    val trailId: String? = null,
    val activityId: Long? = null,
    val reviewId: String? = null,
    val caption: String = "",
    val createdAtMillis: Long,
    val takenAtMillis: Long? = null,
    val deletedAtMillis: Long? = null
)

@Entity(
    tableName = "unlocked_achievements",
    primaryKeys = ["userId", "achievementId"]
)
data class UnlockedAchievementEntity(
    val userId: String = "local",
    val achievementId: String,
    val unlockedAtMillis: Long
)

// Lightweight projection for lists (never reads heavy pointsJson)
data class ActivitySummary(
    val id: Long,
    val uuid: String,
    val title: String,
    val activityType: String,
    val trailId: String?,
    val distanceKm: Double,
    val elevationGainMeters: Int,
    val durationSeconds: Long,
    val movingTimeSeconds: Long?,
    val maxAltitudeMeters: Double?,
    val minAltitudeMeters: Double?,
    val startedAtMillis: Long,
    val rating: Int?
)
