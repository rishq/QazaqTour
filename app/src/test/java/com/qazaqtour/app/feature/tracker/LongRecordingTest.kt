package com.qazaqtour.app.feature.tracker

import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToStream
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayOutputStream

class LongRecordingTest {
    @OptIn(ExperimentalSerializationApi::class)
    @Test
    fun tenHoursOfFixesPreserveSnapshotsAndRecoveryFormat() {
        val service = TrackingForegroundService
        service.clearPoints()
        try {
            val start = 1_700_000_000_000L
            val count = 12_000
            val clock = SessionClock().running(start)
            val began = System.nanoTime()
            repeat(count / 2) { service.addPoint(fix(start, it)) }
            val half = service.snapshotPoints()
            repeat(count / 2) { service.addPoint(fix(start, it + count / 2)) }
            val elapsed = (System.nanoTime() - began) / 1_000_000
            println("Append 12000 GPS points in $elapsed ms")
            val snapshot = TrackingSession(
                points = service.snapshotPoints(),
                paused = true,
                clock = clock.paused(start + count * 3000L),
                breaks = listOf(half.size)
            )
            service.clearPoints()
            assertTrue(service.snapshotPoints().isEmpty())
            assertEquals(6000, half.size)
            assertEquals(fix(start, 5999), half.last())
            assertEquals(count, snapshot.points.size)
            assertEquals(36_000_000L, snapshot.clock.activeMillis)
            val output = ByteArrayOutputStream()
            Json.encodeToStream(snapshot, output)
            val text = output.toString("UTF-8")
            assertEquals(Json.encodeToString(snapshot), text)
            assertEquals(snapshot, Json.decodeFromString<TrackingSession>(text))
        } finally {
            service.clearPoints()
        }
    }

    private fun fix(start: Long, i: Int) =
        GeoPoint(43.0 + i * 0.00002, 77.0, 850.0, 5f, start + i * 3000L)
}
