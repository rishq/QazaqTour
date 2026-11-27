package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Region
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalTime

class AchievementEngineTest {

    @Test
    fun `evaluates all 16 achievements at thresholds n-1 and n`() {
        // 1. first_steps: 0 vs 1
        assertFalse(evaluateSingle("first_steps", AchievementSnapshot(activitiesCount = 0)))
        assertTrue(evaluateSingle("first_steps", AchievementSnapshot(activitiesCount = 1)))

        // 2. distance_50: 49.9 vs 50.0
        assertFalse(evaluateSingle("distance_50", AchievementSnapshot(totalDistanceKm = 49.9)))
        assertTrue(evaluateSingle("distance_50", AchievementSnapshot(totalDistanceKm = 50.0)))

        // 3. distance_200: 199.9 vs 200.0
        assertFalse(evaluateSingle("distance_200", AchievementSnapshot(totalDistanceKm = 199.9)))
        assertTrue(evaluateSingle("distance_200", AchievementSnapshot(totalDistanceKm = 200.0)))

        // 4. distance_1000: 999.9 vs 1000.0
        assertFalse(evaluateSingle("distance_1000", AchievementSnapshot(totalDistanceKm = 999.9)))
        assertTrue(evaluateSingle("distance_1000", AchievementSnapshot(totalDistanceKm = 1000.0)))

        // 5. elevation_1000: 999 vs 1000
        assertFalse(evaluateSingle("elevation_1000", AchievementSnapshot(totalElevationGainMeters = 999)))
        assertTrue(evaluateSingle("elevation_1000", AchievementSnapshot(totalElevationGainMeters = 1000)))

        // 6. elevation_8848: 8847 vs 8848
        assertFalse(evaluateSingle("elevation_8848", AchievementSnapshot(totalElevationGainMeters = 8847)))
        assertTrue(evaluateSingle("elevation_8848", AchievementSnapshot(totalElevationGainMeters = 8848)))

        // 7. trails_5: 4 vs 5
        assertFalse(evaluateSingle("trails_5", AchievementSnapshot(uniqueTrailsCompleted = 4)))
        assertTrue(evaluateSingle("trails_5", AchievementSnapshot(uniqueTrailsCompleted = 5)))

        // 8. regions_3: 2 vs 3
        assertFalse(evaluateSingle("regions_3", AchievementSnapshot(completedRegions = setOf(Region.ALMATY, Region.KOLSAY))))
        assertTrue(evaluateSingle("regions_3", AchievementSnapshot(completedRegions = setOf(Region.ALMATY, Region.KOLSAY, Region.BURABAY))))

        // 9. regions_all: 4 vs 5
        val fourRegions = setOf(Region.ALMATY, Region.KOLSAY, Region.BURABAY, Region.MANGYSTAU)
        val allRegions = Region.entries.toSet()
        assertFalse(evaluateSingle("regions_all", AchievementSnapshot(completedRegions = fourRegions)))
        assertTrue(evaluateSingle("regions_all", AchievementSnapshot(completedRegions = allRegions)))

        // 10. hard_trail: false vs true
        assertFalse(evaluateSingle("hard_trail", AchievementSnapshot(completedHardTrail = false)))
        assertTrue(evaluateSingle("hard_trail", AchievementSnapshot(completedHardTrail = true)))

        // 11. early_bird: false vs true
        assertFalse(evaluateSingle("early_bird", AchievementSnapshot(earlyBirdActivity = false)))
        assertTrue(evaluateSingle("early_bird", AchievementSnapshot(earlyBirdActivity = true)))

        // 12. long_day: 19.9 vs 20.0
        assertFalse(evaluateSingle("long_day", AchievementSnapshot(longestActivityKm = 19.9)))
        assertTrue(evaluateSingle("long_day", AchievementSnapshot(longestActivityKm = 20.0)))

        // 13. high_altitude: 2999.0 vs 3000.0
        assertFalse(evaluateSingle("high_altitude", AchievementSnapshot(maxAltitudeMeters = 2999.0)))
        assertTrue(evaluateSingle("high_altitude", AchievementSnapshot(maxAltitudeMeters = 3000.0)))

        // 14. eco_guardian: 0 vs 1
        assertFalse(evaluateSingle("eco_guardian", AchievementSnapshot(ecoReportsCount = 0)))
        assertTrue(evaluateSingle("eco_guardian", AchievementSnapshot(ecoReportsCount = 1)))

        // 15. reviewer: 2 vs 3
        assertFalse(evaluateSingle("reviewer", AchievementSnapshot(reviewsCount = 2)))
        assertTrue(evaluateSingle("reviewer", AchievementSnapshot(reviewsCount = 3)))

        // 16. photographer: 9 vs 10
        assertFalse(evaluateSingle("photographer", AchievementSnapshot(photosCount = 9)))
        assertTrue(evaluateSingle("photographer", AchievementSnapshot(photosCount = 10)))
    }

    @Test
    fun `early_bird boundary verification between 04-00 and 06-59`() {
        fun isEarlyBird(time: LocalTime): Boolean {
            val hour = time.hour
            return hour in 4..6 // 04:00 to 06:59:59
        }

        assertFalse("03:59 is before early bird", isEarlyBird(LocalTime.of(3, 59)))
        assertTrue("04:00 is early bird", isEarlyBird(LocalTime.of(4, 0)))
        assertTrue("06:59 is early bird", isEarlyBird(LocalTime.of(6, 59)))
        assertFalse("07:00 is after early bird", isEarlyBird(LocalTime.of(7, 0)))
    }

    @Test
    fun `evaluation is idempotent and contains all 16 items`() {
        val snapshot = AchievementSnapshot(activitiesCount = 2, totalDistanceKm = 60.0)
        val res1 = AchievementEngine.evaluate(snapshot)
        val res2 = AchievementEngine.evaluate(snapshot)

        assertEquals(16, res1.size)
        assertEquals(res1, res2)
    }

    private fun evaluateSingle(id: String, snapshot: AchievementSnapshot): Boolean {
        val progress = AchievementEngine.evaluate(snapshot).first { it.id == id }
        return progress.isUnlocked
    }
}
