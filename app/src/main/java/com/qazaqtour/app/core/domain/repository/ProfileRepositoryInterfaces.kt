package com.qazaqtour.app.core.domain.repository

import android.net.Uri
import com.qazaqtour.app.core.data.local.ActivitySummary
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.domain.model.ActivityDetail
import com.qazaqtour.app.core.domain.model.AchievementUnlocked
import com.qazaqtour.app.core.domain.model.CompletionWithTrail
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.ProfileData
import com.qazaqtour.app.core.domain.model.ProfileStats
import com.qazaqtour.app.core.domain.model.Review
import com.qazaqtour.app.core.domain.model.ReviewWithTrail
import com.qazaqtour.app.core.domain.model.StatsPeriod
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.util.AchievementProgress
import com.qazaqtour.app.core.domain.util.UnitSystem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import java.io.File

interface ProfileRepository {
    val profile: Flow<ProfileData>
    suspend fun getProfileSnapshot(): ProfileData
    suspend fun updateProfile(displayName: String, bio: String, city: String, fitnessLevel: Difficulty)
    suspend fun setAvatar(file: File)
    suspend fun removeAvatar()
}

interface ActivityRepository {
    fun summaries(filterType: String? = null, sortBy: String = "DATE_DESC"): Flow<List<ActivitySummary>>
    fun observe(id: Long): Flow<ActivityDetail?>
    suspend fun loadPoints(id: Long): List<GeoPoint>
    suspend fun saveRecordedActivity(
        title: String,
        activityType: String,
        distanceKm: Double,
        elevationGainMeters: Int,
        durationSeconds: Long,
        startedAtMillis: Long,
        points: List<GeoPoint>,
        trailId: String? = null
    ): Long
    suspend fun update(id: Long, title: String, type: String, notes: String, rating: Int?, trailId: String?)
    suspend fun softDelete(id: Long)
    suspend fun restore(id: Long)
    suspend fun exportGpx(id: Long): String?
    suspend fun backfillMetrics()
}

interface ListsRepository {
    fun lists(): Flow<List<ListWithCount>>
    fun listTrailIds(listId: String): Flow<List<String>>
    suspend fun create(name: String): String
    suspend fun rename(listId: String, newName: String)
    suspend fun delete(listId: String)
    suspend fun addTrail(listId: String, trailId: String)
    suspend fun removeTrail(listId: String, trailId: String)
    fun membership(trailId: String): Flow<Set<String>>
    suspend fun toggleFavorite(trailId: String)
}

interface CompletionsRepository {
    fun completions(): Flow<List<CompletionWithTrail>>
    suspend fun markCompleted(trailId: String, dateMillis: Long, activityId: Long? = null)
    suspend fun unmark(completionId: String)
    suspend fun unmarkByActivityId(activityId: Long)
    suspend fun unmarkAllForTrail(trailId: String)
    fun completionsForTrail(trailId: String): Flow<List<com.qazaqtour.app.core.data.local.TrailCompletionEntity>>
    fun isCompleted(trailId: String): Flow<Boolean>
}

interface ReviewsRepository {
    fun reviewsFor(trailId: String): Flow<List<Review>>
    fun myReviews(): Flow<List<ReviewWithTrail>>
    fun myReviewForTrail(trailId: String): Flow<Review?>
    suspend fun upsertMyReview(trailId: String, rating: Int, text: String, visitedAtMillis: Long?): String
    suspend fun softDelete(reviewId: String)
    suspend fun restore(reviewId: String)
    fun averageRating(trailId: String): Flow<Double>
}

interface PhotosRepository {
    fun photos(): Flow<List<UserPhoto>>
    fun forActivity(activityId: Long): Flow<List<UserPhoto>>
    fun forReview(reviewId: String): Flow<List<UserPhoto>>
    suspend fun addFromUri(uri: Uri, trailId: String? = null, activityId: Long? = null, reviewId: String? = null, caption: String = ""): UserPhoto
    suspend fun addFromCamera(photoFile: File, trailId: String? = null, activityId: Long? = null, reviewId: String? = null, caption: String = ""): UserPhoto
    suspend fun softDelete(photoId: String)
    suspend fun restore(photoId: String)
    fun count(): Flow<Int>
}

interface AchievementsRepository {
    val events: SharedFlow<AchievementUnlocked>
    fun progress(): Flow<List<AchievementProgress>>
    suspend fun recompute()
}

interface StatsRepository {
    fun stats(period: StatsPeriod): Flow<ProfileStats>
}

interface SettingsRepository {
    val language: Flow<String>
    val unitSystem: Flow<UnitSystem>
    val themeMode: Flow<String>

    suspend fun setLanguage(lang: String)
    suspend fun setUnitSystem(unit: UnitSystem)
    suspend fun setThemeMode(mode: String)

    suspend fun exportAllData(outputUri: Uri): Boolean
    suspend fun deleteAllUserData()
}
