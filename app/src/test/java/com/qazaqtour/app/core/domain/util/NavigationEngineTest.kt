package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.model.RouteStep
import com.qazaqtour.app.core.domain.model.TravelMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NavigationEngineTest {

    // ~1113 m north along a meridian, then ~813 m east.
    private val corner = RoutePoint(43.01, 76.0, 0.0)
    private val route = RoutePlan(
        points = listOf(RoutePoint(43.0, 76.0, 0.0), corner, RoutePoint(43.01, 76.01, 0.0)),
        distanceMeters = 1925.0,
        durationSeconds = 1000.0,
        mode = TravelMode.WALK,
        steps = listOf(
            RouteStep("depart", null, "A", 1112.0),
            RouteStep("turn", "right", "B", 813.0),
            RouteStep("arrive", null, "B", 0.0)
        )
    )

    @Test
    fun reportsNextTurnAndRemaining() {
        val progress = NavigationEngine(route).update(43.005, 76.0, 5f)
        assertEquals("right", progress.nextStep?.modifier)
        assertEquals(556.0, progress.distanceToNextMeters, 5.0)
        assertEquals(1369.0, progress.remainingMeters, 10.0)
        assertTrue(progress.remainingSeconds in 650.0..750.0)
        assertFalse(progress.offRoute)
    }

    @Test
    fun offRouteNeedsSeveralFixesAndKeepsProgress() {
        val engine = NavigationEngine(route)
        val before = engine.update(43.005, 76.0, 5f).remainingMeters
        assertFalse(engine.update(43.005, 76.003, 5f).offRoute)
        assertFalse(engine.update(43.005, 76.003, 5f).offRoute)
        val third = engine.update(43.005, 76.003, 5f)
        assertTrue(third.offRoute)
        assertEquals(before, third.remainingMeters, 0.001)
    }

    @Test
    fun arrivesAtTheEndWithNoTurnLeft() {
        val engine = NavigationEngine(route)
        engine.update(43.01, 76.002, 5f)
        val end = engine.update(43.01, 76.01, 5f)
        assertTrue(end.arrived)
        assertNull(end.nextStep)
    }

    @Test
    fun speedLimitOnlyFromExplicitTagsOnAlignedRoads() {
        assertEquals(60, SpeedLimits.parseKmh("60"))
        assertEquals(48, SpeedLimits.parseKmh("30 mph"))
        assertNull(SpeedLimits.parseKmh("RU:urban"))
        val northSouth = listOf(SpeedLimitWay(60, listOf(43.0 to 76.0, 43.01 to 76.0)))
        assertEquals(60, SpeedLimits.match(northSouth, 43.005, 76.00005, 182f))
        assertNull(SpeedLimits.match(northSouth, 43.005, 76.00005, 90f))
        assertNull(SpeedLimits.match(northSouth, 43.005, 76.001, 0f))
    }
}
