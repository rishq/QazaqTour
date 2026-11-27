package com.qazaqtour.app.core.data.repository

import com.qazaqtour.app.core.data.local.RecordedTrackEntity
import com.qazaqtour.app.core.data.local.TrailCompletionEntity
import com.qazaqtour.app.core.data.local.TrailReviewEntity
import com.qazaqtour.app.core.data.local.UnlockedAchievementEntity
import com.qazaqtour.app.core.data.local.UserPhotoEntity
import com.qazaqtour.app.core.data.local.UserProfileEntity
import kotlinx.serialization.Serializable

/** Stable, serialization-only representation of a user backup.
 * Database entities deliberately stay decoupled from backup format. */
@Serializable
data class ExportProfileDto(
    val userId: String,
    val displayName: String,
    val bio: String,
    val city: String,
    val avatarFile: String?,
    val fitnessLevel: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Serializable
data class ExportRecordedTrackDto(
    val id: Long,
    val uuid: String,
    val userId: String,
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
    val pointsJson: String,
    val notes: String,
    val rating: Int?,
    val updatedAtMillis: Long
)

@Serializable
data class ExportTrailListDto(
    val id: String,
    val userId: String,
    val type: String,
    val name: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val trailIds: List<String>
)

@Serializable
data class ExportCompletionDto(
    val id: String,
    val userId: String,
    val trailId: String,
    val completedAtMillis: Long,
    val activityId: Long?,
    val source: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Serializable
data class ExportReviewDto(
    val id: String,
    val userId: String,
    val trailId: String,
    val authorName: String,
    val rating: Int,
    val text: String,
    val visitedAtMillis: Long?,
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Serializable
data class ExportAchievementDto(val userId: String, val achievementId: String, val unlockedAtMillis: Long)

@Serializable
data class ExportPhotoDto(
    val id: String,
    val userId: String,
    val fileName: String,
    val trailId: String?,
    val activityId: Long?,
    val reviewId: String?,
    val caption: String,
    val createdAtMillis: Long,
    val takenAtMillis: Long?
)

internal fun UserProfileEntity.toExportDto() = ExportProfileDto(userId, displayName, bio, city, avatarFile, fitnessLevel, createdAtMillis, updatedAtMillis)
internal fun RecordedTrackEntity.toExportDto() = ExportRecordedTrackDto(id, uuid, userId, title, activityType, trailId, distanceKm, elevationGainMeters, durationSeconds, movingTimeSeconds, maxAltitudeMeters, minAltitudeMeters, startedAtMillis, pointsJson, notes, rating, updatedAtMillis)
internal fun TrailCompletionEntity.toExportDto() = ExportCompletionDto(id, userId, trailId, completedAtMillis, activityId, source, createdAtMillis, updatedAtMillis)
internal fun TrailReviewEntity.toExportDto() = ExportReviewDto(id, userId, trailId, authorName, rating, text, visitedAtMillis, createdAtMillis, updatedAtMillis)
internal fun UnlockedAchievementEntity.toExportDto() = ExportAchievementDto(userId, achievementId, unlockedAtMillis)
internal fun UserPhotoEntity.toExportDto() = ExportPhotoDto(id, userId, fileName, trailId, activityId, reviewId, caption, createdAtMillis, takenAtMillis)
