package com.qazaqtour.app.core.ui.model

import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TrailPresentationTest {

    private fun createDummyTrail(
        id: String,
        name: String,
        region: Region,
        difficulty: Difficulty,
        startLat: Double,
        startLon: Double
    ): Trail = Trail(
        id = id,
        name = name,
        region = region,
        difficulty = difficulty,
        distanceKm = 10.0,
        elevationGainMeters = 500,
        durationMinutes = 180,
        description = "Test description",
        imageResName = "trail_img",
        gpxAssetPath = "",
        startLat = startLat,
        startLon = startLon,
        routePoints = emptyList(),
        infrastructure = ParkInfrastructure(
            hasCellSignal = true,
            hasRestrooms = true,
            hasWaterSource = true,
            ecoFeeKzt = 500,
            offlineReady = true
        ),
        isSavedOffline = false
    )

    @Test
    fun `category classification matches lakes, canyons, mountains, and history`() {
        val kolsay = createDummyTrail("kolsay-lakes", "Kolsay Lakes", Region.KOLSAY, Difficulty.MODERATE, 42.98, 78.32)
        assertEquals(R.string.category_lakes, TrailPresentation.getCategoryRes(kolsay))

        val charyn = createDummyTrail("charyn-canyon", "Charyn Canyon", Region.KOLSAY, Difficulty.EASY, 43.35, 79.08)
        assertEquals(R.string.category_canyons, TrailPresentation.getCategoryRes(charyn))

        val furmanov = createDummyTrail("furmanov-peak", "Furmanov Peak", Region.ALMATY, Difficulty.HARD, 43.14, 77.08)
        assertEquals(R.string.category_mountains, TrailPresentation.getCategoryRes(furmanov))

        val altynEmel = createDummyTrail("altyn-emel", "Singing Dune", Region.ALMATY, Difficulty.EASY, 43.88, 78.56)
        assertEquals(R.string.category_history, TrailPresentation.getCategoryRes(altynEmel))
    }

    @Test
    fun `area subtitle matches administrative region`() {
        assertEquals(R.string.area_almaty_region, TrailPresentation.getAreaSubtitleRes(Region.ALMATY))
        assertEquals(R.string.area_almaty_region, TrailPresentation.getAreaSubtitleRes(Region.KOLSAY))
        assertEquals(R.string.area_akmola_region, TrailPresentation.getAreaSubtitleRes(Region.BURABAY))
        assertEquals(R.string.area_mangystau_region, TrailPresentation.getAreaSubtitleRes(Region.MANGYSTAU))
        assertEquals(R.string.area_east_kz_region, TrailPresentation.getAreaSubtitleRes(Region.EAST_KZ))
        assertEquals(R.string.area_turkestan_region, TrailPresentation.getAreaSubtitleRes(Region.SOUTH_KZ))
    }

    @Test
    fun `primary tag corresponds to difficulty level`() {
        assertEquals(R.string.tag_family, TrailPresentation.getPrimaryTagRes(Difficulty.EASY))
        assertEquals(R.string.tag_trekking, TrailPresentation.getPrimaryTagRes(Difficulty.MODERATE))
        assertEquals(R.string.tag_hard_hike, TrailPresentation.getPrimaryTagRes(Difficulty.HARD))
    }

    @Test
    fun `formatRating formats average rating and review count correctly`() {
        assertNull(TrailPresentation.formatRating(0.0, 0))
        assertNull(TrailPresentation.formatRating(4.5, 0))
        assertNull(TrailPresentation.formatRating(0.0, 5))

        val formatted = TrailPresentation.formatRating(4.5, 2)
        assertNotNull(formatted)
        assertTrue(formatted!!.startsWith("★ 4"))
        assertTrue(formatted.endsWith("· 2"))
    }

    @Test
    fun `haversine calculation accurately measures distance between coordinates`() {
        // Almaty to Astana is approximately 970 km direct distance
        val dist = TrailPresentation.haversineKm(43.2389, 76.8897, 51.1694, 71.4491)
        assertTrue("Distance should be between 900 and 1100 km, was $dist", dist in 900.0..1100.0)
    }
}
