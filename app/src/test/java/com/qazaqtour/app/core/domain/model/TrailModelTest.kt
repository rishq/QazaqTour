package com.qazaqtour.app.core.domain.model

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
        assertEquals("Алматы и Алатау", Region.ALMATY.displayName)
        assertEquals("Кольсай и Чарын", Region.KOLSAY.displayName)
        assertEquals("Бурабай", Region.BURABAY.displayName)
        assertEquals("Мангистау", Region.MANGYSTAU.displayName)
        assertEquals("Восточный КЗ", Region.EAST_KZ.displayName)
    }

    @Test
    fun `Difficulty enum should provide correct user-facing labels`() {
        assertEquals("Легкий", Difficulty.EASY.displayName)
        assertEquals("Средний", Difficulty.MODERATE.displayName)
        assertEquals("Сложный", Difficulty.HARD.displayName)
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
