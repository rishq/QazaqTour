package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RouteTest {
    private val route = HikingRoute(
        id = "test",
        placeId = "kolsai",
        name = "Тест",
        subtitle = "Тест",
        description = "Тест",
        activity = "Hiking",
        difficulty = "Лёгкий",
        durationMin = 30,
        ascentM = 10,
        descentM = 5,
        points = listOf(
            RoutePoint(0.0, 0.0, 100),
            RoutePoint(0.0, 0.001, 110),
            RoutePoint(0.0, 0.002, 105),
        ),
        steps = listOf(
            RouteStep(0.0, "Старт"),
            RouteStep(111.0, "Поверните направо"),
            RouteStep(222.0, "Финиш"),
        ),
    )

    @Test
    fun nearestPointOnRouteReturnsProgressAndOffset() {
        val onRoute = nearestOnRoute(route, 0.0, 0.001)
        assertEquals(111.0, onRoute.progressM, 2.0)
        assertEquals(0.0, onRoute.offRouteM, 2.0)

        val offRoute = nearestOnRoute(route, 0.001, 0.001)
        assertEquals(111.0, offRoute.offRouteM, 3.0)
    }

    @Test
    fun trackerAddsDistanceAndAscentOnlyWhileMoving() {
        val tracker = RouteTracker(route)
        tracker.start(1_000)
        tracker.addLocation(0.0, 0.0, 100.0, 1.2f, 5f, 1_000)
        tracker.addLocation(0.0, 0.001, 110.0, 1.2f, 5f, 2_000)
        tracker.tick(61_000, autoPause = false)
        val moving = tracker.snapshot(61_000)

        assertEquals(111.0, moving.distanceM, 5.0)
        assertEquals(10.0, moving.ascentM, 1.0)
        assertEquals(111.0, moving.remainingM, 5.0)
        assertFalse(moving.arrived)

        tracker.pause(61_000)
        tracker.addLocation(0.0, 0.0015, 110.0, 0f, 5f, 71_000)
        assertEquals(111.0, tracker.snapshot(71_000).distanceM, 5.0)

        tracker.resume(71_000)
        tracker.addLocation(0.0, 0.002, 105.0, 1.2f, 5f, 81_000)
        tracker.tick(81_000, autoPause = false)
        val finished = tracker.snapshot(81_000)
        assertEquals(166.5, finished.distanceM, 6.0)
        assertTrue(finished.arrived)
    }

    @Test
    fun distanceComesFromRouteGeometry() {
        assertEquals(route.totalM, route.distanceM, 0.001)
        assertEquals(222.4, route.distanceM, 1.0)
    }

    @Test
    fun pausedElevationDoesNotLeakIntoAscent() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 1.2f, 5f, 1_000)
        tracker.pause(2_000)
        tracker.addLocation(0.0, 0.001, 150.0, 0f, 5f, 3_000)
        tracker.addLocation(0.0, 0.0015, 160.0, 0f, 5f, 4_000)
        tracker.resume(5_000)
        tracker.addLocation(0.0, 0.002, 165.0, 1.2f, 5f, 6_000)

        val snapshot = tracker.snapshot(6_000)
        assertEquals(5.0, snapshot.ascentM, 1.0)
        assertEquals(55.6, snapshot.distanceM, 2.0)
    }

    @Test
    fun offRouteAppearsAfterEightSeconds() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.001, 0.001, 100.0, 0f, 5f, 1_000)
        assertFalse(tracker.snapshot(5_000).offRoute)
        assertTrue(tracker.snapshot(10_000).offRoute)
    }

    @Test
    fun autoPauseStopsTimerAfterInactivity() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 0f, 5f, 1_000)
        tracker.tick(40_000, autoPause = true)
        assertTrue(tracker.snapshot(40_000).autoPaused)
        val frozen = tracker.snapshot(40_000).elapsedMs
        tracker.tick(50_000, autoPause = true)
        assertEquals(frozen, tracker.snapshot(50_000).elapsedMs)
    }

    @Test
    fun autoPauseWaitsForFirstFix() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.tick(60_000, autoPause = true)
        assertFalse(tracker.snapshot(60_000).autoPaused)
    }

    @Test
    fun elevationInterpolatesAlongRoute() {
        assertEquals(100, route.elevationAt(0.0))
        assertEquals(110, route.elevationAt(route.cumulativeM[1]))
        assertEquals(105, route.elevationAt(route.totalM))
    }

    @Test
    fun formattingMatchesRussianUi() {
        assertEquals("850 м", formatDistance(850.0))
        assertEquals("9,9 км", formatDistance(9_869.0))
        assertEquals("3 ч 05 мин", formatDuration(185))
        assertEquals("45 мин", formatDuration(45))
        assertEquals("12:30 /км", formatPace(12.5))
        assertEquals("—", formatPace(null))
        assertEquals("00:00", formatClock(0))
        assertEquals("1:05:12", formatClock(3_912_000))
        assertEquals("4,5 км/ч", formatSpeed(4.5))
    }

    @Test
    fun durationDependsOnActivity() {
        assertEquals(30, route.durationFor("Хайкинг"))
        assertEquals(34, route.durationFor("Прогулка"))
        assertEquals(14, route.durationFor("Велосипед"))
    }

    private val loopRoute = HikingRoute(
        id = "loop",
        placeId = "kolsai",
        name = "Кольцо",
        subtitle = "Тест",
        description = "Тест",
        activity = "Hiking",
        difficulty = "Лёгкий",
        durationMin = 20,
        ascentM = 0,
        descentM = 0,
        points = listOf(
            RoutePoint(0.0, 0.0, 100),
            RoutePoint(0.0, 0.001, 100),
            RoutePoint(0.001, 0.001, 100),
            RoutePoint(0.001, 0.0, 100),
            RoutePoint(0.0, 0.0, 100),
        ),
        steps = listOf(
            RouteStep(0.0, "Старт"),
            RouteStep(111.0, "Поверните направо"),
        ),
    )

    @Test
    fun loopRouteFirstFixStaysAtStart() {
        // The finish segment is physically closer than the start segment here.
        val global = nearestOnRoute(loopRoute, 0.00005, -0.00002)
        assertTrue(global.progressM > 400.0)

        val hinted = nearestOnRoute(loopRoute, 0.00005, -0.00002, hintProgressM = 0.0)
        assertTrue(hinted.progressM < 30.0)

        val tracker = RouteTracker(loopRoute)
        tracker.start(0)
        tracker.addLocation(0.00005, -0.00002, 100.0, 0f, 8f, 1_000)
        val snapshot = tracker.snapshot(1_000)
        assertTrue(snapshot.progressM < 30.0)
        assertTrue(snapshot.remainingM > 400.0)
        assertFalse(snapshot.arrived)
    }

    @Test
    fun firstInstructionIsShownAtTheStart() {
        assertEquals(0, route.stepAt(0.0)?.first)
        assertEquals(1, route.stepAt(6.0)?.first)
        assertEquals(1, route.stepAt(50.0)?.first)
    }

    @Test
    fun flatNoisyAltitudeDoesNotInflateAscent() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        var lon = 0.0
        repeat(200) { i ->
            val elevation = if (i % 2 == 0) 100.0 else 102.0
            lon += 2.0 / 111_320.0
            tracker.addLocation(0.0, lon, elevation, 1.0f, 5f, 1_000L + i * 1_000L)
        }
        assertEquals(0.0, tracker.snapshot(200_000).ascentM, 0.001)
    }

    @Test
    fun sustainedClimbCountsAsAscent() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 1f, 5f, 1_000)
        tracker.addLocation(0.0, 0.0005, 106.0, 1f, 5f, 2_000)
        assertEquals(6.0, tracker.snapshot(2_000).ascentM, 0.01)
    }

    @Test
    fun standingAltitudeDriftDoesNotCountAsAscent() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 0f, 5f, 1_000)
        var now = 2_000L
        repeat(10) { i ->
            tracker.addLocation(0.000005, 0.000005, 100.7 + i * 0.7, 0f, 5f, now)
            now += 1_000
        }
        assertEquals(0.0, tracker.snapshot(now).ascentM, 0.001)

        // The first step after a long standstill adopts the drifted altitude
        // as the new baseline instead of booking it as a climb.
        tracker.addLocation(0.0, 0.0005, 107.0, 1f, 5f, now + 30_000)
        val snapshot = tracker.snapshot(now + 30_000)
        assertEquals(0.0, snapshot.ascentM, 0.001)
        assertEquals(55.6, snapshot.distanceM, 2.0)
    }

    @Test
    fun slowWalkingStillAddsDistance() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 1f, 5f, 1_000)
        var now = 2_000L
        repeat(10) { i ->
            tracker.addLocation(0.0, (i + 1) * 1.0 / 111_320.0, 100.0, 1f, 5f, now)
            now += 1_000
        }
        assertEquals(10.0, tracker.snapshot(now).distanceM, 0.2)
    }

    @Test
    fun autoPauseReleasesAfterWalking() {
        val tracker = RouteTracker(route)
        tracker.start(0)
        tracker.addLocation(0.0, 0.0, 100.0, 0f, 5f, 1_000)
        tracker.tick(40_000, autoPause = true)
        assertTrue(tracker.snapshot(40_000).autoPaused)

        var now = 41_000L
        repeat(8) { i ->
            tracker.addLocation(0.0, (i + 1) * 1.4 / 111_320.0, 100.0, 1.4f, 5f, now)
            now += 1_000
        }
        assertFalse(tracker.snapshot(now).autoPaused)
        assertFalse(tracker.snapshot(now).paused)
    }
}
