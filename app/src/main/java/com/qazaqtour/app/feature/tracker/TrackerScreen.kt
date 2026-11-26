package com.qazaqtour.app.feature.tracker

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.CommunityStore
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.TrackMetrics
import com.qazaqtour.app.core.domain.util.TrackMetricsCalculator
import com.qazaqtour.app.core.domain.util.VoiceGuide
import com.qazaqtour.app.core.ui.theme.EcoRed
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class TrackerUiState(
    val isRecording: Boolean = false,
    val isPaused: Boolean = false,
    val elapsedSeconds: Long = 0,
    val metrics: TrackMetrics = TrackMetrics(),
    val accuracyMeters: Float? = null,
    val lastPoint: GeoPoint? = null,
    val ecoReportsCount: Int = 0,
    val saveMessage: String? = null
)

class TrackerViewModel(
    private val trackingRepository: TrackingRepository,
    private val trailRepository: TrailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrackerUiState())
    val uiState: StateFlow<TrackerUiState> = _uiState.asStateFlow()

    private val calculator = TrackMetricsCalculator()
    private var processedPointCount = 0
    private var startedAtMillis: Long = 0

    init {
        viewModelScope.launch {
            trackingRepository.ecoReportsCount.collect { count ->
                _uiState.update { it.copy(ecoReportsCount = count) }
            }
        }

        // Collect real GPS fixes emitted by TrackingForegroundService
        viewModelScope.launch {
            TrackingForegroundService.recordedPoints.collect { points ->
                if (!_uiState.value.isRecording || _uiState.value.isPaused) return@collect
                if (points.size > processedPointCount) {
                    var updatedMetrics = _uiState.value.metrics
                    var latest: GeoPoint? = _uiState.value.lastPoint
                    for (i in processedPointCount until points.size) {
                        latest = points[i]
                        updatedMetrics = calculator.processPoint(latest)
                    }
                    processedPointCount = points.size
                    _uiState.update {
                        it.copy(
                            metrics = updatedMetrics,
                            lastPoint = latest,
                            accuracyMeters = latest?.accuracyMeters
                        )
                    }
                }
            }
        }

        // Elapsed timer loop
        viewModelScope.launch {
            while (true) {
                delay(1000)
                if (_uiState.value.isRecording && !_uiState.value.isPaused) {
                    _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
                }
            }
        }
    }

    fun startTracking(context: Context) {
        startedAtMillis = System.currentTimeMillis()
        calculator.reset()
        processedPointCount = 0
        TrackingForegroundService.clearPoints()

        val intent = Intent(context, TrackingForegroundService::class.java).apply {
            action = TrackingForegroundService.ACTION_START
        }
        ContextCompat.startForegroundService(context, intent)

        _uiState.update {
            it.copy(
                isRecording = true,
                isPaused = false,
                elapsedSeconds = 0,
                metrics = TrackMetrics(),
                saveMessage = null
            )
        }
    }

    fun pauseTracking(context: Context) {
        val nextPaused = !_uiState.value.isPaused
        val intent = Intent(context, TrackingForegroundService::class.java).apply {
            action = if (nextPaused) TrackingForegroundService.ACTION_PAUSE else TrackingForegroundService.ACTION_START
        }
        ContextCompat.startForegroundService(context, intent)
        _uiState.update { it.copy(isPaused = nextPaused) }
    }

    fun stopAndSaveTracking(context: Context, publishToCatalog: Boolean = false) {
        val stopIntent = Intent(context, TrackingForegroundService::class.java).apply {
            action = TrackingForegroundService.ACTION_STOP
        }
        context.startService(stopIntent)

        viewModelScope.launch {
            val points = TrackingForegroundService.recordedPoints.value
            val distKm = _uiState.value.metrics.distanceMeters / 1000.0
            val elevM = _uiState.value.metrics.elevationGainMeters.toInt()
            val title = "Поход ${java.text.SimpleDateFormat("dd.MM HH:mm", Locale.getDefault()).format(startedAtMillis)}"
            trackingRepository.saveRecordedTrack(
                title = title,
                distanceKm = distKm,
                elevationGainMeters = elevM,
                durationSeconds = _uiState.value.elapsedSeconds,
                startedAtMillis = startedAtMillis,
                points = points
            )
            if (publishToCatalog) {
                trailRepository.publishRecordedTrackAsTrail(
                    title = title,
                    region = Region.ALMATY,
                    difficulty = if (distKm > 10.0) Difficulty.HARD else Difficulty.MODERATE,
                    distanceKm = distKm,
                    elevationGainMeters = elevM,
                    durationMinutes = (_uiState.value.elapsedSeconds / 60).toInt(),
                    points = points
                )
            }
            TrackingForegroundService.clearPoints()
            _uiState.update {
                it.copy(
                    isRecording = false,
                    isPaused = false,
                    saveMessage = if (publishToCatalog) "Трек сохранен и опубликован в Каталог!" else "Трек успешно сохранен в профиль!"
                )
            }
        }
    }

    fun reportEcoIncident() {
        val pt = _uiState.value.lastPoint
        if (pt == null) {
            _uiState.update {
                it.copy(saveMessage = "Нет GPS-координат: запустите трекер или дождитесь сигнала спутников")
            }
            return
        }
        viewModelScope.launch {
            trackingRepository.submitEcoReport(
                latitude = pt.latitude,
                longitude = pt.longitude,
                category = "LITTER",
                note = "Эко-сигнал с маршрута"
            )
            CommunityStore.logEcoReport()
            _uiState.update { it.copy(saveMessage = "Эко-сигнал зафиксирован по вашим GPS-координатам!") }
        }
    }
}

@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val voiceGuide = androidx.compose.runtime.remember { VoiceGuide(context) }
    androidx.compose.runtime.DisposableEffect(Unit) {
        onDispose { voiceGuide.shutdown() }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        val fineGranted = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (fineGranted) {
            viewModel.startTracking(context)
        }
    }

    fun startWithPermissionCheck() {
        val hasLocation = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasLocation) {
            voiceGuide.speak("Запись маршрута начата. Удачного похода!")
            viewModel.startTracking(context)
        } else {
            val perms = buildList {
                add(Manifest.permission.ACCESS_FINE_LOCATION)
                add(Manifest.permission.ACCESS_COARSE_LOCATION)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    add(Manifest.permission.POST_NOTIFICATIONS)
                }
            }.toTypedArray()
            permissionLauncher.launch(perms)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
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
            val statusText = when {
                !state.isRecording -> "GPS готов"
                state.accuracyMeters != null -> "GPS: ±${state.accuracyMeters?.toInt()}м"
                else -> "Поиск спутников..."
            }
            Surface(
                color = if (state.isRecording) Color(0xFFE8F5E9) else Color(0xFFEEEEEE),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = statusText,
                    fontSize = 11.sp,
                    color = if (state.isRecording) MountainGreenPrimary else Color.DarkGray,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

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
                val hours = state.elapsedSeconds / 3600
                val minutes = (state.elapsedSeconds % 3600) / 60
                val seconds = state.elapsedSeconds % 60
                val timeFormatted = String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)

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
                            text = String.format(Locale.US, "%.2f", state.metrics.distanceMeters / 1000.0),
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

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = viewModel::reportEcoIncident,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = EcoRed)
            ) {
                Icon(Icons.Default.ReportProblem, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.size(6.dp))
                Text(
                    "Сообщить о мусоре / поломке",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
            }

            if (!state.isRecording) {
                Button(
                    onClick = { startWithPermissionCheck() },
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
                        onClick = { viewModel.pauseTracking(context) },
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
                        onClick = {
                            voiceGuide.speak("Запись маршрута завершена и сохранена.")
                            viewModel.stopAndSaveTracking(context, publishToCatalog = true)
                        },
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
