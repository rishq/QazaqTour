package com.qazaqtour.app.data

import android.content.Context
import org.json.JSONObject
import java.util.Locale
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.roundToInt

private const val PROGRESS_BACK_M = 40.0
private const val PROGRESS_AHEAD_M = 250.0
private const val MOVE_EPSILON_M = 1.2
private const val AUTO_RESUME_DISTANCE_M = 8.0
private const val ASCENT_NOISE_M = 5.0
private const val STANDING_RESET_MS = 30_000L

data class RoutePoint(
    val latitude: Double,
    val longitude: Double,
    val elevationM: Int,
)

data class RouteStep(
    val atM: Double,
    val instruction: String,
)

data class HikingRoute(
    val id: String,
    val placeId: String,
    val name: String,
    val subtitle: String,
    val description: String,
    val activity: String,
    val difficulty: String,
    val durationMin: Int,
    val ascentM: Int,
    val descentM: Int,
    val points: List<RoutePoint>,
    val steps: List<RouteStep>,
) {
    val cumulativeM: List<Double> = buildList {
        add(0.0)
        for (i in 1 until points.size) {
            add(last() + haversineMeters(points[i - 1], points[i]))
        }
    }
    val totalM: Double get() = cumulativeM.lastOrNull() ?: 0.0
    val distanceM: Double get() = totalM
    val start: RoutePoint get() = points.first()
    val finish: RoutePoint get() = points.last()

    fun elevationAt(progressM: Double): Int {
        val target = progressM.coerceIn(0.0, totalM)
        val index = cumulativeM.indexOfLast { it <= target }.coerceIn(0, points.lastIndex)
        if (index >= points.lastIndex) return points.last().elevationM
        val span = cumulativeM[index + 1] - cumulativeM[index]
        val fraction = if (span <= 0.0) 0.0 else (target - cumulativeM[index]) / span
        return (points[index].elevationM +
            (points[index + 1].elevationM - points[index].elevationM) * fraction).roundToInt()
    }

    fun stepAt(progressM: Double): Pair<Int, RouteStep>? {
        // The first step sits at 0 m and is only "next" until the route starts.
        val index = steps.indexOfFirst {
            it.atM > progressM + 5.0 || (it.atM <= 0.0 && progressM < 5.0)
        }
        if (index < 0) return null
        return index to steps[index]
    }

    fun durationFor(activity: String): Int = when (activity) {
        "Велосипед" -> (durationMin * 0.45).roundToInt().coerceAtLeast(1)
        "Прогулка" -> (durationMin * 1.12).roundToInt()
        else -> durationMin
    }
}

data class RouteHit(
    val progressM: Double,
    val offRouteM: Double,
)

fun haversineMeters(a: RoutePoint, b: RoutePoint): Double =
    haversineMeters(a.latitude, a.longitude, b.latitude, b.longitude)

fun haversineMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val radius = 6_371_000.0
    val p1 = Math.toRadians(lat1)
    val p2 = Math.toRadians(lat2)
    val dp = p2 - p1
    val dl = Math.toRadians(lon2 - lon1)
    val h = Math.sin(dp / 2) * Math.sin(dp / 2) +
        Math.cos(p1) * Math.cos(p2) * Math.sin(dl / 2) * Math.sin(dl / 2)
    return 2 * radius * Math.asin(Math.sqrt(h))
}

/**
 * Projects a GPS point onto the route. Works in a local metre plane around the
 * point, which is accurate enough for distances of a few kilometres.
 *
 * [hintProgressM] limits the search to the stretch around the last known
 * progress: on a loop the finish line lies next to the start, and a global
 * search would snap the first fix to the end of the route.
 */
fun nearestOnRoute(
    route: HikingRoute,
    latitude: Double,
    longitude: Double,
    hintProgressM: Double? = null,
): RouteHit {
    val metresPerLon = 111_320.0 * cos(Math.toRadians(latitude))
    fun x(p: RoutePoint) = (p.longitude - longitude) * metresPerLon
    fun y(p: RoutePoint) = (p.latitude - latitude) * 110_540.0

    var bestOff = Double.MAX_VALUE
    var bestProgress = 0.0
    for (i in 0 until route.points.lastIndex) {
        if (hintProgressM != null) {
            val segmentStart = route.cumulativeM[i]
            val segmentEnd = route.cumulativeM[i + 1]
            if (segmentEnd < hintProgressM - PROGRESS_BACK_M ||
                segmentStart > hintProgressM + PROGRESS_AHEAD_M
            ) continue
        }
        val a = route.points[i]
        val b = route.points[i + 1]
        val ax = x(a)
        val ay = y(a)
        val bx = x(b)
        val by = y(b)
        val dx = bx - ax
        val dy = by - ay
        val lengthSq = dx * dx + dy * dy
        val t = if (lengthSq <= 0.0) 0.0 else
            (-(ax * dx + ay * dy) / lengthSq).coerceIn(0.0, 1.0)
        val off = hypot(ax + t * dx, ay + t * dy)
        if (off < bestOff) {
            bestOff = off
            bestProgress = route.cumulativeM[i] +
                t * (route.cumulativeM[i + 1] - route.cumulativeM[i])
        }
    }
    if (bestOff == Double.MAX_VALUE && hintProgressM != null) {
        return nearestOnRoute(route, latitude, longitude)
    }
    return RouteHit(bestProgress, bestOff)
}

data class TrackerSnapshot(
    val elapsedMs: Long,
    val distanceM: Double,
    val ascentM: Double,
    val progressM: Double,
    val remainingM: Double,
    val paceMinPerKm: Double?,
    val speedKmh: Double,
    val offRouteM: Double,
    val offRoute: Boolean,
    val nextStepIndex: Int,
    val nextStep: RouteStep?,
    val distanceToStepM: Double,
    val arrived: Boolean,
    val paused: Boolean,
    val autoPaused: Boolean,
)

/**
 * Session-only GPS tracker. All movement comes from location updates; nothing
 * is simulated, so the panel shows zeros until the first fix arrives.
 */
class RouteTracker(private val route: HikingRoute) {
    private var startedAtMs = 0L
    private var pausedTotalMs = 0L
    private var pauseStartedAtMs: Long? = null
    private var lastPoint: RoutePoint? = null
    private var lastElevationM: Double? = null
    private var offRouteSinceMs: Long? = null
    private var lastMovementAtMs = 0L
    private var pauseAnchor: RoutePoint? = null

    var elapsedMs = 0L
        private set
    var distanceM = 0.0
        private set
    var ascentM = 0.0
        private set
    var progressM = 0.0
        private set
    var offRouteM = 0.0
        private set
    var speedMps = 0.0
        private set
    var paused = false
        private set
    var autoPaused = false
        private set

    fun start(nowMs: Long) {
        startedAtMs = nowMs
        lastMovementAtMs = nowMs
        paused = false
        autoPaused = false
    }

    fun tick(nowMs: Long, autoPause: Boolean) {
        if (!paused) {
            elapsedMs = (nowMs - startedAtMs - pausedTotalMs).coerceAtLeast(0)
            if (autoPause && lastPoint != null && elapsedMs > 30_000 &&
                nowMs - lastMovementAtMs > 20_000
            ) {
                pause(nowMs, automatic = true)
            }
        }
    }

    fun pause(nowMs: Long, automatic: Boolean = false) {
        if (paused) return
        paused = true
        autoPaused = automatic
        pauseStartedAtMs = nowMs
        pauseAnchor = lastPoint
    }

    fun resume(nowMs: Long) {
        if (!paused) return
        pausedTotalMs += nowMs - (pauseStartedAtMs ?: nowMs)
        paused = false
        autoPaused = false
        pauseStartedAtMs = null
        pauseAnchor = null
        lastMovementAtMs = nowMs
    }

    /**
     * Counts only sustained climbs: GPS altitude wobbles by a few metres, so a
     * gain is committed once it leaves that noise band, and descents move the
     * baseline down so the next climb is measured from the valley.
     */
    private fun updateAscent(elevationM: Double, allowGain: Boolean = true) {
        val baseline = lastElevationM
        if (baseline == null) {
            lastElevationM = elevationM
            return
        }
        val delta = elevationM - baseline
        if (delta >= ASCENT_NOISE_M && allowGain) {
            ascentM += delta
            lastElevationM = elevationM
        } else if (delta < 0.0) {
            lastElevationM = elevationM
        }
    }

    fun addLocation(
        latitude: Double,
        longitude: Double,
        elevationM: Double?,
        reportedSpeedMps: Float?,
        accuracyM: Float,
        nowMs: Long,
    ) {
        if (accuracyM > 80f) return
        val point = RoutePoint(latitude, longitude, elevationM?.roundToInt() ?: 0)
        val previous = lastPoint
        val hit = nearestOnRoute(route, latitude, longitude, progressM)
        offRouteM = hit.offRouteM
        if (hit.offRouteM > 60.0) {
            if (offRouteSinceMs == null) offRouteSinceMs = nowMs
        } else {
            offRouteSinceMs = null
        }

        if (previous != null) {
            val moved = haversineMeters(previous, point)
            if (moved < MOVE_EPSILON_M) {
                // Keep lastPoint, so a slow walk still accumulates into distance.
                // A micro-fix never adds ascent: standing GPS drift must not count.
                val elevation = elevationM ?: route.elevationAt(hit.progressM).toDouble()
                if (paused) lastElevationM = elevation else updateAscent(elevation, allowGain = false)
                return
            }
            if (moved > 250.0) {
                // A single wild jump is usually a bad fix, not a sprint.
                lastPoint = point
                return
            }
            if (autoPaused) {
                val anchor = pauseAnchor
                if (anchor != null && haversineMeters(anchor, point) > AUTO_RESUME_DISTANCE_M) {
                    resume(nowMs)
                }
            }
            if (!paused) {
                distanceM += moved
                progressM = max(progressM, hit.progressM.coerceAtMost(route.totalM))
                val elevation = elevationM ?: route.elevationAt(progressM).toDouble()
                if (nowMs - lastMovementAtMs > STANDING_RESET_MS) {
                    // First step after a long standstill: the altitude reached by
                    // standing drift becomes the baseline instead of ascent.
                    lastElevationM = elevation
                } else {
                    updateAscent(elevation)
                }
                lastMovementAtMs = nowMs
            } else {
                // Rebase altitude during the pause so its gain is not counted on resume.
                lastElevationM = elevationM ?: route.elevationAt(hit.progressM).toDouble()
            }
        } else {
            lastElevationM = elevationM
            progressM = hit.progressM.coerceAtMost(route.totalM)
        }
        lastPoint = point
        speedMps = when {
            reportedSpeedMps != null && reportedSpeedMps >= 0f -> reportedSpeedMps.toDouble()
            else -> speedMps
        }
    }

    fun snapshot(nowMs: Long): TrackerSnapshot {
        val remaining = (route.totalM - progressM).coerceAtLeast(0.0)
        val pace = if (distanceM > 30.0) {
            elapsedMs / 60_000.0 / (distanceM / 1000.0)
        } else {
            null
        }
        val step = route.stepAt(progressM)
        return TrackerSnapshot(
            elapsedMs = elapsedMs,
            distanceM = distanceM,
            ascentM = ascentM,
            progressM = progressM,
            remainingM = remaining,
            paceMinPerKm = pace,
            speedKmh = speedMps * 3.6,
            offRouteM = offRouteM,
            offRoute = offRouteSinceMs?.let { nowMs - it > 8_000 } == true,
            nextStepIndex = step?.first ?: -1,
            nextStep = step?.second,
            distanceToStepM = step?.second?.let { (it.atM - progressM).coerceAtLeast(0.0) } ?: 0.0,
            arrived = remaining < 25.0,
            paused = paused,
            autoPaused = autoPaused,
        )
    }

}

class RouteRepository private constructor(context: Context) {
    private val assets = context.applicationContext.assets

    companion object {
        @Volatile
        private var instance: RouteRepository? = null

        fun get(context: Context): RouteRepository =
            instance ?: synchronized(this) {
                instance ?: RouteRepository(context.applicationContext).also { instance = it }
            }
    }

    val routes: List<HikingRoute> by lazy { load() }

    fun byId(id: String): HikingRoute? = routes.firstOrNull { it.id == id }

    fun forPlace(placeId: String): List<HikingRoute> = routes.filter { it.placeId == placeId }

    private fun load(): List<HikingRoute> {
        val text = assets.open("routes.json").bufferedReader().use { it.readText() }
        val array = JSONObject(text).getJSONArray("routes")
        return (0 until array.length()).map { index ->
            val item = array.getJSONObject(index)
            val pointsArray = item.getJSONArray("points")
            val points = (0 until pointsArray.length()).map { pointIndex ->
                val point = pointsArray.getJSONArray(pointIndex)
                RoutePoint(
                    latitude = point.getDouble(0),
                    longitude = point.getDouble(1),
                    elevationM = point.getInt(2),
                )
            }
            val stepsArray = item.getJSONArray("steps")
            val steps = (0 until stepsArray.length()).map { stepIndex ->
                val step = stepsArray.getJSONObject(stepIndex)
                RouteStep(
                    atM = step.getDouble("atM"),
                    instruction = step.getString("instruction"),
                )
            }
            HikingRoute(
                id = item.getString("id"),
                placeId = item.getString("placeId"),
                name = item.getString("name"),
                subtitle = item.getString("subtitle"),
                description = item.getString("description"),
                activity = item.getString("activity"),
                difficulty = item.getString("difficulty"),
                durationMin = item.getInt("durationMin"),
                ascentM = item.getInt("ascentM"),
                descentM = item.getInt("descentM"),
                points = points,
                steps = steps,
            )
        }
    }
}

fun formatDistance(metres: Double): String = if (metres < 1000) {
    "${metres.roundToInt()} м"
} else {
    String.format(Locale("ru", "RU"), "%.1f км", metres / 1000.0)
}

fun formatDuration(minutes: Int): String = if (minutes < 60) {
    "$minutes мин"
} else {
    "${minutes / 60} ч ${(minutes % 60).toString().padStart(2, '0')} мин"
}

fun formatClock(milliseconds: Long): String {
    val totalSeconds = (milliseconds / 1000).coerceAtLeast(0)
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) {
        String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

fun formatPace(minutesPerKm: Double?): String = if (minutesPerKm == null || !minutesPerKm.isFinite()) {
    "—"
} else {
    val whole = minutesPerKm.toInt()
    val seconds = ((minutesPerKm - whole) * 60).roundToInt().coerceIn(0, 59)
    String.format(Locale.US, "%d:%02d /км", whole, seconds)
}

fun formatSpeed(kmh: Double): String = String.format(Locale("ru", "RU"), "%.1f км/ч", kmh)

fun formatElevation(metres: Int): String = "$metres м"

fun elevationSummary(route: HikingRoute): String = "+${route.ascentM} м · −${route.descentM} м"

fun activityLabel(value: String): String = when (value) {
    "Walking" -> "Прогулка"
    "Cycling" -> "Велосипед"
    else -> "Хайкинг"
}

fun activityFromLabel(label: String): String = when (label) {
    "Прогулка" -> "Walking"
    "Велосипед" -> "Cycling"
    else -> "Hiking"
}
