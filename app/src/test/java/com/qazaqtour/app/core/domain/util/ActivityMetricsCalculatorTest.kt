package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ActivityMetricsCalculatorTest {

    private val calculator = ActivityMetricsCalculator()

    @Test
    fun `empty points list returns zero metrics and null altitudes`() {
        val result = calculator.calculate(emptyList())
        assertEquals(0.0, result.distanceMeters, 0.001)
        assertEquals(0.0, result.elevationGainMeters, 0.001)
        assertEquals(0L, result.movingTimeSeconds)
        assertNull(result.maxAltitudeMeters)
        assertNull(result.minAltitudeMeters)
        assertEquals(0.0, result.avgSpeedMps, 0.001)
    }

    @Test
    fun `single point list returns zero distance and point altitude`() {
        val pt = GeoPoint(43.123, 76.456, 1800.0, 5f, 1000L)
        val result = calculator.calculate(listOf(pt))
        assertEquals(0.0, result.distanceMeters, 0.001)
        assertEquals(0.0, result.elevationGainMeters, 0.001)
        assertEquals(0L, result.movingTimeSeconds)
        assertEquals(1800.0, result.maxAltitudeMeters!!, 0.001)
        assertEquals(1800.0, result.minAltitudeMeters!!, 0.001)
        assertEquals(0.0, result.avgSpeedMps, 0.001)
    }

    @Test
    fun `points with accuracy worse than 25m are filtered out`() {
        val p1 = GeoPoint(43.0, 76.0, 1000.0, 10f, 1000L)
        val bad = GeoPoint(43.001, 76.0, 1500.0, 35f, 2000L) // Bad accuracy > 25m
        val p2 = GeoPoint(43.0005, 76.0, 1005.0, 8f, 3000L)

        val result = calculator.calculate(listOf(p1, bad, p2))
        // Max alt should not be influenced by bad point (1500.0)
        assertEquals(1005.0, result.maxAltitudeMeters!!, 0.001)
    }

    @Test
    fun `microsteps under 2m do not accumulate distance`() {
        val p1 = GeoPoint(43.000000, 76.000000, 1000.0, 5f, 1000L)
        // 0.000005 deg lat is approx 0.55 meters (< 2m)
        val p2 = GeoPoint(43.000005, 76.000000, 1000.0, 5f, 2000L)

        val result = calculator.calculate(listOf(p1, p2))
        assertEquals(0.0, result.distanceMeters, 0.001)
    }

    @Test
    fun `pauses over 120 seconds are excluded from moving time`() {
        val p1 = GeoPoint(43.0, 76.0, 1000.0, 5f, 1000L)
        // 100 meters away, but after 300 seconds (dt = 300s > 120s pause)
        val p2 = GeoPoint(43.0009, 76.0, 1000.0, 5f, 301000L)

        val result = calculator.calculate(listOf(p1, p2))
        assertTrue(result.distanceMeters > 50.0)
        assertEquals(0L, result.movingTimeSeconds)
    }

    @Test
    fun `elevation hysteresis filters noise under 3m`() {
        val p1 = GeoPoint(43.0, 76.0, 1000.0, 5f, 1000L)
        val p2 = GeoPoint(43.0005, 76.0, 1002.5, 5f, 5000L) // +2.5m (< 3m)
        val p3 = GeoPoint(43.0010, 76.0, 1004.0, 5f, 10000L) // total +4.0m (>= 3m)

        val result = calculator.calculate(listOf(p1, p2, p3))
        assertEquals(4.0, result.elevationGainMeters, 0.001)
    }

    @Test
    fun `max and min altitude correctly tracked across track`() {
        val p1 = GeoPoint(43.0, 76.0, 1500.0, 5f, 1000L)
        val p2 = GeoPoint(43.001, 76.0, 2200.0, 5f, 2000L)
        val p3 = GeoPoint(43.002, 76.0, 1200.0, 5f, 3000L)

        val result = calculator.calculate(listOf(p1, p2, p3))
        assertEquals(2200.0, result.maxAltitudeMeters!!, 0.001)
        assertEquals(1200.0, result.minAltitudeMeters!!, 0.001)
    }

    @Test
    fun `GPS teleport is filtered out of distance and moving time`() {
        val start = GeoPoint(43.0, 76.0, 1000.0, 5f, 1_000L)
        // ~15 km in one second is physically impossible and must not inflate the track.
        val teleport = GeoPoint(43.1, 76.1, 1010.0, 5f, 2_000L)

        val result = calculator.calculate(listOf(start, teleport))

        assertEquals(0.0, result.distanceMeters, 0.001)
        assertEquals(0L, result.movingTimeSeconds)
    }

    @Test
    fun `distance and elevation match TrackMetricsCalculator on identical points`() {
        val points = listOf(
            GeoPoint(43.1000, 76.9000, 1500.0, 5f, 1000L),
            GeoPoint(43.1005, 76.9005, 1505.0, 5f, 3000L),
            GeoPoint(43.1010, 76.9010, 1510.0, 5f, 5000L),
            GeoPoint(43.1015, 76.9015, 1508.0, 5f, 7000L)
        )

        val realtimeCalc = TrackMetricsCalculator()
        var realtimeMetrics = com.qazaqtour.app.core.domain.model.TrackMetrics()
        for (pt in points) {
            realtimeMetrics = realtimeCalc.processPoint(pt)
        }

        val postHocResult = calculator.calculate(points)

        assertEquals(realtimeMetrics.distanceMeters, postHocResult.distanceMeters, 0.01)
        assertEquals(realtimeMetrics.elevationGainMeters, postHocResult.elevationGainMeters, 0.01)
    }
}
