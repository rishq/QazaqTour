package com.qazaqtour.app.feature.tracker

import android.location.Location
import android.os.SystemClock
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.data.repository.RoutingRepository
import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.domain.util.AppLanguage
import com.qazaqtour.app.core.domain.util.NavProgress
import com.qazaqtour.app.core.domain.util.NavigationEngine
import com.qazaqtour.app.core.domain.util.RouteGeometry
import com.qazaqtour.app.core.domain.util.SpeedLimitWay
import com.qazaqtour.app.core.domain.util.SpeedLimits
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class Destination(val latitude: Double, val longitude: Double, val name: String)

data class LiveNavState(
    val location: Location? = null,
    val gpsLost: Boolean = false,
    val destination: Destination? = null,
    val travelMode: TravelMode = TravelMode.WALK,
    val route: RoutePlan? = null,
    val progress: NavProgress? = null,
    val isRouting: Boolean = false,
    val routeError: Boolean = false,
    val speedLimitKmh: Int? = null,
    val searchResults: List<Destination> = emptyList(),
    val isSearching: Boolean = false,
    val searchFailed: Boolean = false,
    val buildings3d: Boolean = true,
    val terrain: Boolean = true,
    val tilted: Boolean = true,
    val northUp: Boolean = false,
    val voice: Boolean = true
)

/** Destination, route guidance and map preferences for the Tracker map. Recording stays in [TrackerViewModel]. */
class LiveNavViewModel(
    private val routingRepository: RoutingRepository,
    private val overpassApi: OverpassApi,
    private val saved: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(
        LiveNavState(
            // The destination survives process death; the route is rebuilt from the next fix.
            destination = saved.get<String>(KEY_NAME)?.let {
                Destination(saved[KEY_LAT] ?: 0.0, saved[KEY_LON] ?: 0.0, it)
            },
            travelMode = TravelMode.valueOf(saved[KEY_MODE] ?: TravelMode.WALK.name),
            buildings3d = saved["buildings"] ?: true,
            terrain = saved["terrain"] ?: true,
            tilted = saved["tilted"] ?: true,
            northUp = saved["northUp"] ?: false,
            voice = saved["voice"] ?: true
        )
    )
    val state: StateFlow<LiveNavState> = _state.asStateFlow()

    private var engine: NavigationEngine? = null
    private var routeJob: Job? = null
    private var lastRouteRequestAt = 0L
    private var lastFixAt = 0L
    private var searchJob: Job? = null
    private var limitJob: Job? = null
    private var limitWays: List<SpeedLimitWay> = emptyList()
    private var limitCenter: Location? = null
    private var limitQueriedAt = 0L

    init {
        viewModelScope.launch {
            while (true) {
                delay(2_000)
                val lost = lastFixAt > 0 && SystemClock.elapsedRealtime() - lastFixAt > GPS_LOST_AFTER_MS
                if (lost != _state.value.gpsLost) _state.update { it.copy(gpsLost = lost) }
            }
        }
    }

    fun onLocation(location: Location) {
        lastFixAt = SystemClock.elapsedRealtime()
        _state.update { it.copy(location = location, gpsLost = false) }
        val state = _state.value
        if (state.destination == null) return

        val progress = engine?.takeIf { location.accuracy <= MAX_GUIDANCE_ACCURACY }
            ?.update(location.latitude, location.longitude, location.accuracy)
        if (progress != null) _state.update { it.copy(progress = progress) }

        // First route, retry after a failure, or reroute after leaving the line.
        val needsRoute = state.route == null || progress?.offRoute == true
        if (needsRoute && routeJob?.isActive != true && lastFixAt - lastRouteRequestAt > REROUTE_INTERVAL_MS) {
            requestRoute()
        }
        updateSpeedLimit(location)
    }

    fun navigateTo(destination: Destination, mode: TravelMode = _state.value.travelMode) {
        saved[KEY_NAME] = destination.name
        saved[KEY_LAT] = destination.latitude
        saved[KEY_LON] = destination.longitude
        saved[KEY_MODE] = mode.name
        engine = null
        routeJob?.cancel()
        _state.update {
            it.copy(
                destination = destination, travelMode = mode, route = null, progress = null,
                routeError = false, isRouting = false, speedLimitKmh = null, searchResults = emptyList()
            )
        }
        requestRoute()
    }

    fun stopNavigation() {
        saved.remove<String>(KEY_NAME)
        engine = null
        routeJob?.cancel()
        limitJob?.cancel()
        limitWays = emptyList()
        limitCenter = null
        _state.update {
            it.copy(destination = null, route = null, progress = null, isRouting = false, routeError = false, speedLimitKmh = null)
        }
    }

    fun setTravelMode(mode: TravelMode) {
        saved[KEY_MODE] = mode.name
        val destination = _state.value.destination
        if (destination != null) navigateTo(destination, mode) else _state.update { it.copy(travelMode = mode) }
    }

    /** Nominatim forbids autocomplete, so this runs only on explicit submit. */
    fun search(query: String) {
        if (query.isBlank()) return
        searchJob?.cancel()
        _state.update { it.copy(isSearching = true, searchFailed = false, searchResults = emptyList()) }
        searchJob = viewModelScope.launch {
            try {
                val places = overpassApi.searchPlaces(query.trim(), lang = AppLanguage.current().name.lowercase(Locale.US))
                val results = places.mapNotNull {
                    val lat = it.lat.toDoubleOrNull() ?: return@mapNotNull null
                    val lon = it.lon.toDoubleOrNull() ?: return@mapNotNull null
                    Destination(lat, lon, it.displayName.ifBlank { it.name })
                }
                _state.update { it.copy(isSearching = false, searchResults = results, searchFailed = results.isEmpty()) }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _state.update { it.copy(isSearching = false, searchFailed = true) }
            }
        }
    }

    fun toggleBuildings() = toggle("buildings", { it.buildings3d }) { s, v -> s.copy(buildings3d = v) }
    fun toggleTerrain() = toggle("terrain", { it.terrain }) { s, v -> s.copy(terrain = v) }
    fun toggleTilt() = toggle("tilted", { it.tilted }) { s, v -> s.copy(tilted = v) }
    fun toggleNorthUp() = toggle("northUp", { it.northUp }) { s, v -> s.copy(northUp = v) }
    fun toggleVoice() = toggle("voice", { it.voice }) { s, v -> s.copy(voice = v) }

    private fun toggle(key: String, read: (LiveNavState) -> Boolean, write: (LiveNavState, Boolean) -> LiveNavState) {
        val next = !read(_state.value)
        saved[key] = next
        _state.update { write(it, next) }
    }

    private fun requestRoute() {
        val destination = _state.value.destination ?: return
        val from = _state.value.location ?: return
        val mode = _state.value.travelMode
        lastRouteRequestAt = SystemClock.elapsedRealtime()
        _state.update { it.copy(isRouting = true, routeError = false) }
        routeJob = viewModelScope.launch {
            routingRepository.route(from.latitude, from.longitude, destination.latitude, destination.longitude, mode)
                .onSuccess { plan ->
                    val next = NavigationEngine(plan)
                    engine = next
                    val now = _state.value.location ?: from
                    _state.update {
                        it.copy(route = plan, isRouting = false, progress = next.update(now.latitude, now.longitude, now.accuracy))
                    }
                }
                // A failed reroute keeps the old route on screen; onLocation retries.
                .onFailure { _state.update { it.copy(isRouting = false, routeError = true) } }
        }
    }

    private fun updateSpeedLimit(location: Location) {
        if (_state.value.travelMode == TravelMode.WALK) return
        val center = limitCenter
        val now = SystemClock.elapsedRealtime()
        val stale = center == null || center.distanceTo(location) > 150f
        if (stale && limitJob?.isActive != true && now - limitQueriedAt > 20_000) {
            limitQueriedAt = now
            limitJob = viewModelScope.launch {
                try {
                    val query = String.format(
                        Locale.US,
                        "[out:json][timeout:10];way(around:300,%.5f,%.5f)[highway][maxspeed];out tags geom;",
                        location.latitude, location.longitude
                    )
                    limitWays = overpassApi.queryPois(query).elements.mapNotNull { way ->
                        SpeedLimits.parseKmh(way.tags["maxspeed"])?.let { limit ->
                            SpeedLimitWay(limit, way.geometry.map { it.lat to it.lon })
                        }
                    }
                    limitCenter = location
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    // Unknown stays unknown; the sign shows a dash.
                }
            }
        }
        // Heading is meaningless when standing still, so keep the last matched value.
        if (!location.hasBearing() || location.speed < 1.5f) return
        val inRange = limitCenter?.let { it.distanceTo(location) < 300f } == true
        val limit = if (inRange) SpeedLimits.match(limitWays, location.latitude, location.longitude, location.bearing) else null
        if (limit != _state.value.speedLimitKmh) _state.update { it.copy(speedLimitKmh = limit) }
    }

    private companion object {
        const val KEY_NAME = "destName"
        const val KEY_LAT = "destLat"
        const val KEY_LON = "destLon"
        const val KEY_MODE = "mode"
        const val GPS_LOST_AFTER_MS = 8_000L
        const val REROUTE_INTERVAL_MS = 15_000L
        const val MAX_GUIDANCE_ACCURACY = 50f
    }
}
