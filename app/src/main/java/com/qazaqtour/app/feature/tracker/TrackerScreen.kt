package com.qazaqtour.app.feature.tracker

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
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.TrackMetrics
import com.qazaqtour.app.core.domain.util.TrackMetricsCalculator
import com.qazaqtour.app.core.ui.theme.EcoRed
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TrackerUiState(
    val isRecording: Boolean = false,
    val isPaused: Boolean = false,
    val elapsedSeconds: Long = 0,
    val metrics: TrackMetrics = TrackMetrics(),
    val accuracyMeters: Float = 6.5f,
    val ecoReportsCount: Int = 0,
    val saveMessage: String? = null
)

class TrackerViewModel(
    private val trackingRepository: TrackingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrackerUiState())
    val uiState: StateFlow<TrackerUiState> = _uiState.asStateFlow()

    private val calculator = TrackMetricsCalculator()
    private val currentPoints = mutableListOf<GeoPoint>()
    private var startedAtMillis: Long = 0

    init {
        viewModelScope.launch {
            trackingRepository.ecoReportsCount.collect { count ->
                _uiState.update { it.copy(ecoReportsCount = count) }
            }
        }

        // Timer loop
        viewModelScope.launch {
            while (true) {
                delay(1000)
                if (_uiState.value.isRecording && !_uiState.value.isPaused) {
                    _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
                    // Simulate mountain GPS step
                    simulateGpsStep()
                }
            }
        }
    }

    private fun simulateGpsStep() {
        val now = System.currentTimeMillis()
        val lat = 43.1250 + (_uiState.value.elapsedSeconds * 0.00002)
        val lon = 76.9450 + (_uiState.value.elapsedSeconds * 0.000015)
        val alt = 1850.0 + (_uiState.value.elapsedSeconds * 0.25)
        val point = GeoPoint(lat, lon, alt, 8.0f, now)
        currentPoints.add(point)
        val updatedMetrics = calculator.processPoint(point)
        _uiState.update { it.copy(metrics = updatedMetrics) }
    }

    fun startTracking() {
        startedAtMillis = System.currentTimeMillis()
        calculator.reset()
        currentPoints.clear()
        _uiState.update { it.copy(isRecording = true, isPaused = false, elapsedSeconds = 0, saveMessage = null) }
    }

    fun pauseTracking() {
        _uiState.update { it.copy(isPaused = !it.isPaused) }
    }

    fun stopAndSaveTracking() {
        viewModelScope.launch {
            val distKm = _uiState.value.metrics.distanceMeters / 1000.0
            val elevM = _uiState.value.metrics.elevationGainMeters.toInt()
            trackingRepository.saveRecordedTrack(
                title = "Поход в ущелье ${startedAtMillis}",
                distanceKm = distKm,
                elevationGainMeters = elevM,
                durationSeconds = _uiState.value.elapsedSeconds,
                startedAtMillis = startedAtMillis,
                points = currentPoints.toList()
            )
            _uiState.update {
                it.copy(
                    isRecording = false,
                    isPaused = false,
                    saveMessage = "Трек успешно сохранен в профиль!"
                )
            }
        }
    }

    fun reportEcoIncident() {
        viewModelScope.launch {
            trackingRepository.submitEcoReport(
                latitude = 43.1250,
                longitude = 76.9450,
                category = "LITTER",
                note = "Скопление пластикового мусора на стоянке"
            )
            _uiState.update { it.copy(saveMessage = "Эко-сигнал зафиксирован!") }
        }
    }
}

@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top status
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "GPS Трекер 📡",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Surface(
                color = if (state.isRecording) Color(0xFFE8F5E9) else Color(0xFFEEEEEE),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = if (state.isRecording) "GPS: ±${state.accuracyMeters}м (Отлично)" else "GPS готов",
                    fontSize = 11.sp,
                    color = if (state.isRecording) MountainGreenPrimary else Color.DarkGray,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        // Center Big Metrics
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Timer
                val hours = state.elapsedSeconds / 3600
                val minutes = (state.elapsedSeconds % 3600) / 60
                val seconds = state.elapsedSeconds % 60
                val timeFormatted = String.format("%02d:%02d:%02d", hours, minutes, seconds)

                Text(
                    text = timeFormatted,
                    fontSize = 44.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text("ВРЕМЯ В ПУТИ", fontSize = 11.sp, color = TextMuted, letterSpacing = 1.sp)

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = String.format("%.2f", state.metrics.distanceMeters / 1000.0),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = MountainGreenPrimary
                        )
                        Text("КИЛОМЕТРЫ", fontSize = 11.sp, color = TextMuted)
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "+${state.metrics.elevationGainMeters.toInt()}",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = MountainGreenPrimary
                        )
                        Text("НАБОР ВЫСОТЫ (М)", fontSize = 11.sp, color = TextMuted)
                    }
                }
            }
        }

        if (state.saveMessage != null) {
            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = state.saveMessage.orEmpty(),
                    fontSize = 13.sp,
                    color = MountainGreenPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }

        // Action Buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Eco-signal button
            OutlinedButton(
                onClick = viewModel::reportEcoIncident,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = EcoRed)
            ) {
                Icon(Icons.Default.ReportProblem, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.size(8.dp))
                Text("Эко-сигнал: сообщить о мусоре / поломке", fontWeight = FontWeight.SemiBold)
            }

            if (!state.isRecording) {
                Button(
                    onClick = viewModel::startTracking,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("Начать запись похода", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = viewModel::pauseTracking,
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.isPaused) MountainGreenPrimary else Color(0xFFFFB300)
                        )
                    ) {
                        Icon(if (state.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(if (state.isPaused) "Продолжить" else "Пауза")
                    }

                    Button(
                        onClick = viewModel::stopAndSaveTracking,
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EcoRed)
                    ) {
                        Icon(Icons.Default.Stop, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Завершить")
                    }
                }
            }
        }
    }
}
