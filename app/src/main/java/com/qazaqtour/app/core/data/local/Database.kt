package com.qazaqtour.app.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun fromGeoPointList(value: List<GeoPoint>): String = json.encodeToString(value)

    @TypeConverter
    fun toGeoPointList(value: String): List<GeoPoint> =
        runCatching { json.decodeFromString<List<GeoPoint>>(value) }.getOrDefault(emptyList())
}

@Database(
    entities = [
        TrailEntity::class,
        RecordedTrackEntity::class,
        EcoReportEntity::class,
        UserProfileEntity::class,
        TrailListEntity::class,
        TrailListItemEntity::class,
        TrailCompletionEntity::class,
        TrailReviewEntity::class,
        UserPhotoEntity::class,
        UnlockedAchievementEntity::class
    ],
    version = 5,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class QazaqTourDatabase : RoomDatabase() {
    abstract fun trailDao(): TrailDao
    abstract fun trackDao(): TrackDao
    abstract fun ecoReportDao(): EcoReportDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun trailListDao(): TrailListDao
    abstract fun trailCompletionDao(): TrailCompletionDao
    abstract fun trailReviewDao(): TrailReviewDao
    abstract fun userPhotoDao(): UserPhotoDao
    abstract fun achievementDao(): AchievementDao
}
