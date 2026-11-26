package com.qazaqtour.app.ui.map

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MapTapTest {
    @Test
    fun tappingNearPlaceOpensIt() {
        assertTrue(isNearPlace(43.0, 78.0, 43.2, 78.4))
    }

    @Test
    fun tappingFarNorthOrEastDoesNotOpenIt() {
        assertFalse(isNearPlace(43.0, 78.0, 45.0, 78.0))
        assertFalse(isNearPlace(43.0, 78.0, 43.0, 82.0))
    }
}
