package com.qazaqtour.app.ui.map

import org.junit.Assert.assertEquals
import org.junit.Test

class MapAssetsTest {
    @Test
    fun bundledStylePathIsUsed() {
        assertEquals("map/demo-style.json", MapAssets.stylePath())
    }
}
