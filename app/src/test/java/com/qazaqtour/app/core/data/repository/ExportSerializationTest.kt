package com.qazaqtour.app.core.data.repository

import com.qazaqtour.app.core.data.local.RecordedTrackEntity
import com.qazaqtour.app.core.data.local.TrailCompletionEntity
import com.qazaqtour.app.core.data.local.TrailReviewEntity
import com.qazaqtour.app.core.data.local.UnlockedAchievementEntity
import com.qazaqtour.app.core.data.local.UserPhotoEntity
import com.qazaqtour.app.core.data.local.UserProfileEntity
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.junit.Assert.assertTrue
import org.junit.Test

class ExportSerializationTest {
    private val json = Json { encodeDefaults = true }

    @Test
    fun `all backup DTOs serialize without entity serializers`() {
        val profile = UserProfileEntity(
            displayName = "A",
            createdAtMillis = 1,
            updatedAtMillis = 1
        ).toExportDto()
        val activity = RecordedTrackEntity(title = "Walk", distanceKm = 1.0, elevationGainMeters = 5, durationSeconds = 60, startedAtMillis = 1, pointsJson = "[]").toExportDto()
        val list = ExportTrailListDto("list", "local", "CUSTOM", "Weekend", 1, 1, listOf("trail"))
        val completion = TrailCompletionEntity("completion", trailId = "trail", completedAtMillis = 1, source = "MANUAL", createdAtMillis = 1, updatedAtMillis = 1).toExportDto()
        val review = TrailReviewEntity("review", trailId = "trail", authorName = "A", rating = 5, createdAtMillis = 1, updatedAtMillis = 1).toExportDto()
        val achievement = UnlockedAchievementEntity(achievementId = "first_step", unlockedAtMillis = 1).toExportDto()
        val photo = UserPhotoEntity("photo", fileName = "photo.jpg", createdAtMillis = 1).toExportDto()

        val backup = listOf(
            json.encodeToString(profile), json.encodeToString(activity), json.encodeToString(list),
            json.encodeToString(completion), json.encodeToString(review), json.encodeToString(achievement), json.encodeToString(photo)
        )
        assertTrue(backup.all { it.startsWith("{") })
    }
}
