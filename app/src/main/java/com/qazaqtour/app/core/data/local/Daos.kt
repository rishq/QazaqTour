package com.qazaqtour.app.core.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

data class TrailAchievementInfo(val id: String, val region: String, val difficulty: String)

@Dao
interface TrailDao {
    @Query("SELECT EXISTS(SELECT 1 FROM trails)")
    suspend fun hasTrails(): Boolean

    @Query("SELECT name FROM trails")
    suspend fun getTrailNames(): List<String>

    @Query("SELECT id, region, difficulty FROM trails")
    suspend fun getAchievementInfo(): List<TrailAchievementInfo>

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

    @Query("DELETE FROM trails WHERE id LIKE 'user-%'")
    suspend fun deleteUserCustomTrails()
}

@Dao
interface TrackDao {
    @Query("SELECT id, uuid, title, activityType, trailId, distanceKm, elevationGainMeters, durationSeconds, movingTimeSeconds, maxAltitudeMeters, minAltitudeMeters, startedAtMillis, rating FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL ORDER BY startedAtMillis DESC")
    fun getAllSummaries(userId: String = "local"): Flow<List<ActivitySummary>>

    @Query("SELECT * FROM recorded_tracks WHERE id = :id AND deletedAtMillis IS NULL")
    fun getTrackById(id: Long): Flow<RecordedTrackEntity?>

    @Query("SELECT * FROM recorded_tracks WHERE id = :id")
    suspend fun getTrackEntity(id: Long): RecordedTrackEntity?

    @Query("SELECT pointsJson FROM recorded_tracks WHERE id = :id")
    suspend fun getTrackPointsJson(id: Long): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: RecordedTrackEntity): Long

    @Update
    suspend fun updateTrack(track: RecordedTrackEntity)

    @Query("UPDATE recorded_tracks SET deletedAtMillis = :deletedAt WHERE id = :id")
    suspend fun softDeleteTrack(id: Long, deletedAt: Long = System.currentTimeMillis())

    @Query("UPDATE recorded_tracks SET deletedAtMillis = NULL WHERE id = :id")
    suspend fun restoreTrack(id: Long)

    @Query("UPDATE recorded_tracks SET title = :title, activityType = :activityType, notes = :notes, rating = :rating, trailId = :trailId, updatedAtMillis = :updatedAt WHERE id = :id")
    suspend fun updateDetails(id: Long, title: String, activityType: String, notes: String, rating: Int?, trailId: String?, updatedAt: Long = System.currentTimeMillis())

    @Query("SELECT * FROM recorded_tracks WHERE movingTimeSeconds IS NULL AND deletedAtMillis IS NULL ORDER BY id ASC LIMIT :limit")
    suspend fun getTracksNeedingBackfill(limit: Int = 10): List<RecordedTrackEntity>

    @Query("UPDATE recorded_tracks SET movingTimeSeconds = :movingTime, maxAltitudeMeters = :maxAlt, minAltitudeMeters = :minAlt, updatedAtMillis = :updatedAt WHERE id = :id")
    suspend fun updateBackfilledMetrics(id: Long, movingTime: Long?, maxAlt: Double?, minAlt: Double?, updatedAt: Long = System.currentTimeMillis())

    // Hard delete for complete data wipe
    @Query("DELETE FROM recorded_tracks WHERE userId = :userId")
    suspend fun deleteAllUserTracks(userId: String = "local")

    // Stats aggregation
    @Query("SELECT COUNT(*) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun countActivities(userId: String = "local", fromMillis: Long = 0L): Flow<Int>

    @Query("SELECT COALESCE(SUM(distanceKm), 0.0) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun sumDistanceKm(userId: String = "local", fromMillis: Long = 0L): Flow<Double>

    @Query("SELECT COALESCE(SUM(elevationGainMeters), 0) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun sumElevationGainMeters(userId: String = "local", fromMillis: Long = 0L): Flow<Int>

    @Query("SELECT COALESCE(SUM(COALESCE(movingTimeSeconds, durationSeconds)), 0) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun sumDurationSeconds(userId: String = "local", fromMillis: Long = 0L): Flow<Long>

    @Query("SELECT MAX(maxAltitudeMeters) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun maxAltitudeMeters(userId: String = "local", fromMillis: Long = 0L): Flow<Double?>

    @Query("SELECT COALESCE(MAX(distanceKm), 0.0) FROM recorded_tracks WHERE userId = :userId AND deletedAtMillis IS NULL AND startedAtMillis >= :fromMillis")
    fun maxDistanceKm(userId: String = "local", fromMillis: Long = 0L): Flow<Double>

    // Legacy method for backward compatibility. New feature code should prefer summaries.
    @Query("SELECT * FROM recorded_tracks WHERE deletedAtMillis IS NULL ORDER BY startedAtMillis DESC")
    fun getAllRecordedTracks(): Flow<List<RecordedTrackEntity>>

}

@Dao
interface EcoReportDao {
    @Insert
    suspend fun insertEcoReport(report: EcoReportEntity): Long

    @Query("SELECT COUNT(*) FROM eco_reports WHERE userId = :userId")
    fun getEcoReportsCount(userId: String = "local"): Flow<Int>

    @Query("DELETE FROM eco_reports WHERE userId = :userId")
    suspend fun deleteAllUserReports(userId: String = "local")
}

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    fun getProfileFlow(userId: String = "local"): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    suspend fun getProfile(userId: String = "local"): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: UserProfileEntity)

    @Query("DELETE FROM user_profile WHERE userId = :userId")
    suspend fun deleteProfile(userId: String = "local")
}

data class ListWithCount(
    val id: String,
    val userId: String,
    val type: String,
    val name: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val itemCount: Int
)

@Dao
interface TrailListDao {
    @Query("SELECT l.id, l.userId, l.type, l.name, l.createdAtMillis, l.updatedAtMillis, COUNT(i.trailId) AS itemCount FROM trail_lists l LEFT JOIN trail_list_items i ON l.id = i.listId WHERE l.userId = :userId AND l.deletedAtMillis IS NULL GROUP BY l.id ORDER BY l.createdAtMillis ASC")
    fun getListsWithCount(userId: String = "local"): Flow<List<ListWithCount>>

    @Query("SELECT * FROM trail_lists WHERE id = :id AND deletedAtMillis IS NULL")
    suspend fun getListById(id: String): TrailListEntity?

    @Query("SELECT trailId FROM trail_list_items WHERE listId = :listId ORDER BY addedAtMillis DESC")
    fun getTrailIdsForList(listId: String): Flow<List<String>>

    @Query("SELECT i.listId FROM trail_list_items i INNER JOIN trail_lists l ON l.id = i.listId WHERE i.trailId = :trailId AND l.deletedAtMillis IS NULL")
    fun getListsForTrail(trailId: String): Flow<List<String>>

    @Query("SELECT EXISTS(SELECT 1 FROM trail_list_items WHERE listId = 'local:favorites' AND trailId = :trailId)")
    fun isFavorite(trailId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertList(list: TrailListEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertListItem(item: TrailListItemEntity)

    @Query("DELETE FROM trail_list_items WHERE listId = :listId AND trailId = :trailId")
    suspend fun deleteListItem(listId: String, trailId: String)

    @Query("UPDATE trail_lists SET name = :name, updatedAtMillis = :updatedAt WHERE id = :id")
    suspend fun renameList(id: String, name: String, updatedAt: Long = System.currentTimeMillis())

    @Query("UPDATE trail_lists SET deletedAtMillis = :deletedAt WHERE id = :id")
    suspend fun softDeleteList(id: String, deletedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM trail_lists WHERE userId = :userId")
    suspend fun deleteAllUserLists(userId: String = "local")
}

@Dao
interface TrailCompletionDao {
    @Query("SELECT * FROM trail_completions WHERE userId = :userId AND deletedAtMillis IS NULL ORDER BY completedAtMillis DESC")
    fun getAllCompletions(userId: String = "local"): Flow<List<TrailCompletionEntity>>

    @Query("SELECT * FROM trail_completions WHERE trailId = :trailId AND userId = :userId AND deletedAtMillis IS NULL ORDER BY completedAtMillis DESC")
    fun getCompletionsForTrail(trailId: String, userId: String = "local"): Flow<List<TrailCompletionEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM trail_completions WHERE trailId = :trailId AND userId = :userId AND deletedAtMillis IS NULL)")
    fun isTrailCompleted(trailId: String, userId: String = "local"): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletion(completion: TrailCompletionEntity)

    @Query("UPDATE trail_completions SET deletedAtMillis = :deletedAt WHERE id = :id")
    suspend fun deleteCompletion(id: String, deletedAt: Long = System.currentTimeMillis())

    @Query("UPDATE trail_completions SET deletedAtMillis = :deletedAt WHERE activityId = :activityId AND deletedAtMillis IS NULL")
    suspend fun deleteCompletionByActivityId(activityId: Long, deletedAt: Long = System.currentTimeMillis())

    @Query("UPDATE trail_completions SET deletedAtMillis = :deletedAt WHERE trailId = :trailId AND deletedAtMillis IS NULL")
    suspend fun deleteCompletionsForTrail(trailId: String, deletedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM trail_completions WHERE userId = :userId")
    suspend fun deleteAllUserCompletions(userId: String = "local")
}

data class TrailRatingStats(
    val trailId: String,
    val avgRating: Double,
    val reviewCount: Int
)

@Dao
interface TrailReviewDao {
    @Query("SELECT * FROM trail_reviews WHERE trailId = :trailId AND deletedAtMillis IS NULL ORDER BY createdAtMillis DESC")
    fun getReviewsForTrail(trailId: String): Flow<List<TrailReviewEntity>>

    @Query("SELECT * FROM trail_reviews WHERE userId = :userId AND isSeed = 0 AND deletedAtMillis IS NULL ORDER BY createdAtMillis DESC")
    fun getMyReviews(userId: String = "local"): Flow<List<TrailReviewEntity>>

    @Query("SELECT * FROM trail_reviews WHERE trailId = :trailId AND userId = :userId AND isSeed = 0 AND deletedAtMillis IS NULL LIMIT 1")
    fun observeMyReviewForTrail(trailId: String, userId: String = "local"): Flow<TrailReviewEntity?>

    @Query("SELECT * FROM trail_reviews WHERE trailId = :trailId AND userId = :userId AND isSeed = 0 AND deletedAtMillis IS NULL LIMIT 1")
    suspend fun getMyReviewForTrail(trailId: String, userId: String = "local"): TrailReviewEntity?

    @Query("SELECT COALESCE(AVG(rating), 0.0) FROM trail_reviews WHERE trailId = :trailId AND deletedAtMillis IS NULL")
    fun getAverageRating(trailId: String): Flow<Double>

    @Query("SELECT trailId, COALESCE(AVG(rating), 0.0) as avgRating, COUNT(*) as reviewCount FROM trail_reviews WHERE deletedAtMillis IS NULL GROUP BY trailId")
    fun getAllTrailRatingStats(): Flow<List<TrailRatingStats>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReview(review: TrailReviewEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSeedReview(review: TrailReviewEntity)

    @Query("UPDATE trail_reviews SET deletedAtMillis = :deletedAt WHERE id = :id")
    suspend fun softDeleteReview(id: String, deletedAt: Long = System.currentTimeMillis())

    @Query("UPDATE trail_reviews SET deletedAtMillis = NULL WHERE id = :id")
    suspend fun restoreReview(id: String)

    @Query("DELETE FROM trail_reviews WHERE userId = :userId AND isSeed = 0")
    suspend fun deleteAllUserReviews(userId: String = "local")
}

@Dao
interface UserPhotoDao {
    @Query("SELECT * FROM user_photos WHERE userId = :userId AND deletedAtMillis IS NULL ORDER BY createdAtMillis DESC")
    fun getAllPhotos(userId: String = "local"): Flow<List<UserPhotoEntity>>

    @Query("SELECT * FROM user_photos WHERE activityId = :activityId AND deletedAtMillis IS NULL ORDER BY createdAtMillis ASC")
    fun getPhotosForActivity(activityId: Long): Flow<List<UserPhotoEntity>>

    @Query("SELECT * FROM user_photos WHERE reviewId = :reviewId AND deletedAtMillis IS NULL ORDER BY createdAtMillis ASC")
    fun getPhotosForReview(reviewId: String): Flow<List<UserPhotoEntity>>

    @Query("SELECT COUNT(*) FROM user_photos WHERE userId = :userId AND deletedAtMillis IS NULL")
    fun getPhotosCount(userId: String = "local"): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: UserPhotoEntity)

    @Query("UPDATE user_photos SET deletedAtMillis = :deletedAt WHERE id = :id")
    suspend fun softDeletePhoto(id: String, deletedAt: Long = System.currentTimeMillis())

    @Query("UPDATE user_photos SET deletedAtMillis = NULL WHERE id = :id")
    suspend fun restorePhoto(id: String)

    @Query("DELETE FROM user_photos WHERE userId = :userId")
    suspend fun deleteAllUserPhotos(userId: String = "local")
}

@Dao
interface AchievementDao {
    @Query("SELECT * FROM unlocked_achievements WHERE userId = :userId")
    fun getUnlockedAchievements(userId: String = "local"): Flow<List<UnlockedAchievementEntity>>

    @Query("SELECT * FROM unlocked_achievements WHERE userId = :userId")
    suspend fun getAllUnlockedList(userId: String = "local"): List<UnlockedAchievementEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun unlockAchievement(achievement: UnlockedAchievementEntity)

    @Query("DELETE FROM unlocked_achievements WHERE userId = :userId")
    suspend fun deleteAllUserAchievements(userId: String = "local")
}
