package com.qazaqtour.app.core.domain.model

import com.qazaqtour.app.core.data.local.TrailCompletionEntity
import com.qazaqtour.app.core.data.local.UserPhotoEntity

data class ProfileData(
    val userId: String = "local",
    val displayName: String = "",
    val bio: String = "",
    val city: String = "",
    val avatarFile: String? = null,
    val fitnessLevel: Difficulty = Difficulty.MODERATE,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

data class ActivityDetail(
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
    val notes: String,
    val rating: Int?,
    val updatedAtMillis: Long
)

data class CompletionWithTrail(
    val completion: TrailCompletionEntity,
    val trail: Trail?
)

data class Review(
    val id: String,
    val userId: String,
    val trailId: String,
    val authorName: String,
    val rating: Int,
    val text: String,
    val visitedAtMillis: Long?,
    val createdAtMillis: Long,
    val isSeed: Boolean
)

data class ReviewWithTrail(
    val review: Review,
    val trail: Trail?
)

data class UserPhoto(
    val id: String,
    val userId: String,
    val fileName: String,
    val trailId: String?,
    val activityId: Long?,
    val reviewId: String?,
    val caption: String,
    val createdAtMillis: Long,
    val takenAtMillis: Long?
) {
    companion object {
        fun fromEntity(entity: UserPhotoEntity): UserPhoto = UserPhoto(
            id = entity.id,
            userId = entity.userId,
            fileName = entity.fileName,
            trailId = entity.trailId,
            activityId = entity.activityId,
            reviewId = entity.reviewId,
            caption = entity.caption,
            createdAtMillis = entity.createdAtMillis,
            takenAtMillis = entity.takenAtMillis
        )
    }
}

data class AchievementUnlocked(
    val achievementId: String,
    val unlockedAtMillis: Long
)
