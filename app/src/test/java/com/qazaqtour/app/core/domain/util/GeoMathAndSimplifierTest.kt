package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeoMathAndSimplifierTest {
    @Test
    fun closedTrackPreservesTurnsAndDropsCollinearFixes() {
        val points = listOf(
            43.0 to 77.0, 43.0 to 77.001, 43.0 to 77.002,
            43.001 to 77.002, 43.002 to 77.002, 43.0 to 77.0
        ).mapIndexed { index, (lat, lon) -> GeoPoint(lat, lon, 0.0, 5f, index.toLong()) }

        assertEquals(listOf(points[0], points[2], points[4], points[5]), TrackSimplifier.simplify(points))
        assertEquals(listOf(points.first(), points.last()), TrackSimplifier.simplify(points, 500.0))
    }

    @Test
    fun `haversine handles identical, antipodal and invalid coordinates`() {
        assertEquals(0.0, GeoMath.haversineMeters(43.0, 77.0, 43.0, 77.0), 0.0)
        assertTrue(GeoMath.haversineMeters(0.0, 0.0, 0.0, 180.0).isFinite())
        assertEquals(0.0, GeoMath.haversineMeters(Double.NaN, 0.0, 0.0, 0.0), 0.0)
    }

    @Test
    fun `simplifier handles twenty thousand points without recursive overflow`() {
        val points = (0 until 20_000).map { index ->
            GeoPoint(43.0 + index * 0.000001, 77.0 + index * 0.000001, 1000.0, 5f, index.toLong())
        }
        val simplified = TrackSimplifier.simplify(points, toleranceMeters = 1.0, maxPoints = 1_500)
        assertTrue(simplified.isNotEmpty())
        assertEquals(points.first(), simplified.first())
        assertEquals(points.last(), simplified.last())
    }
}
