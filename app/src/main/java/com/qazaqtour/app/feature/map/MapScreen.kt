package com.qazaqtour.app.feature.map

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
            _uiState.update { it.copy(activeTrail = trail) }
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

    Box(modifier = modifier.fillMaxSize()) {
        // Map viewport simulation / Mapbox Compose container
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE8ECE5)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "🗺️ Mapbox Maps SDK v11",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MountainGreenPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (state.isSatellite) "Режим: Спутниковая карта" else "Режим: Топографическая карта Заилийского Алатау",
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )
                if (state.activeTrail != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Text(
                            text = "Активный маршрут: ${state.activeTrail?.name}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MountainGreenPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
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
                onClick = { /* Recenter map to user location */ },
                containerColor = MountainGreenPrimary,
                contentColor = Color.White,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Default.MyLocation, contentDescription = "Мое местоположение")
            }
        }
    }
}
