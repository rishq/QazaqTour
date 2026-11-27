package com.qazaqtour.app

import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.util.RouteGeometry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RouteGeometryTest {

    @Test
    fun `projection returns distance along the line`() {
        val points = listOf(
            RoutePoint(43.0, 76.90, 0.0),
            RoutePoint(43.0, 76.95, 0.0),
            RoutePoint(43.0, 77.00, 0.0)
        )
        val total = RouteGeometry.totalLengthMeters(points)
        val half = RouteGeometry.projectProgressMeters(points, 43.0, 76.95)
        assertEquals(total / 2.0, half, total * 0.01)
    }

    @Test
    fun `projection clamps to route ends`() {
        val points = listOf(
            RoutePoint(43.0, 76.90, 0.0),
            RoutePoint(43.0, 77.00, 0.0)
        )
        assertEquals(0.0, RouteGeometry.projectProgressMeters(points, 43.0, 76.80), 1.0)
        assertEquals(
            RouteGeometry.totalLengthMeters(points),
            RouteGeometry.projectProgressMeters(points, 43.0, 77.10),
            1.0
        )
    }

    @Test
    fun `bearing is cardinal`() {
        assertTrue(RouteGeometry.bearingDegrees(43.0, 76.9, 44.0, 76.9) < 1f)
        assertEquals(90f, RouteGeometry.bearingDegrees(43.0, 76.9, 43.0, 77.0), 1f)
    }

    @Test
    fun `elevation sampling keeps endpoints and stays under the limit`() {
        listOf(2, 90, 91, 100, 180, 500, 1000).forEach { count ->
            val points = (0 until count).map { index ->
                RoutePoint(43.0, 76.9 + index * 0.0001, 0.0)
            }
            val sampled = RouteGeometry.sampleForElevation(points)
            assertTrue("count=$count size=${sampled.size}", sampled.size <= 91)
            assertEquals(points.first(), sampled.first())
            assertEquals(points.last(), sampled.last())
        }
    }

    @Test
    fun `elevation sampling of a single point is empty`() {
        assertTrue(
            RouteGeometry.sampleForElevation(
                listOf(RoutePoint(43.0, 76.9, 0.0))
            ).isEmpty()
        )
    }
}
