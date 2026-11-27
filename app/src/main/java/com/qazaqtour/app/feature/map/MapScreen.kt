package com.qazaqtour.app.feature.map

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.MapPoi
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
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

import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R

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

    init {
        loadLivePois(43.1333, 76.9455)
    }

    fun selectTrail(trailId: String) {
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
        viewModelScope.launch {
            val d = 0.08
            val query = "[out:json][timeout:10];(" +
                "node[\"natural\"=\"spring\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                "node[\"tourism\"=\"viewpoint\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                "node[\"amenity\"=\"toilets\"](${lat - d},${lon - d},${lat + d},${lon + d});" +
                ");out body 20;"
            runCatching {
                overpassApi.queryPois(query).elements
            }.onSuccess { elements ->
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
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    remember { MapLibre.getInstance(context) }
    val mapView = remember { MapView(context) }
    var mapLibreMap by remember { mutableStateOf<MapLibreMap?>(null) }

    DisposableEffect(lifecycleOwner, mapView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                Lifecycle.Event.ON_DESTROY -> mapView.onDestroy()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDestroy()
        }
    }

    val styleUrl = if (state.isTopoDetailed) {
        "https://tiles.openfreemap.org/styles/liberty"
    } else {
        "asset://map/demo-style.json"
    }

    val trailGeoJson = buildTrailGeoJson(state.activeTrail, state.centerLat, state.centerLon)
    val poisGeoJson = buildPoisGeoJson(state.pois)

    LaunchedEffect(mapLibreMap, styleUrl, trailGeoJson, state.centerLat, state.centerLon) {
        val map = mapLibreMap ?: return@LaunchedEffect
        map.animateCamera(
            CameraUpdateFactory.newCameraPosition(
                CameraPosition.Builder()
                    .target(LatLng(state.centerLat, state.centerLon))
                    .zoom(12.0)
                    .build()
            )
        )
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
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            factory = {
                mapView.apply {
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
                            text = "${stringResource(R.string.unit_format_distance_km, state.activeTrail?.distanceKm ?: 0.0)} • ${stringResource(R.string.unit_format_elevation_gain_m, state.activeTrail?.elevationGainMeters ?: 0)}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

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
                    mapLibreMap?.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(state.centerLat, state.centerLon),
                            12.5
                        )
                    )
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
    val coords = if (trail != null && trail.routePoints.size >= 2) {
        trail.routePoints.joinToString(",") { "[${it.lon}, ${it.lat}]" }
    } else {
        "[$lon, $lat], [${lon + 0.008}, ${lat + 0.010}], [${lon + 0.022}, ${lat + 0.018}]"
    }
    val name = trail?.name ?: "Trail"
    return """
        {
          "type": "FeatureCollection",
          "features": [
            {
              "type": "Feature",
              "properties": { "name": "$name" },
              "geometry": {
                "type": "LineString",
                "coordinates": [$coords]
              }
            }
          ]
        }
    """.trimIndent()
}

private fun buildPoisGeoJson(pois: List<MapPoi>): String {
    val features = pois.joinToString(",") { poi ->
        """
        {
          "type": "Feature",
          "properties": { "name": "${poi.name}", "category": "${poi.category}" },
          "geometry": { "type": "Point", "coordinates": [${poi.longitude}, ${poi.latitude}] }
        }
        """.trimIndent()
    }
    return """{"type":"FeatureCollection","features":[$features]}"""
}
