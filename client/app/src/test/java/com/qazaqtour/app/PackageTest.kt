package com.qazaqtour.app

import org.junit.Assert.assertEquals
import org.junit.Test

class PackageTest {
    @Test
    fun applicationIdIsQazaqTour() {
        assertEquals("com.qazaqtour.app", BuildConfig.APPLICATION_ID)
    }
}
