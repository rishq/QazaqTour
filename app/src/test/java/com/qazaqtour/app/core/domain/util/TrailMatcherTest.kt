package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class TrailMatcherTest {

    private fun createTrail(id: String, name: String, lat: Double, lon: Double): Trail {
        return Trail(
            id = id,
            name = name,
            region = Region.ALMATY,
            difficulty = Difficulty.EASY,
            distanceKm = 5.0,
            elevationGainMeters = 200,
            durationMinutes = 60,
            description = "",
            imageResName = "",
            gpxAssetPath = "",
            startLat = lat,
            startLon = lon,
            infrastructure = ParkInfrastructure(true, true, true, 0, true)
        )
    }

    @Test
    fun `empty trail list returns null`() {
        val result = TrailMatcher.suggest(43.123, 76.456, emptyList())
        assertNull(result)
    }

    @Test
    fun `suggests trail within 1500m radius`() {
        val trail = createTrail("t1", "Near Trail", 43.1000, 76.9000)
        // ~500m away
        val result = TrailMatcher.suggest(43.1040, 76.9000, listOf(trail))
        assertNotNull(result)
        assertEquals("t1", result?.id)
    }

    @Test
    fun `returns null if trail is outside 1500m radius`() {
        val trail = createTrail("t1", "Far Trail", 43.1000, 76.9000)
        // ~3300m away (0.03 deg lat)
        val result = TrailMatcher.suggest(43.1300, 76.9000, listOf(trail))
        assertNull(result)
    }

    @Test
    fun `picks closest candidate when multiple are within radius`() {
        val t1 = createTrail("t1", "1000m away", 43.1090, 76.9000)
        val t2 = createTrail("t2", "300m away", 43.1027, 76.9000)
        val t3 = createTrail("t3", "1200m away", 43.1108, 76.9000)

        val result = TrailMatcher.suggest(43.1000, 76.9000, listOf(t1, t2, t3))
        assertEquals("t2", result?.id)
    }
}
