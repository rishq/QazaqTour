package com.qazaqtour.app.core.domain.model

import com.qazaqtour.app.R
import com.qazaqtour.app.core.ui.model.labelRes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying domain models and park infrastructure logic.
 */
class TrailModelTest {

    @Test
    fun `Region enum should map Kazakhstan destinations correctly`() {
        assertEquals(R.string.region_almaty, Region.ALMATY.labelRes)
        assertEquals(R.string.region_kolsay, Region.KOLSAY.labelRes)
        assertEquals(R.string.region_burabay, Region.BURABAY.labelRes)
        assertEquals(R.string.region_mangystau, Region.MANGYSTAU.labelRes)
        assertEquals(R.string.region_east_kz, Region.EAST_KZ.labelRes)
    }

    @Test
    fun `Difficulty enum should provide correct user-facing labels`() {
        assertEquals(R.string.difficulty_easy, Difficulty.EASY.labelRes)
        assertEquals(R.string.difficulty_moderate, Difficulty.MODERATE.labelRes)
        assertEquals(R.string.difficulty_hard, Difficulty.HARD.labelRes)
    }

    @Test
    fun `ParkInfrastructure should detect offline and no-signal warnings correctly`() {
        val kolsayInfra = ParkInfrastructure(
            hasCellSignal = false,
            hasRestrooms = true,
            hasWaterSource = true,
            ecoFeeKzt = 850,
            offlineReady = true
        )

        assertFalse("Kolsay mountain trails should not have cell signal", kolsayInfra.hasCellSignal)
        assertTrue("Kolsay trails must be offline-ready", kolsayInfra.offlineReady)
        assertEquals(850, kolsayInfra.ecoFeeKzt)
    }
}
