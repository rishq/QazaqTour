package com.qazaqtour.app.feature.tracker

import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.lifecycle.SavedStateHandle
import androidx.compose.foundation.layout.heightIn
import android.widget.Toast
import kotlinx.coroutines.CancellationException
import com.qazaqtour.app.core.ui.components.formatDistanceKm
import com.qazaqtour.app.core.ui.components.formatElevationGain
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.qazaqtour.app.core.ui.components.PermissionPermanentlyDeniedDialog
import com.qazaqtour.app.core.ui.components.PermissionRationaleDialog
import com.qazaqtour.app.core.ui.components.openAppSettings
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.TrackMetrics
import com.qazaqtour.app.core.domain.repository.ActivityRepository
import com.qazaqtour.app.core.domain.util.GeoMath
import com.qazaqtour.app.core.domain.util.TrackMetricsCalculator
import com.qazaqtour.app.core.domain.util.VoiceGuide
import com.qazaqtour.app.core.ui.theme.EcoRed
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

data class TrackerUiState(
    val isRecording: Boolean = false,
    val isPaused: Boolean = false,
    val elapsedSeconds: Long = 0,
    val metrics: TrackMetrics = TrackMetrics(),
    val accuracyMeters: Float? = null,
    val lastPoint: GeoPoint? = null,
    val ecoReportsCount: Int = 0,
    val activityType: String = "HIKE",
    val savedActivityId: Long? = null,
    @StringRes val saveMessageRes: Int? = null
)

class TrackerViewModel(
    private val trackingRepository: TrackingRepository,
    private val trailRepository: TrailRepository,
    private val activityRepository: ActivityRepository,
    private val appContext: Context,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrackerUiState(activityType = saved["activityType"] ?: "HIKE"))
    val uiState: StateFlow<TrackerUiState> = _uiState.asStateFlow()

    private val calculator = TrackMetricsCalculator()
    private var processedPointCount = 0
    private var startedAtMillis: Long = 0
    private var isSaving = false

    init {
        // Recover an in-progress session after process death / configuration change.
        viewModelScope.launch {
            TrackingForegroundService.restoreSession(appContext)
            val restored = TrackingForegroundService.snapshotPoints()
            if (restored.isEmpty() || _uiState.value.isRecording) return@launch
            val paused = TrackingForegroundService.sessionPaused.value
            var restoredMetrics = TrackMetrics()
            restored.forEach { restoredMetrics = calculator.processPoint(it) }
            processedPointCount = restored.size
            startedAtMillis = restored.first().timestampMillis
            _uiState.update {
                it.copy(
                    isRecording = true,
                    isPaused = paused,
                    // Approximation: wall-clock span of the recorded fixes.
                    elapsedSeconds = (restored.last().timestampMillis - startedAtMillis) / 1000,
                    lastPoint = restored.last(),
                    metrics = restoredMetrics
                )
            }
            // The service may have been killed with the process; resume it (idempotent if alive).
            if (!paused) sendServiceCommand(appContext, TrackingForegroundService.ACTION_START)
        }

        viewModelScope.launch {
            trackingRepository.ecoReportsCount.collect { count ->
                _uiState.update { it.copy(ecoReportsCount = count) }
            }
        }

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

        viewModelScope.launch {
            while (true) {
                delay(1000)
                if (_uiState.value.isRecording && !_uiState.value.isPaused) {
                    _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
                }
            }
        }
    }

    fun setActivityType(type: String) {
        if (!_uiState.value.isRecording) {
            saved["activityType"] = type
            _uiState.update { it.copy(activityType = type) }
        }
    }

    fun startTracking(context: Context) {
        calculator.reset()
        processedPointCount = 0
        startedAtMillis = System.currentTimeMillis()

        TrackingForegroundService.clearPoints(context)
        sendServiceCommand(context, TrackingForegroundService.ACTION_START)

        _uiState.update {
            it.copy(
                isRecording = true,
                isPaused = false,
                elapsedSeconds = 0,
                metrics = TrackMetrics(),
                saveMessageRes = null,
                savedActivityId = null
            )
        }
    }

    fun pauseTracking(context: Context) {
        val nextPaused = !_uiState.value.isPaused
        // Movement while paused must not be bridged into one straight-line step on resume.
        if (!nextPaused) calculator.breakSegment()
        sendServiceCommand(
            context,
            if (nextPaused) TrackingForegroundService.ACTION_PAUSE else TrackingForegroundService.ACTION_START
        )
        _uiState.update { it.copy(isPaused = nextPaused) }
    }

    private fun sendServiceCommand(context: Context, action: String) {
        val intent = Intent(context, TrackingForegroundService::class.java).apply {
            this.action = action
            putExtra(TrackingForegroundService.EXTRA_TITLE, context.getString(R.string.tracker_service_title))
            putExtra(TrackingForegroundService.EXTRA_TEXT, context.getString(R.string.tracker_service_active))
            putExtra(TrackingForegroundService.EXTRA_PAUSED_TEXT, context.getString(R.string.tracker_service_paused))
        }
        ContextCompat.startForegroundService(context, intent)
    }

    fun stopAndSaveTracking(context: Context, publishToCatalog: Boolean = false) {
        // Guard against double taps creating duplicate activities.
        if (isSaving || !_uiState.value.isRecording) return
        isSaving = true
        // Snapshot before sending STOP: the service removes the location callback on STOP,
        // so reading afterwards can race with the final in-flight fixes.
        val points = TrackingForegroundService.snapshotPoints()
        val stopIntent = Intent(context, TrackingForegroundService::class.java).apply {
            action = TrackingForegroundService.ACTION_STOP
        }
        context.startService(stopIntent)

        viewModelScope.launch {
          try {
            val distKm = _uiState.value.metrics.distanceMeters / 1000.0
            val elevM = _uiState.value.metrics.elevationGainMeters.toInt()

            val typePrefix = when (_uiState.value.activityType) {
                "WALK" -> context.getString(R.string.activity_type_walk)
                "RUN" -> context.getString(R.string.activity_type_run)
                "BIKE" -> context.getString(R.string.activity_type_bike)
                else -> context.getString(R.string.activity_type_hike)
            }
            val dateStr = SimpleDateFormat("dd.MM HH:mm", Locale.getDefault()).format(startedAtMillis)
            val title = context.getString(R.string.activity_default_title, typePrefix, dateStr)

            val savedId = activityRepository.saveRecordedActivity(
                title = title,
                activityType = _uiState.value.activityType,
                distanceKm = distKm,
                elevationGainMeters = elevM,
                durationSeconds = _uiState.value.elapsedSeconds,
                startedAtMillis = startedAtMillis,
                points = points
            )

            if (publishToCatalog) {
                trailRepository.publishRecordedTrackAsTrail(
                    title = title,
                    region = nearestRegion(points.firstOrNull()),
                    difficulty = if (distKm > 10.0) Difficulty.HARD else Difficulty.MODERATE,
                    distanceKm = distKm,
                    elevationGainMeters = elevM,
                    durationMinutes = (_uiState.value.elapsedSeconds / 60).toInt(),
                    points = points
                )
            }

            TrackingForegroundService.clearPoints(context)
            _uiState.update {
                it.copy(
                    isRecording = false,
                    isPaused = false,
                    saveMessageRes = if (publishToCatalog) R.string.tracker_saved_published else R.string.tracker_saved_success,
                    savedActivityId = savedId
                )
            }
          } catch (e: CancellationException) {
              throw e
          } catch (_: Exception) {
              // Points stay stored; the session is left paused so Finish can be retried.
              _uiState.update { it.copy(isPaused = true, saveMessageRes = R.string.common_error) }
          }
        }.invokeOnCompletion { isSaving = false }
    }

    /** Region of the catalog trail whose start is closest to [start]; Almaty if unknown. */
    private suspend fun nearestRegion(start: GeoPoint?): Region {
        if (start == null) return Region.ALMATY
        return trailRepository.allTrails.first()
            .filterNot { it.id.startsWith("user-") }
            .minByOrNull { GeoMath.haversineMeters(start.latitude, start.longitude, it.startLat, it.startLon) }
            ?.region ?: Region.ALMATY
    }

    fun reportEcoIncident() {
        val pt = _uiState.value.lastPoint
        if (pt == null) {
            _uiState.update {
                it.copy(saveMessageRes = R.string.tracker_eco_report_no_gps)
            }
            return
        }
        viewModelScope.launch {
            trackingRepository.submitEcoReport(
                latitude = pt.latitude,
                longitude = pt.longitude,
                category = "LITTER",
                note = ""
            )
            _uiState.update { it.copy(saveMessageRes = R.string.tracker_eco_report_success) }
        }
    }
}

@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel,
    onNavigateToActivityDetail: (Long) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val tick = { haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove) }
    val buzz = { haptics.performHapticFeedback(HapticFeedbackType.LongPress) }
    val voiceGuide = remember { VoiceGuide(context) }
    DisposableEffect(Unit) {
        onDispose { voiceGuide.shutdown() }
    }

    fun shouldShowRationale(permission: String): Boolean =
        context is Activity && ActivityCompat.shouldShowRequestPermissionRationale(context, permission)

    var pendingLocationPermissions by remember { mutableStateOf<Array<String>?>(null) }
    var showLocationRationale by remember { mutableStateOf(false) }
    var showNotificationRationale by remember { mutableStateOf(false) }
    var showPermanentlyDenied by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted && !shouldShowRationale(Manifest.permission.POST_NOTIFICATIONS)) {
            showPermanentlyDenied = true
        }
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        // Coarse-only would "record" without ever receiving a fix.
        val fineGranted = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true
        if (!fineGranted && grants.containsKey(Manifest.permission.ACCESS_FINE_LOCATION)) {
            Toast.makeText(context, R.string.tracker_need_precise, Toast.LENGTH_LONG).show()
            if (!shouldShowRationale(Manifest.permission.ACCESS_FINE_LOCATION)) {
                showPermanentlyDenied = true
            }
        }
        if (fineGranted) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                if (shouldShowRationale(Manifest.permission.POST_NOTIFICATIONS)) {
                    showNotificationRationale = true
                } else {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
            voiceGuide.speak(context.getString(R.string.tracker_voice_start))
            viewModel.startTracking(context)
        }
    }

    fun requestNotificationPermission() {
        if (shouldShowRationale(Manifest.permission.POST_NOTIFICATIONS)) {
            showNotificationRationale = true
        } else {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    fun requestLocationPermissions(perms: Array<String>) {
        if (perms.any(::shouldShowRationale)) {
            pendingLocationPermissions = perms
            showLocationRationale = true
        } else {
            permissionLauncher.launch(perms)
        }
    }

    fun startWithPermissionCheck() {
        val hasLocation = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasLocation) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                requestNotificationPermission()
            }
            voiceGuide.speak(context.getString(R.string.tracker_voice_start))
            viewModel.startTracking(context)
        } else {
            val perms = buildList {
                add(Manifest.permission.ACCESS_FINE_LOCATION)
                add(Manifest.permission.ACCESS_COARSE_LOCATION)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    add(Manifest.permission.POST_NOTIFICATIONS)
                }
            }.toTypedArray()
            requestLocationPermissions(perms)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top status row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.tracker_title),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            val statusText = when {
                !state.isRecording -> stringResource(R.string.tracker_status_ready)
                state.accuracyMeters != null -> stringResource(R.string.tracker_status_accuracy, state.accuracyMeters?.toInt() ?: 0)
                else -> stringResource(R.string.tracker_status_searching)
            }
            Surface(
                color = if (state.isRecording) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = statusText,
                    fontSize = 11.sp,
                    color = if (state.isRecording) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        // Timer and metrics card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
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

                Text(stringResource(R.string.tracker_time_elapsed), fontSize = 11.sp, color = TextMuted, letterSpacing = 1.sp)

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = formatDistanceKm(state.metrics.distanceMeters / 1000.0),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = MountainGreenPrimary
                        )
                        Text(stringResource(R.string.activity_metrics_distance), fontSize = 11.sp, color = TextMuted)
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = formatElevationGain(state.metrics.elevationGainMeters.toInt()),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = MountainGreenPrimary
                        )
                        Text(stringResource(R.string.trail_elevation_gain_label), fontSize = 11.sp, color = TextMuted)
                    }
                }
            }
        }

        // Saved Notification Banner / Snackbar
        if (state.saveMessageRes != null) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    state.saveMessageRes?.let { msgRes ->
                        Text(
                            text = stringResource(msgRes),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    state.savedActivityId?.let { activityId ->
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = { onNavigateToActivityDetail(activityId) },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(stringResource(R.string.tracker_save_open), fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Activity type selector when not recording
        if (!state.isRecording) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.tracker_select_activity_type),
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val types = listOf(
                        "HIKE" to R.string.activity_type_hike,
                        "WALK" to R.string.activity_type_walk,
                        "RUN" to R.string.activity_type_run,
                        "BIKE" to R.string.activity_type_bike
                    )
                    types.forEach { (typeKey, labelRes) ->
                        FilterChip(
                            selected = state.activityType == typeKey,
                            onClick = { tick(); viewModel.setActivityType(typeKey) },
                            label = { Text(stringResource(labelRes), fontSize = 12.sp) }
                        )
                    }
                }
            }
        }

        // Bottom action controls
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = viewModel::reportEcoIncident,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(Icons.Default.ReportProblem, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.size(6.dp))
                Text(
                    text = stringResource(R.string.tracker_eco_report_btn),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (!state.isRecording) {
                Button(
                    onClick = { buzz(); startWithPermissionCheck() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(stringResource(R.string.tracker_start), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { buzz(); viewModel.pauseTracking(context) },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.isPaused) MountainGreenPrimary else Color(0xFFFFB300),
                            contentColor = if (state.isPaused) MaterialTheme.colorScheme.onPrimary else Color.Black
                        )
                    ) {
                        Icon(if (state.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(if (state.isPaused) R.string.tracker_resume else R.string.tracker_pause), maxLines = 1)
                    }

                    Button(
                        onClick = {
                            buzz()
                            voiceGuide.speak(context.getString(R.string.tracker_voice_finish))
                            viewModel.stopAndSaveTracking(context, publishToCatalog = false)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EcoRed, contentColor = Color.White)
                    ) {
                        Icon(Icons.Default.Stop, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(R.string.tracker_finish), maxLines = 1)
                    }
                }
            }
        }

        // Lets the last button scroll clear of the floating bar.
        Spacer(modifier = Modifier.height(LocalBottomBarPadding.current))
    }

    if (showLocationRationale) {
        PermissionRationaleDialog(
            message = stringResource(R.string.tracker_permission_location),
            onDismiss = { showLocationRationale = false },
            onContinue = {
                showLocationRationale = false
                pendingLocationPermissions?.let { permissionLauncher.launch(it) }
                pendingLocationPermissions = null
            },
        )
    }
    if (showNotificationRationale) {
        PermissionRationaleDialog(
            message = stringResource(R.string.tracker_permission_notification),
            onDismiss = { showNotificationRationale = false },
            onContinue = {
                showNotificationRationale = false
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            },
        )
    }
    if (showPermanentlyDenied) {
        PermissionPermanentlyDeniedDialog(
            onDismiss = { showPermanentlyDenied = false },
            onOpenSettings = {
                showPermanentlyDenied = false
                context.openAppSettings()
            },
        )
    }
}
