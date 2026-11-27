package com.qazaqtour.app.feature.map

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.MapPoi
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.components.formatDistanceKm
import com.qazaqtour.app.core.ui.components.formatElevationGain
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.Property
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource

data class MapUiState(
    val activeTrail: Trail? = null,
    val pois: List<MapPoi> = emptyList(),
    val isTopoDetailed: Boolean = false,
    val centerLat: Double = 43.1333,
    val centerLon: Double = 76.9455
)

class MapViewModel(
    private val trailRepository: TrailRepository,
    private val overpassApi: OverpassApi
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()
    private var loadPoisJob: Job? = null
    private var isTrailSelected = false

    init {
        loadLivePois(43.1333, 76.9455)
    }

    fun selectTrail(trailId: String) {
        isTrailSelected = true
        loadPoisJob?.cancel()
        viewModelScope.launch {
            val trail = trailRepository.getTrailById(trailId)
            if (trail != null) {
                _uiState.update {
                    it.copy(
                        activeTrail = trail,
                        centerLat = trail.startLat,
                        centerLon = trail.startLon
                    )
                }
                loadLivePois(trail.startLat, trail.startLon)
            }
        }
    }

    fun toggleMapStyle() {
        _uiState.update { it.copy(isTopoDetailed = !it.isTopoDetailed) }
    }

    private fun loadLivePois(lat: Double, lon: Double) {
        loadPoisJob?.cancel()
        loadPoisJob = viewModelScope.launch {
            val d = 0.08
            val query = "[out:json][timeout:10];(" +
                "node[\"natural\"=\"spring\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                "node[\"tourism\"=\"viewpoint\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                "node[\"amenity\"=\"toilets\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                ");out body 20;"
            val result = runCatching {
                overpassApi.queryPois(query).elements
            }.recoverCatching {
                overpassApi.queryPoisAtUrl("https://overpass.kumi.systems/api/interpreter", query).elements
            }
            result.onSuccess { elements ->
                val livePois = elements.mapNotNull { el ->
                    val elLat = el.lat ?: return@mapNotNull null
                    val elLon = el.lon ?: return@mapNotNull null
                    val cat = when {
                        el.tags["natural"] == "spring" -> "WATER"
                        el.tags["amenity"] == "toilets" -> "RESTROOM"
                        else -> "VIEWPOINT"
                    }
                    val name = el.tags["name"] ?: cat
                    MapPoi("osm-${el.id}", name, cat, elLat, elLon)
                }
                if (livePois.isNotEmpty()) {
                    _uiState.update { it.copy(pois = livePois) }
                }
            }
        }
    }
}

@Composable
fun MapScreen(
    viewModel: MapViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    remember { MapLibre.getInstance(context) }
    val mapView = remember { MapView(context) }
    var mapLibreMap by remember { mutableStateOf<MapLibreMap?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { loc ->
                    if (loc != null) {
                        mapLibreMap?.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(loc.latitude, loc.longitude),
                                14.0
                            )
                        )
                    } else {
                        coroutineScope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
                    }
                }
            } catch (_: SecurityException) {
                coroutineScope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
            }
        } else {
            coroutineScope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
        }
    }

    var created by remember { mutableStateOf(false) }
    var destroyed by remember { mutableStateOf(false) }
    DisposableEffect(lifecycleOwner, mapView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                Lifecycle.Event.ON_DESTROY -> {
                    if (!destroyed) {
                        mapView.onDestroy()
                        destroyed = true
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            if (!destroyed) {
                mapView.onPause()
                mapView.onStop()
                mapView.onDestroy()
                destroyed = true
            }
        }
    }

    val styleUrl = if (state.isTopoDetailed) {
        "https://tiles.openfreemap.org/styles/liberty"
    } else {
        "asset://map/demo-style.json"
    }

    val trailGeoJson = remember(state.activeTrail, state.centerLat, state.centerLon) {
        buildTrailGeoJson(state.activeTrail, state.centerLat, state.centerLon)
    }
    val poisGeoJson = remember(state.pois) { buildPoisGeoJson(state.pois) }
    var styleReady by remember(styleUrl) { mutableStateOf(false) }

    LaunchedEffect(mapLibreMap, state.centerLat, state.centerLon) {
        val map = mapLibreMap ?: return@LaunchedEffect
        map.animateCamera(
            CameraUpdateFactory.newCameraPosition(
                CameraPosition.Builder()
                    .target(LatLng(state.centerLat, state.centerLon))
                    .zoom(12.0)
                    .build()
            )
        )
    }

    // Load the style once per style URL. Data changes only update the existing sources.
    LaunchedEffect(mapLibreMap, styleUrl) {
        val map = mapLibreMap ?: return@LaunchedEffect
        styleReady = false
        map.setStyle(Style.Builder().fromUri(styleUrl)) { style ->
            style.addSource(GeoJsonSource("trail-source", trailGeoJson))
            style.addLayer(
                LineLayer("trail-layer", "trail-source").withProperties(
                    PropertyFactory.lineColor(AndroidColor.parseColor("#2E7D32")),
                    PropertyFactory.lineWidth(4.5f),
                    PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
                    PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
                )
            )
            style.addSource(GeoJsonSource("pois-source", poisGeoJson))
            style.addLayer(
                CircleLayer("pois-layer", "pois-source").withProperties(
                    PropertyFactory.circleColor(AndroidColor.parseColor("#0288D1")),
                    PropertyFactory.circleRadius(7f),
                    PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
                    PropertyFactory.circleStrokeWidth(2f)
                )
            )
            styleReady = true
        }
    }

    LaunchedEffect(styleReady, trailGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("trail-source")?.setGeoJson(trailGeoJson)
    }

    LaunchedEffect(styleReady, poisGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("pois-source")?.setGeoJson(poisGeoJson)
    }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            factory = {
                mapView.apply {
                    if (!created) {
                        onCreate(null)
                        created = true
                    }
                    getMapAsync { map ->
                        mapLibreMap = map
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        if (state.activeTrail != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = state.activeTrail?.name.orEmpty(),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${formatDistanceKm(state.activeTrail?.distanceKm ?: 0.0)} • ${formatElevationGain(state.activeTrail?.elevationGainMeters ?: 0)}",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        // Map style indicator
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
            shadowElevation = 2.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (state.isTopoDetailed) Color(0xFF2E7D32) else Color(0xFF1565C0))
                )
                Text(
                    text = if (state.isTopoDetailed) stringResource(R.string.map_style_online) else stringResource(R.string.map_style_offline),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 72.dp)
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FloatingActionButton(
                onClick = viewModel::toggleMapStyle,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MountainGreenPrimary,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Default.Layers, contentDescription = stringResource(R.string.map_toggle_offline))
            }

            FloatingActionButton(
                onClick = {
                    val hasFine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                    val hasCoarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                    if (hasFine || hasCoarse) {
                        try {
                            fusedLocationClient.lastLocation.addOnSuccessListener { loc ->
                                if (loc != null) {
                                    mapLibreMap?.animateCamera(
                                        CameraUpdateFactory.newLatLngZoom(
                                            LatLng(loc.latitude, loc.longitude),
                                            14.0
                                        )
                                    )
                                } else {
                                    coroutineScope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
                                }
                            }
                        } catch (_: SecurityException) {
                            coroutineScope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
                        }
                    } else {
                        permissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                },
                containerColor = MountainGreenPrimary,
                contentColor = Color.White,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Default.MyLocation, contentDescription = stringResource(R.string.map_location_permission))
            }
        }
    }
}

private fun buildTrailGeoJson(trail: Trail?, lat: Double, lon: Double): String {
    val features = JSONArray()
    if (trail != null && !trail.id.startsWith("osm-") && trail.routePoints.size >= 2) {
        val coordinates = JSONArray()
        trail.routePoints.forEach { coordinates.put(JSONArray().put(it.lon).put(it.lat)) }
        val feature = JSONObject()
            .put("type", "Feature")
            .put("properties", JSONObject().put("name", trail.name))
            .put("geometry", JSONObject().put("type", "LineString").put("coordinates", coordinates))
        features.put(feature)
    } else if (trail != null) {
        val feature = JSONObject()
            .put("type", "Feature")
            .put("properties", JSONObject().put("name", trail.name))
            .put("geometry", JSONObject().put("type", "Point").put("coordinates", JSONArray().put(lon).put(lat)))
        features.put(feature)
    }
    return JSONObject()
        .put("type", "FeatureCollection")
        .put("features", features)
        .toString()
}

private fun buildPoisGeoJson(pois: List<MapPoi>): String {
    val features = JSONArray()
    pois.forEach { poi ->
        features.put(
            JSONObject()
                .put("type", "Feature")
                .put(
                    "properties",
                    JSONObject().put("name", poi.name).put("category", poi.category)
                )
                .put(
                    "geometry",
                    JSONObject().put("type", "Point")
                        .put("coordinates", JSONArray().put(poi.longitude).put(poi.latitude))
                )
        )
    }
    return JSONObject()
        .put("type", "FeatureCollection")
        .put("features", features)
        .toString()
}
