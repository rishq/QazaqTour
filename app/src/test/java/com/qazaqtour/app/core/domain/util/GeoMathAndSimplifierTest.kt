package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeoMathAndSimplifierTest {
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
