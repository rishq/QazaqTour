package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests verifying GPS distance calculation, accuracy filtering, and elevation hysteresis.
 */
class TrackMetricsCalculatorTest {

    private lateinit var calculator: TrackMetricsCalculator

    @Before
    fun setUp() {
        calculator = TrackMetricsCalculator(
            maxAccuracyMeters = 25f,
            minStepMeters = 2.0,
            elevationHysteresisMeters = 3.0
        )
    }

    @Test
    fun `processPoint should ignore fixes with accuracy worse than 25 meters`() {
        val pt1 = GeoPoint(43.1287, 77.0805, 2260.0, 10.0f, 1000L)
        val ptBad = GeoPoint(43.1300, 77.0820, 2300.0, 35.0f, 2000L) // Bad accuracy: 35m > 25m

        calculator.processPoint(pt1)
        val metricsAfterBad = calculator.processPoint(ptBad)

        assertEquals(0.0, metricsAfterBad.distanceMeters, 0.001)
        assertEquals(0.0, metricsAfterBad.elevationGainMeters, 0.001)
    }

    @Test
    fun `processPoint should ignore micro-steps under 2 meters to filter stationary GPS drift`() {
        val pt1 = GeoPoint(43.1287000, 77.0805000, 2260.0, 5.0f, 1000L)
        // 0.000005 deg is ~0.55 meters, below 2.0m threshold
        val ptDrift = GeoPoint(43.1287050, 77.0805000, 2260.0, 5.0f, 2000L)

        calculator.processPoint(pt1)
        val metrics = calculator.processPoint(ptDrift)

        assertEquals(0.0, metrics.distanceMeters, 0.001)
    }

    @Test
    fun `processPoint should calculate accurate distance between Shymbulak and Talgar Pass`() {
        // Shymbulak ~43.1287, 77.0805 -> Talgar Pass ~43.1160, 77.0980 (approx 2000m straight line)
        val shymbulak = GeoPoint(43.1287, 77.0805, 2260.0, 8.0f, 1000L)
        val talgarPass = GeoPoint(43.1160, 77.0980, 3163.0, 8.0f, 5000L)

        calculator.processPoint(shymbulak)
        val metrics = calculator.processPoint(talgarPass)

        // Expected distance around 2020 meters +/- 50m
        assertTrue("Distance should be ~2020m, but was ${metrics.distanceMeters}", metrics.distanceMeters in 1950.0..2100.0)
    }

    @Test
    fun `elevation hysteresis should filter altitude noise smaller than 3 meters`() {
        val pt1 = GeoPoint(43.1287, 77.0805, 2000.0, 5.0f, 1000L)
        val ptNoise1 = GeoPoint(43.1288, 77.0806, 2002.0, 5.0f, 2000L) // +2.0m < 3.0m hysteresis
        val ptNoise2 = GeoPoint(43.1289, 77.0807, 1999.0, 5.0f, 3000L) // -1.0m

        calculator.processPoint(pt1)
        calculator.processPoint(ptNoise1)
        val metrics = calculator.processPoint(ptNoise2)

        assertEquals(0.0, metrics.elevationGainMeters, 0.001)
    }

    @Test
    fun `elevation hysteresis should accumulate real elevation gain exceeding 3 meters`() {
        val pt1 = GeoPoint(43.1287, 77.0805, 2000.0, 5.0f, 1000L)
        val ptClimb1 = GeoPoint(43.1289, 77.0807, 2010.0, 5.0f, 2000L) // +10m > 3m
        val ptClimb2 = GeoPoint(43.1291, 77.0809, 2025.0, 5.0f, 3000L) // +15m > 3m

        calculator.processPoint(pt1)
        calculator.processPoint(ptClimb1)
        val metrics = calculator.processPoint(ptClimb2)

        assertEquals(25.0, metrics.elevationGainMeters, 0.001)
    }

    @Test
    fun `reset should zero out metrics and clear previous anchor points`() {
        val pt1 = GeoPoint(43.1287, 77.0805, 2000.0, 5.0f, 1000L)
        val pt2 = GeoPoint(43.1300, 77.0820, 2020.0, 5.0f, 2000L)

        calculator.processPoint(pt1)
        calculator.processPoint(pt2)
        calculator.reset()

        val ptNew = GeoPoint(43.2000, 77.2000, 1000.0, 5.0f, 5000L)
        val metrics = calculator.processPoint(ptNew)

        assertEquals(0.0, metrics.distanceMeters, 0.001)
        assertEquals(0.0, metrics.elevationGainMeters, 0.001)
    }

    @Test
    fun `breakSegment keeps totals but does not bridge the paused gap`() {
        val pt1 = GeoPoint(43.1287, 77.0805, 2000.0, 5.0f, 1000L)
        val pt2 = GeoPoint(43.1300, 77.0820, 2020.0, 5.0f, 2000L)
        calculator.processPoint(pt1)
        val beforePause = calculator.processPoint(pt2)

        calculator.breakSegment()
        // Resumed ~8 km away and 500 m higher: neither should be counted.
        val resumed = calculator.processPoint(GeoPoint(43.2000, 77.1500, 2520.0, 5.0f, 9000L))

        assertEquals(beforePause.distanceMeters, resumed.distanceMeters, 0.001)
        assertEquals(beforePause.elevationGainMeters, resumed.elevationGainMeters, 0.001)
    }
}
