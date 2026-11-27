package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.data.local.ReviewSeed
import com.qazaqtour.app.core.data.local.TrailListDao
import com.qazaqtour.app.core.data.local.TrailListEntity
import com.qazaqtour.app.core.data.local.TrailReviewDao
import com.qazaqtour.app.core.data.local.TrailReviewEntity
import com.qazaqtour.app.core.data.local.UserProfileDao
import com.qazaqtour.app.core.data.local.UserProfileEntity
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.domain.repository.AchievementsRepository
import com.qazaqtour.app.core.domain.repository.ActivityRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class AppInitializer(
    private val userProfileDao: UserProfileDao,
    private val userPreferencesDataStore: UserPreferencesDataStore,
    private val trailListDao: TrailListDao,
    private val trailReviewDao: TrailReviewDao,
    private val activityRepository: ActivityRepository,
    private val achievementsRepository: AchievementsRepository
) {

    companion object {
        // Bump when new one-time initialization work is added.
        private const val INIT_VERSION = 1
    }

    suspend fun initialize() = withContext(Dispatchers.IO) {
        if (userPreferencesDataStore.initializationVersionFlow.first() >= INIT_VERSION) {
            return@withContext
        }
        val now = System.currentTimeMillis()

        // 1. Profile initialization
        val existingProfile = userProfileDao.getProfile("local")
        if (existingProfile == null) {
            val legacyName = runCatching { userPreferencesDataStore.userNameFlow.first() }.getOrDefault("")
            val legacyFitness = runCatching { userPreferencesDataStore.fitnessLevelFlow.first() }.getOrDefault("MODERATE")
            userProfileDao.upsertProfile(
                UserProfileEntity(
                    userId = "local",
                    displayName = legacyName,
                    bio = "",
                    city = "",
                    avatarFile = null,
                    fitnessLevel = legacyFitness,
                    createdAtMillis = now,
                    updatedAtMillis = now
                )
            )
        }

        // 2. System lists: Favorites and Want To Do
        val favList = trailListDao.getListById("local:favorites")
        if (favList == null) {
            trailListDao.insertList(
                TrailListEntity(
                    id = "local:favorites",
                    userId = "local",
                    type = "FAVORITES",
                    name = "",
                    createdAtMillis = now,
                    updatedAtMillis = now
                )
            )
        }

        val wantToDoList = trailListDao.getListById("local:want_to_do")
        if (wantToDoList == null) {
            trailListDao.insertList(
                TrailListEntity(
                    id = "local:want_to_do",
                    userId = "local",
                    type = "WANT_TO_DO",
                    name = "",
                    createdAtMillis = now,
                    updatedAtMillis = now
                )
            )
        }

        // 3. Seed reviews
        for (seed in ReviewSeed.SEED_REVIEWS) {
            trailReviewDao.insertSeedReview(
                TrailReviewEntity(
                    id = seed.id,
                    userId = "seed",
                    trailId = seed.trailId,
                    authorName = seed.authorName,
                    rating = seed.rating,
                    text = seed.text,
                    visitedAtMillis = seed.createdAtMillis,
                    createdAtMillis = seed.createdAtMillis,
                    updatedAtMillis = seed.createdAtMillis,
                    isSeed = 1
                )
            )
        }

        // 4. Backfill metrics for recorded tracks
        activityRepository.backfillMetrics()

        // 5. Recompute achievements
        achievementsRepository.recompute()

        userPreferencesDataStore.setInitializationVersion(INIT_VERSION)
    }
}
