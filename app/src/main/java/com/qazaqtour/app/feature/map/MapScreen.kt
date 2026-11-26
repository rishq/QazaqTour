package com.qazaqtour.app.feature.map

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mapbox.geojson.Point
import com.mapbox.maps.Style
import com.mapbox.maps.extension.compose.MapEffect
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.style.MapStyle
import com.mapbox.maps.extension.style.layers.addLayer
import com.mapbox.maps.extension.style.layers.generated.lineLayer
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin
import com.mapbox.maps.extension.style.sources.addSource
import com.mapbox.maps.extension.style.sources.generated.geoJsonSource
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.MapPoi
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MapUiState(
    val activeTrail: Trail? = null,
    val pois: List<MapPoi> = emptyList(),
    val isSatellite: Boolean = false,
    val centerLat: Double = 43.1333,
    val centerLon: Double = 76.9455
)

class MapViewModel(
    private val trailRepository: TrailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    init {
        loadDefaultPois()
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
            }
        }
    }

    fun toggleMapStyle() {
        _uiState.update { it.copy(isSatellite = !it.isSatellite) }
    }

    private fun loadDefaultPois() {
        val almatyPois = listOf(
            MapPoi("poi-1", "Родник Ак-Булак", "WATER", 43.1250, 76.9480),
            MapPoi("poi-2", "Зона сотовой связи Kcell/Beeline", "CELL_ZONE", 43.1400, 76.9550),
            MapPoi("poi-3", "Санитарная зона нацпарка", "RESTROOM", 43.1180, 76.9380),
            MapPoi("poi-4", "Смотровая площадка БАО", "VIEWPOINT", 43.0520, 76.9820)
        )
        _uiState.update { it.copy(pois = almatyPois) }
    }
}

@Composable
fun MapScreen(
    viewModel: MapViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    val mapViewportState = rememberMapViewportState {
        setCameraOptions {
            center(Point.fromLngLat(state.centerLon, state.centerLat))
            zoom(11.5)
        }
    }

    val trailGeoJson = buildTrailGeoJson(state.activeTrail, state.centerLat, state.centerLon)

    Box(modifier = modifier.fillMaxSize()) {
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            mapViewportState = mapViewportState,
            style = {
                MapStyle(
                    style = if (state.isSatellite) Style.SATELLITE_STREETS
                    else "asset://styles/qazaqtour_outdoors.json"
                )
            }
        ) {
            MapEffect(state.centerLat, state.centerLon) { mapView ->
                mapViewportState.setCameraOptions {
                    center(Point.fromLngLat(state.centerLon, state.centerLat))
                    zoom(12.0)
                }
                mapView.mapboxMap.getStyle { style ->
                    if (style.styleSourceExists("trail-source")) {
                        style.removeStyleLayer("trail-layer")
                        style.removeStyleSource("trail-source")
                    }
                    style.addSource(geoJsonSource("trail-source") { data(trailGeoJson) })
                    style.addLayer(
                        lineLayer("trail-layer", "trail-source") {
                            lineColor("#2E7D32")
                            lineWidth(4.5)
                            lineCap(LineCap.ROUND)
                            lineJoin(LineJoin.ROUND)
                        }
                    )
                }
            }
        }

        // Top Trail Header if selected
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
                            text = "${state.activeTrail?.distanceKm} км • +${state.activeTrail?.elevationGainMeters} м",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        // Map Control Floating Buttons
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
                Icon(Icons.Default.Layers, contentDescription = "Слои")
            }

            FloatingActionButton(
                onClick = {
                    mapViewportState.setCameraOptions {
                        center(Point.fromLngLat(state.centerLon, state.centerLat))
                        zoom(12.5)
                    }
                },
                containerColor = MountainGreenPrimary,
                contentColor = Color.White,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Default.MyLocation, contentDescription = "Мое местоположение")
            }
        }
    }
}

private fun buildTrailGeoJson(trail: Trail?, lat: Double, lon: Double): String {
    val endLat = lat + 0.018
    val endLon = lon + 0.022
    val midLat = lat + 0.010
    val midLon = lon + 0.008
    val name = trail?.name ?: "Маршрут"
    return """
        {
          "type": "FeatureCollection",
          "features": [
            {
              "type": "Feature",
              "properties": { "name": "$name" },
              "geometry": {
                "type": "LineString",
                "coordinates": [
                  [$lon, $lat],
                  [$midLon, $midLat],
                  [$endLon, $endLat]
                ]
              }
            }
          ]
        }
    """.trimIndent()
}
