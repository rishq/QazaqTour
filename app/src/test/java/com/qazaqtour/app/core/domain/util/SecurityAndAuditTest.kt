package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.data.local.ReviewSeed
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.feature.tracker.TrackingForegroundService
import com.qazaqtour.app.feature.tracker.TrackerUiState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SecurityAndAuditTest {

    @Test
    fun newTrackRequiresFinishedRestoreAndNoExistingRecording() {
        val restoring = TrackerUiState()
        assertFalse(restoring.canStart)
        val ready = restoring.copy(isRestoring = false)
        assertTrue(ready.canStart)
        assertFalse(ready.copy(isRecording = true).canStart)
        assertFalse(ready.copy(isRecording = true, isPaused = true).canStart)
    }

    @Test
    fun `TrackingForegroundService clearPoints resets in-memory points state`() {
        TrackingForegroundService.clearPoints()
        assertEquals(0, TrackingForegroundService.recordedPoints.value.size)

        TrackingForegroundService.addPoint(GeoPoint(43.0, 76.0, 1000.0, 5f, 1000L))
        TrackingForegroundService.addPoint(GeoPoint(43.1, 76.1, 1100.0, 5f, 2000L))
        assertEquals(2, TrackingForegroundService.recordedPoints.value.size)

        TrackingForegroundService.clearPoints()
        assertTrue(TrackingForegroundService.recordedPoints.value.isEmpty())
    }

    @Test
    fun `ReviewSeed only contains seed identifiers starting with seed-`() {
        val seeds = ReviewSeed.SEED_REVIEWS
        assertTrue(seeds.isNotEmpty())
        for (seed in seeds) {
            assertTrue(seed.id.startsWith("seed-"))
            assertTrue(seed.rating in 1..5)
        }
    }
}
