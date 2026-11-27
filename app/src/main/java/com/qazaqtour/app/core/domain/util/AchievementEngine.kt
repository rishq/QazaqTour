package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Region

data class AchievementSnapshot(
    val totalDistanceKm: Double = 0.0,
    val totalElevationGainMeters: Int = 0,
    val activitiesCount: Int = 0,
    val uniqueTrailsCompleted: Int = 0,
    val completedRegions: Set<Region> = emptySet(),
    val completedHardTrail: Boolean = false,
    val earlyBirdActivity: Boolean = false,
    val longestActivityKm: Double = 0.0,
    val maxAltitudeMeters: Double? = null,
    val ecoReportsCount: Int = 0,
    val reviewsCount: Int = 0,
    val photosCount: Int = 0
)

data class AchievementProgress(
    val id: String,
    val current: Double,
    val target: Double,
    val isUnlocked: Boolean
)

object AchievementEngine {

    val ALL_IDS = listOf(
        "first_steps",
        "distance_50",
        "distance_200",
        "distance_1000",
        "elevation_1000",
        "elevation_8848",
        "trails_5",
        "regions_3",
        "regions_all",
        "hard_trail",
        "early_bird",
        "long_day",
        "high_altitude",
        "eco_guardian",
        "reviewer",
        "photographer"
    )

    fun evaluate(snapshot: AchievementSnapshot): List<AchievementProgress> {
        return listOf(
            AchievementProgress(
                id = "first_steps",
                current = snapshot.activitiesCount.toDouble(),
                target = 1.0,
                isUnlocked = snapshot.activitiesCount >= 1
            ),
            AchievementProgress(
                id = "distance_50",
                current = snapshot.totalDistanceKm,
                target = 50.0,
                isUnlocked = snapshot.totalDistanceKm >= 50.0
            ),
            AchievementProgress(
                id = "distance_200",
                current = snapshot.totalDistanceKm,
                target = 200.0,
                isUnlocked = snapshot.totalDistanceKm >= 200.0
            ),
            AchievementProgress(
                id = "distance_1000",
                current = snapshot.totalDistanceKm,
                target = 1000.0,
                isUnlocked = snapshot.totalDistanceKm >= 1000.0
            ),
            AchievementProgress(
                id = "elevation_1000",
                current = snapshot.totalElevationGainMeters.toDouble(),
                target = 1000.0,
                isUnlocked = snapshot.totalElevationGainMeters >= 1000
            ),
            AchievementProgress(
                id = "elevation_8848",
                current = snapshot.totalElevationGainMeters.toDouble(),
                target = 8848.0,
                isUnlocked = snapshot.totalElevationGainMeters >= 8848
            ),
            AchievementProgress(
                id = "trails_5",
                current = snapshot.uniqueTrailsCompleted.toDouble(),
                target = 5.0,
                isUnlocked = snapshot.uniqueTrailsCompleted >= 5
            ),
            AchievementProgress(
                id = "regions_3",
                current = snapshot.completedRegions.size.toDouble(),
                target = 3.0,
                isUnlocked = snapshot.completedRegions.size >= 3
            ),
            AchievementProgress(
                id = "regions_all",
                current = snapshot.completedRegions.size.toDouble(),
                target = 5.0,
                isUnlocked = snapshot.completedRegions.size >= 5
            ),
            AchievementProgress(
                id = "hard_trail",
                current = if (snapshot.completedHardTrail) 1.0 else 0.0,
                target = 1.0,
                isUnlocked = snapshot.completedHardTrail
            ),
            AchievementProgress(
                id = "early_bird",
                current = if (snapshot.earlyBirdActivity) 1.0 else 0.0,
                target = 1.0,
                isUnlocked = snapshot.earlyBirdActivity
            ),
            AchievementProgress(
                id = "long_day",
                current = snapshot.longestActivityKm,
                target = 20.0,
                isUnlocked = snapshot.longestActivityKm >= 20.0
            ),
            AchievementProgress(
                id = "high_altitude",
                current = snapshot.maxAltitudeMeters ?: 0.0,
                target = 3000.0,
                isUnlocked = (snapshot.maxAltitudeMeters ?: 0.0) >= 3000.0
            ),
            AchievementProgress(
                id = "eco_guardian",
                current = snapshot.ecoReportsCount.toDouble(),
                target = 1.0,
                isUnlocked = snapshot.ecoReportsCount >= 1
            ),
            AchievementProgress(
                id = "reviewer",
                current = snapshot.reviewsCount.toDouble(),
                target = 3.0,
                isUnlocked = snapshot.reviewsCount >= 3
            ),
            AchievementProgress(
                id = "photographer",
                current = snapshot.photosCount.toDouble(),
                target = 10.0,
                isUnlocked = snapshot.photosCount >= 10
            )
        )
    }
}
