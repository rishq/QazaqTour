package com.qazaqtour.app.feature.map

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.data.remote.OverpassElement
import com.qazaqtour.app.core.data.repository.RoutingRepository
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.domain.util.AppLanguage
import com.qazaqtour.app.core.ui.model.TrailPresentation
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

enum class RouteError {
    NO_LOCATION,
    FAILED
}

data class MapUiState(
    val places: List<MapPlace> = emptyList(),
    val selectedPlace: MapPlace? = null,
    val category: PlaceCategory? = null,
    val userLat: Double? = null,
    val userLon: Double? = null,
    val isOnlineStyle: Boolean = false,
    val isTerrainEnabled: Boolean = true,
    val cameraTarget: CameraTarget? = null,
    val searchQuery: String = "",
    val searchResults: List<PlaceSearchResult> = emptyList(),
    val isSearching: Boolean = false,
    val isLoadingPois: Boolean = false,
    val route: RoutePlan? = null,
    val routeDestination: MapPlace? = null,
    val routeMode: TravelMode = TravelMode.CAR,
    val isRouteLoading: Boolean = false,
    val routeError: RouteError? = null,
    val zoom: Double = 12.0
)

class MapViewModel(
    private val trailRepository: TrailRepository,
    private val overpassApi: OverpassApi,
    private val routingRepository: RoutingRepository,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState(category = saved["category"]))
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    private var localPlaces: List<MapPlace> = emptyList()
    private var osmPlaces: List<MapPlace> = emptyList()
    private val poiCache = object : LinkedHashMap<String, List<MapPlace>>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, List<MapPlace>>?): Boolean =
            size > 24
    }

    private var viewportJob: Job? = null
    private var activeViewportKey: String? = null
    private var searchJob: Job? = null
    private var routeJob: Job? = null
    private var pendingTrailId: String? = null

    init {
        viewModelScope.launch {
            combine(
                trailRepository.allTrails,
                trailRepository.allTrailRatingStats
            ) { trails, stats ->
                trails.map { trail ->
                    val rating = stats[trail.id]
                    trail.toMapPlace(
                        TrailPresentation.formatRating(
                            rating?.avgRating ?: 0.0,
                            rating?.reviewCount ?: 0
                        )
                    )
                }
            }.collect { places ->
                localPlaces = places
                refreshPlaces()
            }
        }
    }

    fun onViewportChanged(viewport: Viewport) {
        // A stale in-flight query must never publish POIs for a viewport the
        // camera has already left, including when the new viewport is cached.
        viewportJob?.cancel()
        activeViewportKey = null
        _uiState.update { it.copy(zoom = viewport.zoom) }
        if (viewport.zoom < 7.0) return
        if (viewport.north - viewport.south > 6.0 || viewport.east - viewport.west > 8.0) return

        val key = String.format(
            Locale.US,
            "%.2f,%.2f,%.2f,%.2f",
            viewport.south,
            viewport.west,
            viewport.north,
            viewport.east
        )
        activeViewportKey = key
        poiCache[key]?.let { cached ->
            osmPlaces = cached
            refreshPlaces()
            return
        }

        viewportJob = viewModelScope.launch {
            delay(650)
            _uiState.update { it.copy(isLoadingPois = true) }
            val query = buildOverpassQuery(viewport)
            val result = try {
                Result.success(overpassApi.queryPois(query).elements)
            } catch (exception: CancellationException) {
                throw exception
            } catch (_: Throwable) {
                try {
                    Result.success(overpassApi.queryPoisAtUrl(KUMI_OVERPASS, query).elements)
                } catch (exception: CancellationException) {
                    throw exception
                } catch (fallback: Throwable) {
                    Result.failure(fallback)
                }
            }
            result.onSuccess { elements ->
                if (activeViewportKey != key) return@onSuccess
                val places = elements.mapNotNull { it.toMapPlace() }
                    .filter { place ->
                        localPlaces.none { it.name.equals(place.name, ignoreCase = true) }
                    }
                    .distinctBy { "${it.id}-${it.name}" }
                osmPlaces = places
                poiCache[key] = places
                refreshPlaces()
            }
            _uiState.update { it.copy(isLoadingPois = false) }
        }
    }

    fun setCategory(category: PlaceCategory?) {
        saved["category"] = category
        _uiState.update { it.copy(category = category) }
        refreshPlaces()
    }

    fun selectPlace(id: String) {
        val place = _uiState.value.places.firstOrNull { it.id == id } ?: return
        _uiState.update { it.copy(selectedPlace = place) }
    }

    fun focusTrail(trailId: String) {
        val place = localPlaces.firstOrNull { it.trailId == trailId }
        if (place == null) {
            pendingTrailId = trailId
            return
        }
        _uiState.update {
            it.copy(selectedPlace = place)
        }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedPlace = null) }
    }

    fun setUserLocation(lat: Double, lon: Double) {
        _uiState.update { it.copy(userLat = lat, userLon = lon) }
        // A route asked for before the first fix starts as soon as one arrives.
        if (_uiState.value.routeDestination != null && _uiState.value.routeError == RouteError.NO_LOCATION) {
            requestRoute()
        }
    }

    fun toggleMapStyle() {
        _uiState.update { it.copy(isOnlineStyle = !it.isOnlineStyle) }
    }

    fun toggleTerrain() {
        _uiState.update { it.copy(isTerrainEnabled = !it.isTerrainEnabled) }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()
        if (query.trim().length < 2) {
            _uiState.update { it.copy(searchResults = emptyList(), isSearching = false) }
            return
        }
        searchJob = viewModelScope.launch {
            delay(450)
            _uiState.update { it.copy(isSearching = true) }
            val results = try {
                overpassApi.searchPlaces(query = query.trim(), limit = 6)
            } catch (exception: CancellationException) {
                throw exception
            } catch (_: Throwable) {
                emptyList()
            }.mapNotNull { item ->
                val lat = item.lat.toDoubleOrNull() ?: return@mapNotNull null
                val lon = item.lon.toDoubleOrNull() ?: return@mapNotNull null
                PlaceSearchResult(
                    name = item.name.ifBlank { item.displayName.substringBefore(",") },
                    subtitle = item.displayName,
                    latitude = lat,
                    longitude = lon
                )
            }
            _uiState.update { it.copy(searchResults = results, isSearching = false) }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        _uiState.update { it.copy(searchQuery = "", searchResults = emptyList(), isSearching = false) }
    }

    fun selectSearchResult(result: PlaceSearchResult) {
        _uiState.update {
            it.copy(
                cameraTarget = CameraTarget(result.latitude, result.longitude, 14.0),
                searchQuery = result.name,
                searchResults = emptyList()
            )
        }
    }

    fun startRoutePreview(place: MapPlace) {
        routeJob?.cancel()
        _uiState.update {
            it.copy(
                selectedPlace = null,
                routeDestination = place,
                route = null,
                routeError = null
            )
        }
        requestRoute()
    }

    fun setRouteMode(mode: TravelMode) {
        if (_uiState.value.routeMode == mode) return
        _uiState.update { it.copy(routeMode = mode) }
        requestRoute()
    }

    fun retryRoute() {
        requestRoute()
    }

    fun cancelRoute() {
        routeJob?.cancel()
        _uiState.update {
            it.copy(
                route = null,
                routeDestination = null,
                isRouteLoading = false,
                routeError = null
            )
        }
    }

    fun clearRouteError() {
        _uiState.update { it.copy(routeError = null) }
    }

    private fun requestRoute() {
        val state = _uiState.value
        val destination = state.routeDestination ?: return
        val fromLat = state.userLat
        val fromLon = state.userLon
        if (fromLat == null || fromLon == null) {
            _uiState.update { it.copy(routeError = RouteError.NO_LOCATION, route = null) }
            return
        }
        routeJob?.cancel()
        routeJob = viewModelScope.launch {
            _uiState.update { it.copy(isRouteLoading = true, routeError = null) }
            val result = routingRepository.route(
                fromLat = fromLat,
                fromLon = fromLon,
                toLat = destination.latitude,
                toLon = destination.longitude,
                mode = state.routeMode
            )
            result.onSuccess { plan ->
                _uiState.update {
                    it.copy(
                        route = plan,
                        isRouteLoading = false
                    )
                }
                val elevations = routingRepository.elevationProfile(plan.points)
                if (elevations.isNotEmpty()) {
                    _uiState.update {
                        it.copy(route = it.route?.copy(elevations = elevations))
                    }
                }
            }.onFailure {
                _uiState.update {
                    it.copy(route = null, isRouteLoading = false, routeError = RouteError.FAILED)
                }
            }
        }
    }

    private fun refreshPlaces() {
        val category = _uiState.value.category
        val all = localPlaces + osmPlaces
        val filtered = if (category == null) all else all.filter { it.category == category }
        _uiState.update { it.copy(places = filtered) }
        pendingTrailId?.let { trailId ->
            pendingTrailId = null
            focusTrail(trailId)
        }
    }

    private fun buildOverpassQuery(viewport: Viewport): String {
        val bbox = String.format(
            Locale.US,
            "%.4f,%.4f,%.4f,%.4f",
            viewport.south,
            viewport.west,
            viewport.north,
            viewport.east
        )
        return "[out:json][timeout:15];(" +
            "nwr[\"tourism\"~\"attraction|museum|viewpoint|zoo|theme_park\"][\"name\"]($bbox);" +
            "nwr[\"natural\"~\"peak|volcano|canyon|gorge|valley\"][\"name\"]($bbox);" +
            "nwr[\"natural\"=\"water\"][\"name\"]($bbox);" +
            "nwr[\"leisure\"~\"nature_reserve|park\"][\"name\"]($bbox);" +
            "nwr[\"boundary\"=\"national_park\"][\"name\"]($bbox);" +
            "nwr[\"historic\"][\"name\"]($bbox);" +
            ");out center 150;"
    }

    private fun OverpassElement.toMapPlace(): MapPlace? {
        val placeLat = lat ?: center?.lat ?: return null
        val placeLon = lon ?: center?.lon ?: return null
        val langCode = AppLanguage.current().code
        val name = tags["name:$langCode"]
            ?: tags["name:en"]
            ?: tags["name:ru"]
            ?: tags["name"]
            ?: return null
        val category = when {
            tags["historic"] != null -> PlaceCategory.HISTORY
            tags["boundary"] == "national_park" ||
                tags["leisure"] == "nature_reserve" ||
                tags["leisure"] == "park" -> PlaceCategory.PARK
            tags["natural"] == "peak" || tags["natural"] == "volcano" -> PlaceCategory.MOUNTAIN
            tags["natural"] == "water" -> PlaceCategory.LAKE
            else -> PlaceCategory.ATTRACTION
        }
        val description = tags["description:$langCode"]
            ?: tags["description:en"]
            ?: tags["description:ru"]
            ?: tags["description"]
            ?: ""
        return MapPlace(
            id = "osm-$id",
            name = name,
            category = category,
            latitude = placeLat,
            longitude = placeLon,
            description = description,
            imageUrl = tags["image"]?.takeIf { it.startsWith("http") }
        )
    }

    private companion object {
        const val KUMI_OVERPASS = "https://overpass.kumi.systems/api/interpreter"
    }
}
