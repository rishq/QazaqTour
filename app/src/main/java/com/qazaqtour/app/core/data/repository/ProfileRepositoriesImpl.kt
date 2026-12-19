package com.qazaqtour.app.core.data.repository

import android.content.Context
import android.net.Uri
import androidx.room.withTransaction
import com.qazaqtour.app.core.data.local.ActivitySummary
import com.qazaqtour.app.core.data.local.AchievementDao
import com.qazaqtour.app.core.data.local.EcoReportDao
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.data.local.RecordedTrackEntity
import com.qazaqtour.app.core.data.local.ReviewSeedI18n
import com.qazaqtour.app.core.data.local.TrackDao
import com.qazaqtour.app.core.data.local.TrailCompletionDao
import com.qazaqtour.app.core.data.local.TrailCompletionEntity
import com.qazaqtour.app.core.data.local.TrailDao
import com.qazaqtour.app.core.data.local.TrailListDao
import com.qazaqtour.app.core.data.local.TrailListEntity
import com.qazaqtour.app.core.data.local.TrailListItemEntity
import com.qazaqtour.app.core.data.local.TrailReviewDao
import com.qazaqtour.app.core.data.local.TrailReviewEntity
import com.qazaqtour.app.core.data.local.UnlockedAchievementEntity
import com.qazaqtour.app.core.data.local.UserPhotoDao
import com.qazaqtour.app.core.data.local.UserPhotoEntity
import com.qazaqtour.app.core.data.local.UserProfileDao
import com.qazaqtour.app.core.data.local.UserProfileEntity
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.domain.model.AchievementUnlocked
import com.qazaqtour.app.core.domain.model.ActivityDetail
import com.qazaqtour.app.core.domain.model.CompletionWithTrail
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.ProfileData
import com.qazaqtour.app.core.domain.model.ProfileStats
import com.qazaqtour.app.core.domain.model.Review
import com.qazaqtour.app.core.domain.model.ReviewWithTrail
import com.qazaqtour.app.core.domain.model.StatsPeriod
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.model.periodStartMillis
import com.qazaqtour.app.core.domain.repository.AchievementsRepository
import com.qazaqtour.app.core.domain.repository.ActivityRepository
import com.qazaqtour.app.core.domain.repository.CompletionsRepository
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.domain.repository.PhotosRepository
import com.qazaqtour.app.core.domain.repository.ProfileRepository
import com.qazaqtour.app.core.domain.repository.ReviewsRepository
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.repository.StatsRepository
import com.qazaqtour.app.core.domain.util.AchievementEngine
import com.qazaqtour.app.core.domain.util.AchievementProgress
import com.qazaqtour.app.core.domain.util.AchievementSnapshot
import com.qazaqtour.app.core.domain.util.ActivityMetricsCalculator
import com.qazaqtour.app.core.domain.util.AppLanguage
import com.qazaqtour.app.core.domain.util.GpxExporter
import com.qazaqtour.app.core.domain.util.ImageProcessor
import com.qazaqtour.app.core.domain.util.UnitSystem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.io.FileOutputStream
import java.time.Instant
import java.time.ZoneId
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class ProfileRepositoryImpl(
    private val context: Context,
    private val userProfileDao: UserProfileDao
) : ProfileRepository {

    override val profile: Flow<ProfileData> = userProfileDao.getProfileFlow().map { entity ->
        entity?.toDomain() ?: ProfileData()
    }

    override suspend fun getProfileSnapshot(): ProfileData {
        return userProfileDao.getProfile()?.toDomain() ?: ProfileData()
    }

    override suspend fun updateProfile(
        displayName: String,
        bio: String,
        city: String,
        fitnessLevel: Difficulty
    ) = withContext(Dispatchers.IO) {
        val current = userProfileDao.getProfile()
        val now = System.currentTimeMillis()
        val updated = current?.copy(
            displayName = displayName,
            bio = bio,
            city = city,
            fitnessLevel = fitnessLevel.name,
            updatedAtMillis = now
        ) ?: UserProfileEntity(
            userId = "local",
            displayName = displayName,
            bio = bio,
            city = city,
            avatarFile = null,
            fitnessLevel = fitnessLevel.name,
            createdAtMillis = now,
            updatedAtMillis = now
        )
        userProfileDao.upsertProfile(updated)
    }

    override suspend fun setAvatar(file: File) = withContext(Dispatchers.IO) {
        val avatarsDir = File(context.filesDir, "avatars").apply { mkdirs() }
        val targetFile = File(avatarsDir, "avatar_${UUID.randomUUID()}.jpg")
        file.copyTo(targetFile, overwrite = true)

        val current = userProfileDao.getProfile()
        val previousAvatar = current?.avatarFile
        val now = System.currentTimeMillis()
        val updated = current?.copy(avatarFile = targetFile.name, updatedAtMillis = now)
            ?: UserProfileEntity(
                displayName = "",
                avatarFile = targetFile.name,
                createdAtMillis = now,
                updatedAtMillis = now
            )
        userProfileDao.upsertProfile(updated)
        // Only remove the old file after the new reference is durable; a kill
        // or DB failure must not leave the profile pointing at a deleted file.
        previousAvatar?.let { old ->
            val oldFile = File(avatarsDir, old)
            if (oldFile.exists() && oldFile != targetFile) oldFile.delete()
        }
        if (file.parentFile?.canonicalFile == File(context.cacheDir, "processed_images").canonicalFile && file != targetFile) {
            file.delete()
        }
    }

    override suspend fun removeAvatar() = withContext(Dispatchers.IO) {
        val current = userProfileDao.getProfile() ?: return@withContext
        val avatarsDir = File(context.filesDir, "avatars")
        current.avatarFile?.let { old ->
            val oldFile = File(avatarsDir, old)
            if (oldFile.exists()) oldFile.delete()
        }
        userProfileDao.upsertProfile(current.copy(avatarFile = null, updatedAtMillis = System.currentTimeMillis()))
    }

    private fun UserProfileEntity.toDomain(): ProfileData = ProfileData(
        userId = userId,
        displayName = displayName,
        bio = bio,
        city = city,
        avatarFile = avatarFile,
        fitnessLevel = runCatching { Difficulty.valueOf(fitnessLevel) }.getOrDefault(Difficulty.MODERATE),
        createdAtMillis = createdAtMillis,
        updatedAtMillis = updatedAtMillis
    )
}

class ActivityRepositoryImpl(
    private val context: Context,
    private val trackDao: TrackDao,
    private val calculator: ActivityMetricsCalculator,
    private val gpxExporter: GpxExporter,
    private val achievementsRepository: AchievementsRepository
) : ActivityRepository {

    private val json = Json { ignoreUnknownKeys = true }

    override fun summaries(filterType: String?, sortBy: String): Flow<List<ActivitySummary>> {
        return trackDao.getAllSummaries().map { list ->
            val filtered = if (filterType.isNullOrBlank()) list else list.filter { it.activityType == filterType }
            when (sortBy) {
                "DATE_ASC" -> filtered.sortedBy { it.startedAtMillis }
                "DIST_DESC" -> filtered.sortedByDescending { it.distanceKm }
                "DIST_ASC" -> filtered.sortedBy { it.distanceKm }
                else -> filtered.sortedByDescending { it.startedAtMillis }
            }
        }
    }

    override fun observe(id: Long): Flow<ActivityDetail?> {
        return trackDao.getTrackById(id).map { it?.toDetail() }
    }

    override suspend fun loadPoints(id: Long): List<GeoPoint> = withContext(Dispatchers.IO) {
        val pointsJson = trackDao.getTrackPointsJson(id) ?: return@withContext emptyList()
        runCatching { json.decodeFromString<List<GeoPoint>>(pointsJson) }.getOrDefault(emptyList())
    }

    override suspend fun saveRecordedActivity(
        title: String,
        activityType: String,
        distanceKm: Double,
        elevationGainMeters: Int,
        durationSeconds: Long,
        startedAtMillis: Long,
        points: List<GeoPoint>,
        trailId: String?
    ): Long = withContext(Dispatchers.IO) {
        val metrics = calculator.calculate(points, durationSeconds)
        val now = System.currentTimeMillis()
        val entity = RecordedTrackEntity(
            uuid = UUID.randomUUID().toString(),
            userId = "local",
            title = title,
            activityType = activityType,
            trailId = trailId,
            distanceKm = distanceKm,
            elevationGainMeters = elevationGainMeters,
            durationSeconds = durationSeconds,
            movingTimeSeconds = metrics.movingTimeSeconds,
            maxAltitudeMeters = metrics.maxAltitudeMeters,
            minAltitudeMeters = metrics.minAltitudeMeters,
            startedAtMillis = startedAtMillis,
            pointsJson = json.encodeToString(points),
            updatedAtMillis = now
        )
        val id = trackDao.insertTrack(entity)
        achievementsRepository.recompute()
        id
    }

    override suspend fun update(
        id: Long,
        title: String,
        type: String,
        notes: String,
        rating: Int?,
        trailId: String?
    ) = withContext(Dispatchers.IO) {
        trackDao.updateDetails(id, title, type, notes, rating, trailId)
    }

    override suspend fun softDelete(id: Long) = withContext(Dispatchers.IO) {
        trackDao.softDeleteTrack(id)
    }

    override suspend fun restore(id: Long) = withContext(Dispatchers.IO) {
        trackDao.restoreTrack(id)
    }

    override suspend fun exportGpx(id: Long): String? = withContext(Dispatchers.IO) {
        val track = trackDao.getTrackEntity(id) ?: return@withContext null
        val points = loadPoints(id)
        val gpxXml = gpxExporter.buildGpxFromGeoPoints(track.title, points, track.startedAtMillis)

        val exportsDir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(exportsDir, "${track.uuid}.gpx")
        file.writeText(gpxXml)
        file.absolutePath
    }

    override suspend fun backfillMetrics() = withContext(Dispatchers.IO) {
        var batch = trackDao.getTracksNeedingBackfill(10)
        while (batch.isNotEmpty()) {
            for (track in batch) {
                val points = runCatching { json.decodeFromString<List<GeoPoint>>(track.pointsJson) }.getOrDefault(emptyList())
                if (points.isNotEmpty()) {
                    val metrics = calculator.calculate(points, track.durationSeconds)
                    trackDao.updateBackfilledMetrics(track.id, metrics.movingTimeSeconds, metrics.maxAltitudeMeters, metrics.minAltitudeMeters)
                } else {
                    trackDao.updateBackfilledMetrics(track.id, track.durationSeconds, null, null)
                }
            }
            batch = trackDao.getTracksNeedingBackfill(10)
        }
    }

    private fun RecordedTrackEntity.toDetail(): ActivityDetail = ActivityDetail(
        id = id,
        uuid = uuid,
        title = title,
        activityType = activityType,
        trailId = trailId,
        distanceKm = distanceKm,
        elevationGainMeters = elevationGainMeters,
        durationSeconds = durationSeconds,
        movingTimeSeconds = movingTimeSeconds,
        maxAltitudeMeters = maxAltitudeMeters,
        minAltitudeMeters = minAltitudeMeters,
        startedAtMillis = startedAtMillis,
        notes = notes,
        rating = rating,
        updatedAtMillis = updatedAtMillis
    )
}

class ListsRepositoryImpl(
    private val trailListDao: TrailListDao
) : ListsRepository {

    override fun lists(): Flow<List<ListWithCount>> = trailListDao.getListsWithCount()

    override fun listTrailIds(listId: String): Flow<List<String>> = trailListDao.getTrailIdsForList(listId)

    override suspend fun create(name: String): String = withContext(Dispatchers.IO) {
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        trailListDao.insertList(
            TrailListEntity(
                id = id,
                userId = "local",
                type = "CUSTOM",
                name = name.trim(),
                createdAtMillis = now,
                updatedAtMillis = now
            )
        )
        id
    }

    override suspend fun rename(listId: String, newName: String) = withContext(Dispatchers.IO) {
        if (listId !in SYSTEM_LIST_IDS) trailListDao.renameList(listId, newName.trim())
    }

    override suspend fun delete(listId: String) = withContext(Dispatchers.IO) {
        if (listId !in SYSTEM_LIST_IDS) trailListDao.softDeleteList(listId)
    }

    override suspend fun addTrail(listId: String, trailId: String) = withContext(Dispatchers.IO) {
        trailListDao.insertListItem(TrailListItemEntity(listId, trailId, System.currentTimeMillis()))
    }

    override suspend fun removeTrail(listId: String, trailId: String) = withContext(Dispatchers.IO) {
        trailListDao.deleteListItem(listId, trailId)
    }

    override fun membership(trailId: String): Flow<Set<String>> = trailListDao.getListsForTrail(trailId).map { it.toSet() }

    override suspend fun toggleFavorite(trailId: String) = withContext(Dispatchers.IO) {
        ensureFavoritesList()
        val isFav = trailListDao.isFavorite(trailId).first()
        if (isFav) {
            trailListDao.deleteListItem("local:favorites", trailId)
        } else {
            trailListDao.insertListItem(TrailListItemEntity("local:favorites", trailId, System.currentTimeMillis()))
        }
    }

    private suspend fun ensureFavoritesList() {
        if (trailListDao.getListById("local:favorites") == null) {
            val now = System.currentTimeMillis()
            trailListDao.insertList(TrailListEntity("local:favorites", "local", "FAVORITES", "", now, now))
        }
    }

    private companion object {
        val SYSTEM_LIST_IDS = setOf("local:favorites", "local:want_to_do")
    }
}

class CompletionsRepositoryImpl(
    private val trailCompletionDao: TrailCompletionDao,
    private val trailDao: TrailDao,
    private val achievementsRepository: AchievementsRepository
) : CompletionsRepository {

    override fun completions(): Flow<List<CompletionWithTrail>> {
        return combine(trailCompletionDao.getAllCompletions(), trailDao.getAllTrails()) { comps, trails ->
            val trailMap = trails.associateBy { it.id }
            comps.map { comp ->
                CompletionWithTrail(
                    completion = comp,
                    trail = trailMap[comp.trailId]?.toDomain()
                )
            }
        }
    }

    override suspend fun markCompleted(trailId: String, dateMillis: Long, activityId: Long?) = withContext(Dispatchers.IO) {
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        trailCompletionDao.insertCompletion(
            TrailCompletionEntity(
                id = id,
                userId = "local",
                trailId = trailId,
                completedAtMillis = dateMillis,
                activityId = activityId,
                source = if (activityId != null) "ACTIVITY" else "MANUAL",
                createdAtMillis = now,
                updatedAtMillis = now
            )
        )
        achievementsRepository.recompute()
    }

    override suspend fun unmark(completionId: String) = withContext(Dispatchers.IO) {
        trailCompletionDao.deleteCompletion(completionId)
        achievementsRepository.recompute()
    }

    override suspend fun unmarkByActivityId(activityId: Long) = withContext(Dispatchers.IO) {
        trailCompletionDao.deleteCompletionByActivityId(activityId)
        achievementsRepository.recompute()
    }

    override suspend fun unmarkAllForTrail(trailId: String) = withContext(Dispatchers.IO) {
        trailCompletionDao.deleteCompletionsForTrail(trailId)
        achievementsRepository.recompute()
    }

    override fun completionsForTrail(trailId: String): Flow<List<TrailCompletionEntity>> {
        return trailCompletionDao.getCompletionsForTrail(trailId)
    }

    override fun isCompleted(trailId: String): Flow<Boolean> = trailCompletionDao.isTrailCompleted(trailId)
}

class ReviewsRepositoryImpl(
    private val trailReviewDao: TrailReviewDao,
    private val trailDao: TrailDao,
    private val userProfileDao: UserProfileDao,
    private val achievementsRepository: AchievementsRepository
) : ReviewsRepository {

    override fun reviewsFor(trailId: String): Flow<List<Review>> {
        return trailReviewDao.getReviewsForTrail(trailId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun myReviews(): Flow<List<ReviewWithTrail>> {
        return combine(trailReviewDao.getMyReviews(), trailDao.getAllTrails()) { reviews, trails ->
            val trailMap = trails.associateBy { it.id }
            reviews.map { rev ->
                ReviewWithTrail(
                    review = rev.toDomain(),
                    trail = trailMap[rev.trailId]?.toDomain()
                )
            }
        }
    }

    override fun myReviewForTrail(trailId: String): Flow<Review?> {
        return trailReviewDao.observeMyReviewForTrail(trailId).map { it?.toDomain() }
    }

    override suspend fun upsertMyReview(
        trailId: String,
        rating: Int,
        text: String,
        visitedAtMillis: Long?
    ): String = withContext(Dispatchers.IO) {
        val existing = trailReviewDao.getMyReviewForTrail(trailId)
        val profile = userProfileDao.getProfile()
        val author = profile?.displayName?.ifBlank { "Hiker" } ?: "Hiker"
        val now = System.currentTimeMillis()
        val reviewId = existing?.id ?: UUID.randomUUID().toString()

        if (existing != null) {
            trailReviewDao.insertReview(
                existing.copy(
                    authorName = author,
                    rating = rating,
                    text = text,
                    visitedAtMillis = visitedAtMillis,
                    updatedAtMillis = now
                )
            )
        } else {
            trailReviewDao.insertReview(
                TrailReviewEntity(
                    id = reviewId,
                    userId = "local",
                    trailId = trailId,
                    authorName = author,
                    rating = rating,
                    text = text,
                    visitedAtMillis = visitedAtMillis,
                    createdAtMillis = now,
                    updatedAtMillis = now,
                    isSeed = 0
                )
            )
        }
        achievementsRepository.recompute()
        reviewId
    }

    override suspend fun softDelete(reviewId: String) = withContext(Dispatchers.IO) {
        trailReviewDao.softDeleteReview(reviewId)
    }

    override suspend fun restore(reviewId: String) = withContext(Dispatchers.IO) {
        trailReviewDao.restoreReview(reviewId)
    }

    override fun averageRating(trailId: String): Flow<Double> = trailReviewDao.getAverageRating(trailId)

    private fun TrailReviewEntity.toDomain(): Review {
        // Demo reviews are stored once in the Russian baseline; swap in the wording that
        // matches the current app language so they follow the rest of the UI.
        val seedText = if (isSeed == 1) ReviewSeedI18n.forSeed(id, AppLanguage.current().code) else null
        return Review(
            id = id,
            userId = userId,
            trailId = trailId,
            authorName = seedText?.authorName ?: authorName,
            rating = rating,
            text = seedText?.text ?: text,
            visitedAtMillis = visitedAtMillis,
            createdAtMillis = createdAtMillis,
            isSeed = isSeed == 1
        )
    }
}

class PhotosRepositoryImpl(
    private val context: Context,
    private val userPhotoDao: UserPhotoDao,
    private val achievementsRepository: AchievementsRepository
) : PhotosRepository {

    override fun photos(): Flow<List<UserPhoto>> = userPhotoDao.getAllPhotos().map { list -> list.map { UserPhoto.fromEntity(it) } }

    override fun forActivity(activityId: Long): Flow<List<UserPhoto>> =
        userPhotoDao.getPhotosForActivity(activityId).map { list -> list.map { UserPhoto.fromEntity(it) } }

    override fun forReview(reviewId: String): Flow<List<UserPhoto>> =
        userPhotoDao.getPhotosForReview(reviewId).map { list -> list.map { UserPhoto.fromEntity(it) } }

    override suspend fun addFromUri(
        uri: Uri,
        trailId: String?,
        activityId: Long?,
        reviewId: String?,
        caption: String
    ): UserPhoto = withContext(Dispatchers.IO) {
        val processed = ImageProcessor.processPhoto(context, uri) ?: error("Unable to process selected photo")
        val (fileName, targetFile) = moveProcessedPhoto(processed)

        val now = System.currentTimeMillis()
        val entity = UserPhotoEntity(
            id = UUID.randomUUID().toString(),
            userId = "local",
            fileName = fileName,
            trailId = trailId,
            activityId = activityId,
            reviewId = reviewId,
            caption = caption,
            createdAtMillis = now
        )
        userPhotoDao.insertPhoto(entity)
        achievementsRepository.recompute()
        UserPhoto.fromEntity(entity)
    }

    override suspend fun addFromCamera(
        photoFile: File,
        trailId: String?,
        activityId: Long?,
        reviewId: String?,
        caption: String
    ): UserPhoto = withContext(Dispatchers.IO) {
        val sourceUri = Uri.fromFile(photoFile)
        val processed = ImageProcessor.processPhoto(context, sourceUri) ?: error("Unable to process camera photo")
        val (fileName, targetFile) = moveProcessedPhoto(processed)
        if (photoFile.exists() && photoFile != targetFile) photoFile.delete()

        val now = System.currentTimeMillis()
        val entity = UserPhotoEntity(
            id = UUID.randomUUID().toString(),
            userId = "local",
            fileName = fileName,
            trailId = trailId,
            activityId = activityId,
            reviewId = reviewId,
            caption = caption,
            createdAtMillis = now
        )
        userPhotoDao.insertPhoto(entity)
        achievementsRepository.recompute()
        UserPhoto.fromEntity(entity)
    }

    override suspend fun softDelete(photoId: String) = withContext(Dispatchers.IO) {
        userPhotoDao.softDeletePhoto(photoId)
    }

    override suspend fun restore(photoId: String) = withContext(Dispatchers.IO) {
        userPhotoDao.restorePhoto(photoId)
    }

    override fun count(): Flow<Int> = userPhotoDao.getPhotosCount()

    private fun moveProcessedPhoto(processed: File): Pair<String, File> {
        val photosDir = File(context.filesDir, "photos").apply { mkdirs() }
        val fileName = "photo_${UUID.randomUUID()}.jpg"
        val targetFile = File(photosDir, fileName)
        processed.copyTo(targetFile, overwrite = true)
        if (processed != targetFile && processed.parentFile?.canonicalFile == File(context.cacheDir, "processed_images").canonicalFile) {
            processed.delete()
        }
        return fileName to targetFile
    }
}

class AchievementsRepositoryImpl(
    private val achievementDao: AchievementDao,
    private val trackDao: TrackDao,
    private val trailCompletionDao: TrailCompletionDao,
    private val trailDao: TrailDao,
    private val ecoReportDao: EcoReportDao,
    private val trailReviewDao: TrailReviewDao,
    private val userPhotoDao: UserPhotoDao
) : AchievementsRepository {

    private val _events = MutableSharedFlow<AchievementUnlocked>(extraBufferCapacity = 10)
    override val events: SharedFlow<AchievementUnlocked> = _events.asSharedFlow()

    override fun progress(): Flow<List<AchievementProgress>> {
        return combine(
            achievementDao.getUnlockedAchievements(),
            trackDao.countActivities(),
            trailCompletionDao.getAllCompletions(),
            ecoReportDao.getEcoReportsCount(),
            trailReviewDao.getMyReviews(),
            userPhotoDao.getPhotosCount()
        ) { values ->
            @Suppress("UNCHECKED_CAST")
            val unlockedEntities = values[0] as List<UnlockedAchievementEntity>
            val unlockedMap = unlockedEntities.associate { it.achievementId to it.unlockedAtMillis }
            val snapshot = buildSnapshot()
            AchievementEngine.evaluate(snapshot).map { prog ->
                val date = unlockedMap[prog.id]
                if (date != null) {
                    prog.copy(isUnlocked = true, unlockedAtMillis = date)
                } else {
                    prog
                }
            }
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun recompute() = withContext(Dispatchers.IO) {
        val snapshot = buildSnapshot()
        val evaluated = AchievementEngine.evaluate(snapshot)
        val currentlyUnlocked = achievementDao.getAllUnlockedList().map { it.achievementId }.toSet()

        val now = System.currentTimeMillis()
        for (ach in evaluated) {
            if (ach.isUnlocked && !currentlyUnlocked.contains(ach.id)) {
                achievementDao.unlockAchievement(
                    UnlockedAchievementEntity(
                        userId = "local",
                        achievementId = ach.id,
                        unlockedAtMillis = now
                    )
                )
                _events.emit(AchievementUnlocked(ach.id, now))
            }
        }
    }

    private suspend fun buildSnapshot(): AchievementSnapshot {
        val totalDistanceKm = trackDao.sumDistanceKm().firstOrNull() ?: 0.0
        val totalElevationGainMeters = trackDao.sumElevationGainMeters().firstOrNull() ?: 0
        val activitiesCount = trackDao.countActivities().firstOrNull() ?: 0
        val longestActivityKm = trackDao.maxDistanceKm().firstOrNull() ?: 0.0
        val maxAltitudeMeters = trackDao.maxAltitudeMeters().firstOrNull()

        val completions = trailCompletionDao.getAllCompletions().firstOrNull() ?: emptyList()
        val uniqueTrailIds = completions.mapTo(HashSet()) { it.trailId }

        val completedTrailObjects = if (uniqueTrailIds.isEmpty()) emptyList() else {
            trailDao.getAchievementInfo().filter { it.id in uniqueTrailIds }
        }

        val completedRegions = completedTrailObjects.map {
            runCatching { com.qazaqtour.app.core.domain.model.Region.valueOf(it.region) }.getOrDefault(com.qazaqtour.app.core.domain.model.Region.ALMATY)
        }.toSet()

        val completedHardTrail = completedTrailObjects.any { it.difficulty == "HARD" }

        val tracks = trackDao.getAllSummaries().firstOrNull() ?: emptyList()
        val earlyBirdActivity = tracks.any { track ->
            val localTime = Instant.ofEpochMilli(track.startedAtMillis).atZone(ZoneId.systemDefault()).toLocalTime()
            localTime.hour in 4..6
        }

        val ecoReportsCount = ecoReportDao.getEcoReportsCount().firstOrNull() ?: 0
        val myReviews = trailReviewDao.getMyReviews().firstOrNull() ?: emptyList()
        val reviewsCount = myReviews.count { it.isSeed == 0 }
        val photosCount = userPhotoDao.getPhotosCount().firstOrNull() ?: 0

        return AchievementSnapshot(
            totalDistanceKm = totalDistanceKm,
            totalElevationGainMeters = totalElevationGainMeters,
            activitiesCount = activitiesCount,
            uniqueTrailsCompleted = uniqueTrailIds.size,
            completedRegions = completedRegions,
            completedHardTrail = completedHardTrail,
            earlyBirdActivity = earlyBirdActivity,
            longestActivityKm = longestActivityKm,
            maxAltitudeMeters = maxAltitudeMeters,
            ecoReportsCount = ecoReportsCount,
            reviewsCount = reviewsCount,
            photosCount = photosCount
        )
    }
}

class StatsRepositoryImpl(
    private val trackDao: TrackDao,
    private val trailCompletionDao: TrailCompletionDao
) : StatsRepository {

    override fun stats(period: StatsPeriod): Flow<ProfileStats> {
        val fromMillis = periodStartMillis(period)
        return combine(
            trackDao.countActivities(fromMillis = fromMillis),
            trackDao.sumDistanceKm(fromMillis = fromMillis),
            trackDao.sumElevationGainMeters(fromMillis = fromMillis),
            trackDao.sumDurationSeconds(fromMillis = fromMillis),
            trackDao.maxDistanceKm(fromMillis = fromMillis),
            trackDao.maxAltitudeMeters(fromMillis = fromMillis),
            trailCompletionDao.getAllCompletions()
        ) { array: Array<Any?> ->
            val count = (array[0] as? Int) ?: 0
            val dist = (array[1] as? Double) ?: 0.0
            val elev = (array[2] as? Int) ?: 0
            val dur = (array[3] as? Long) ?: 0L
            val longest = (array[4] as? Double) ?: 0.0
            val maxAlt = array[5] as? Double
            @Suppress("UNCHECKED_CAST")
            val completions = (array[6] as? List<TrailCompletionEntity>) ?: emptyList()

            val uniqueCompleted = completions.filter { it.completedAtMillis >= fromMillis }.map { it.trailId }.distinct().size
            ProfileStats(
                activitiesCount = count,
                totalDistanceKm = dist,
                totalElevationGainMeters = elev,
                totalMovingTimeSeconds = dur,
                longestActivityKm = longest,
                maxAltitudeMeters = maxAlt,
                uniqueTrailsCompleted = uniqueCompleted
            )
        }
    }
}

class SettingsRepositoryImpl(
    private val context: Context,
    private val userPreferencesDataStore: UserPreferencesDataStore,
    private val userProfileDao: UserProfileDao,
    private val trackDao: TrackDao,
    private val trailListDao: TrailListDao,
    private val trailCompletionDao: TrailCompletionDao,
    private val trailReviewDao: TrailReviewDao,
    private val userPhotoDao: UserPhotoDao,
    private val achievementDao: AchievementDao,
    private val ecoReportDao: EcoReportDao,
    private val trailDao: TrailDao,
    private val gpxExporter: GpxExporter,
    private val database: com.qazaqtour.app.core.data.local.QazaqTourDatabase
) : SettingsRepository {

    private val json = Json { ignoreUnknownKeys = true; prettyPrint = true }

    override val language: Flow<String> = userPreferencesDataStore.languageFlow
    override val unitSystem: Flow<UnitSystem> = userPreferencesDataStore.unitSystemFlow.map { UnitSystem.fromString(it) }
    override val themeMode: Flow<String> = userPreferencesDataStore.themeModeFlow

    override suspend fun setLanguage(lang: String) = userPreferencesDataStore.setLanguage(lang)
    override suspend fun setUnitSystem(unit: UnitSystem) = userPreferencesDataStore.setUnitSystem(unit.name.lowercase())
    override suspend fun setThemeMode(mode: String) = userPreferencesDataStore.setThemeMode(mode)

    override suspend fun exportAllData(outputUri: Uri): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val outStream = context.contentResolver.openOutputStream(outputUri) ?: return@withContext false
            outStream.use {
                ZipOutputStream(outStream).use { zip ->
                    // 1. profile.json
                    val profile = userProfileDao.getProfile()
                    zip.putNextEntry(ZipEntry("profile.json"))
                    zip.write(json.encodeToString(profile?.toExportDto()).toByteArray())
                    zip.closeEntry()

                    // 2. activities.json and GPX files
                    val tracks = trackDao.getAllRecordedTracks().first()
                    zip.putNextEntry(ZipEntry("activities.json"))
                    zip.write(json.encodeToString(tracks.map { it.toExportDto() }).toByteArray())
                    zip.closeEntry()

                    for (tr in tracks) {
                        val points = runCatching { Json.decodeFromString<List<GeoPoint>>(tr.pointsJson) }.getOrDefault(emptyList())
                        val gpx = gpxExporter.buildGpxFromGeoPoints(tr.title, points, tr.startedAtMillis)
                        zip.putNextEntry(ZipEntry("activities/${tr.uuid}.gpx"))
                        zip.write(gpx.toByteArray())
                        zip.closeEntry()
                    }

                    // 3. lists.json
                    val lists = trailListDao.getListsWithCount().first().map { list ->
                        ExportTrailListDto(
                            id = list.id,
                            userId = list.userId,
                            type = list.type,
                            name = list.name,
                            createdAtMillis = list.createdAtMillis,
                            updatedAtMillis = list.updatedAtMillis,
                            trailIds = trailListDao.getTrailIdsForList(list.id).first()
                        )
                    }
                    zip.putNextEntry(ZipEntry("lists.json"))
                    zip.write(json.encodeToString(lists).toByteArray())
                    zip.closeEntry()

                    // 4. completions.json
                    val completions = trailCompletionDao.getAllCompletions().first()
                    zip.putNextEntry(ZipEntry("completions.json"))
                    zip.write(json.encodeToString(completions.map { it.toExportDto() }).toByteArray())
                    zip.closeEntry()

                    // 5. reviews.json (only user's reviews)
                    val myReviews = trailReviewDao.getMyReviews().first().filter { it.isSeed == 0 }
                    zip.putNextEntry(ZipEntry("reviews.json"))
                    zip.write(json.encodeToString(myReviews.map { it.toExportDto() }).toByteArray())
                    zip.closeEntry()

                    // 6. achievements.json
                    val achievements = achievementDao.getAllUnlockedList()
                    zip.putNextEntry(ZipEntry("achievements.json"))
                    zip.write(json.encodeToString(achievements.map { it.toExportDto() }).toByteArray())
                    zip.closeEntry()

                    // 7. photos
                    val photosDir = File(context.filesDir, "photos")
                    val photos = userPhotoDao.getAllPhotos().first()
                    zip.putNextEntry(ZipEntry("photos.json"))
                    zip.write(json.encodeToString(photos.map { it.toExportDto() }).toByteArray())
                    zip.closeEntry()
                    if (photosDir.exists()) {
                        photos.forEach { photo ->
                            val photoFile = File(photosDir, photo.fileName)
                            if (photoFile.isFile) {
                                zip.putNextEntry(ZipEntry("photos/${photoFile.name}"))
                                photoFile.inputStream().use { it.copyTo(zip) }
                                zip.closeEntry()
                            }
                        }
                    }

                    // 8. avatar.jpg
                    val avatarFile = profile?.avatarFile?.let { File(File(context.filesDir, "avatars"), it) }
                    if (avatarFile != null && avatarFile.exists()) {
                        zip.putNextEntry(ZipEntry("avatar.jpg"))
                        avatarFile.inputStream().use { it.copyTo(zip) }
                        zip.closeEntry()
                    }
                }
            }
            true
        }.getOrDefault(false)
    }

    override suspend fun deleteAllUserData() = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        database.withTransaction {
            trackDao.deleteAllUserTracks()
            ecoReportDao.deleteAllUserReports()
            trailListDao.deleteAllUserLists()
            trailCompletionDao.deleteAllUserCompletions()
            trailReviewDao.deleteAllUserReviews()
            userPhotoDao.deleteAllUserPhotos()
            achievementDao.deleteAllUserAchievements()
            trailDao.deleteUserCustomTrails()
            userProfileDao.deleteProfile()
            trailListDao.insertList(TrailListEntity("local:favorites", "local", "FAVORITES", "", now, now))
            trailListDao.insertList(TrailListEntity("local:want_to_do", "local", "WANT_TO_DO", "", now, now))
            userProfileDao.upsertProfile(UserProfileEntity("local", "", "", "", null, "MODERATE", now, now))
        }
        userPreferencesDataStore.clearUserProfile()

        // Stop active tracking service and reset recorded GPS points and durable snapshot
        withContext(Dispatchers.Main.immediate) {
            com.qazaqtour.app.feature.tracker.TrackingForegroundService.stopAndEraseSession(context)
        }

        // Attempt every directory before reporting an incomplete deletion.
        val directories = listOf(
            File(context.cacheDir, "camera"),
            File(context.cacheDir, "processed_images"),
            File(context.cacheDir, "exports"),
            File(context.filesDir, "photos"),
            File(context.filesDir, "avatars")
        )
        check(directories.map { it.deleteRecursively() }.all { it })
    }
}
