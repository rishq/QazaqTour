package com.qazaqtour.app.feature.tracker

import android.location.Location
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.ui.theme.QazaqTourTheme
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.lifecycle.SavedStateHandle
import androidx.compose.foundation.layout.heightIn
import android.widget.Toast
import kotlinx.coroutines.CancellationException
import com.qazaqtour.app.core.ui.components.formatDistanceKm
import com.qazaqtour.app.core.ui.components.formatElevationGain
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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.structuralEqualityPolicy
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
    val isRestoring: Boolean = true,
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
) {
    val canStart: Boolean get() = !isRestoring && !isRecording
}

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
        // The tracker tab can remain alive while Settings deletes the profile.
        viewModelScope.launch {
            TrackingForegroundService.erased.collect {
                calculator.reset()
                processedPointCount = 0
                startedAtMillis = 0
                _uiState.value = TrackerUiState(isRestoring = false)
            }
        }

        // Recover an in-progress session after process death / configuration change.
        viewModelScope.launch {
            TrackingForegroundService.restoreSession(appContext)
            val restored = TrackingForegroundService.snapshotPoints()
            val clock = TrackingForegroundService.clock
            if (restored.isEmpty() && clock.startedAtMillis == 0L) {
                _uiState.update { it.copy(isRestoring = false) }
                return@launch
            }
            val paused = TrackingForegroundService.sessionPaused.value
            val breaks = TrackingForegroundService.breaks.toSet()
            var restoredMetrics = TrackMetrics()
            restored.forEachIndexed { index, point ->
                if (index in breaks) calculator.breakSegment()
                restoredMetrics = calculator.processPoint(point)
            }
            processedPointCount = restored.size
            // Sessions saved by older versions have no clock; fall back to the span of the fixes.
            startedAtMillis = clock.startedAtMillis.takeIf { it > 0 } ?: restored.first().timestampMillis
            val elapsedMillis = if (clock.startedAtMillis > 0) {
                clock.elapsedMillis(System.currentTimeMillis())
            } else {
                restored.last().timestampMillis - startedAtMillis
            }
            _uiState.update {
                it.copy(
                    isRestoring = false,
                    isRecording = true,
                    isPaused = paused,
                    activityType = TrackingForegroundService.activityType,
                    elapsedSeconds = elapsedMillis / 1000,
                    lastPoint = restored.lastOrNull(),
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
                _uiState.first { it.isRecording && !it.isPaused }
                delay(1000)
                if (_uiState.value.isRecording && !_uiState.value.isPaused) {
                    val clock = TrackingForegroundService.clock
                    _uiState.update {
                        // The service starts the clock asynchronously; count locally until it has.
                        it.copy(
                            elapsedSeconds = if (clock.runningSinceMillis > 0) {
                                clock.elapsedMillis(System.currentTimeMillis()) / 1000
                            } else {
                                it.elapsedSeconds + 1
                            }
                        )
                    }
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
        if (!_uiState.value.canStart) return
        calculator.reset()
        processedPointCount = 0
        startedAtMillis = System.currentTimeMillis()

        TrackingForegroundService.clearPoints(context)
        TrackingForegroundService.activityType = _uiState.value.activityType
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
        if (isSaving || !_uiState.value.isRecording) return
        val nextPaused = !_uiState.value.isPaused
        // Movement while paused must not be bridged into one straight-line step on resume.
        if (!nextPaused) calculator.breakSegment()
        sendServiceCommand(
            context,
            if (nextPaused) TrackingForegroundService.ACTION_PAUSE else TrackingForegroundService.ACTION_START
        )
        _uiState.update { it.copy(isPaused = nextPaused) }
    }

    fun clearSaveMessage() {
        _uiState.update { it.copy(saveMessageRes = null, savedActivityId = null) }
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

    fun reportEcoIncident(latitude: Double?, longitude: Double?) {
        if (latitude == null || longitude == null) {
            _uiState.update {
                it.copy(saveMessageRes = R.string.tracker_eco_report_no_gps)
            }
            return
        }
        viewModelScope.launch {
            trackingRepository.submitEcoReport(
                latitude = latitude,
                longitude = longitude,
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
    liveViewModel: LiveNavViewModel,
    modifier: Modifier = Modifier,
    onNavigateToActivityDetail: (Long) -> Unit = {}
) {
    val snapshot = viewModel.uiState.collectAsStateWithLifecycle()
    // A timer tick should only invalidate the elapsed-time label, not the map and controls.
    val state by remember(snapshot) {
        derivedStateOf(structuralEqualityPolicy()) { snapshot.value.copy(elapsedSeconds = 0) }
    }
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

    val live by liveViewModel.state.collectAsStateWithLifecycle()
    val recorded by TrackingForegroundService.recordedPoints.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    fun hasFineLocation() =
        ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED

    // Re-checked on every resume: the user can change the permission in system settings.
    var locationGranted by remember { mutableStateOf(hasFineLocation()) }
    LifecycleResumeEffect(Unit) {
        locationGranted = hasFineLocation()
        onPauseOrDispose { }
    }
    val viewLocationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        locationGranted = hasFineLocation()
        if (!locationGranted && !shouldShowRationale(Manifest.permission.ACCESS_FINE_LOCATION)) showPermanentlyDenied = true
    }

    // High-rate updates only while this screen is visible; recording has its own service.
    LaunchedEffect(locationGranted, lifecycleOwner) {
        if (!locationGranted) return@LaunchedEffect
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            screenLocationUpdates(context).collect(liveViewModel::onLocation)
        }
    }

    val view = LocalView.current
    DisposableEffect(live.destination != null) {
        view.keepScreenOn = live.destination != null
        onDispose { view.keepScreenOn = false }
    }

    // One announcement per maneuver, close enough to act on it.
    var announcedStep by remember(live.route) { mutableIntStateOf(-1) }
    val progress = live.progress
    val spokenDistance = progress?.let { formatDistanceKm(it.distanceToNextMeters / 1000.0) }.orEmpty()
    LaunchedEffect(progress?.nextStepIndex, progress?.arrived, progress?.distanceToNextMeters) {
        val current = progress ?: return@LaunchedEffect
        if (!live.voice) return@LaunchedEffect
        val reach = if (live.travelMode == TravelMode.CAR) 300.0 else 80.0
        if (current.arrived) {
            if (announcedStep != Int.MAX_VALUE) {
                announcedStep = Int.MAX_VALUE
                voiceGuide.speak(context.getString(R.string.livenav_arrived))
            }
        } else if (current.nextStep != null && current.distanceToNextMeters <= reach && announcedStep != current.nextStepIndex) {
            announcedStep = current.nextStepIndex
            val maneuver = context.getString(maneuverTextRes(current.nextStep), current.nextStep.exit ?: 0)
            voiceGuide.speak(context.getString(R.string.livenav_voice_in, spokenDistance, maneuver))
        }
    }

    val controller = remember { NavMapController() }
    var following by rememberSaveable { mutableStateOf(true) }
    var showSearch by rememberSaveable { mutableStateOf(false) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var panelHeightPx by remember { mutableIntStateOf(0) }
    val barPadding = LocalBottomBarPadding.current
    val barPaddingPx = with(LocalDensity.current) { barPadding.roundToPx() }
    val droppedPin = stringResource(R.string.livenav_dropped_pin)

    fun startNavigation(destination: Destination) {
        showSearch = false
        following = true
        liveViewModel.navigateTo(destination)
    }

    Box(modifier = modifier.fillMaxSize()) {
        NavigationMapView(
            controller = controller,
            location = live.location,
            route = live.route?.points.orEmpty(),
            destination = live.destination,
            track = if (state.isRecording) recorded else emptyList(),
            following = following,
            northUp = live.northUp,
            tilted = live.tilted,
            buildings3d = live.buildings3d,
            terrain = live.terrain,
            bottomInsetPx = panelHeightPx + barPaddingPx,
            onFollowingLost = { following = false },
            onLongPress = { lat, lon -> startNavigation(Destination(lat, lon, droppedPin)) },
            modifier = Modifier.fillMaxSize()
        )

        // The map is always dark, so the controls over it are too.
        QazaqTourTheme(darkTheme = true) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = barPadding + 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (live.destination != null) {
                    InstructionCard(
                        state = live,
                        onRetry = { live.destination?.let(liveViewModel::navigateTo) },
                        onStop = liveViewModel::stopNavigation
                    )
                }
                when {
                    !locationGranted -> Button(onClick = {
                        viewLocationLauncher.launch(
                            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                        )
                    }) { Text(stringResource(R.string.navigation_allow_location)) }
                    live.gpsLost -> StatusChip(stringResource(R.string.livenav_gps_lost), warning = true)
                    live.location == null -> StatusChip(stringResource(R.string.tracker_status_searching))
                    // While navigating the card needs the room; accuracy stays in the menu.
                    live.destination == null ->
                        StatusChip(stringResource(R.string.tracker_status_accuracy, live.location?.accuracy?.toInt() ?: 0))
                }
                state.saveMessageRes?.let { message ->
                    Panel(Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(start = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(stringResource(message), fontSize = 13.sp, modifier = Modifier.weight(1f))
                            state.savedActivityId?.let { id ->
                                TextButton(onClick = { onNavigateToActivityDetail(id) }) {
                                    Text(stringResource(R.string.tracker_save_open))
                                }
                            }
                            IconButton(onClick = viewModel::clearSaveMessage) {
                                Icon(Icons.Default.Close, contentDescription = stringResource(R.string.common_close))
                            }
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    SpeedReadout(live, Modifier.align(Alignment.BottomStart).padding(bottom = 24.dp))
                    SideControls(
                        state = live,
                        controller = controller,
                        following = following,
                        // After a manual pan the compass first brings the camera back.
                        onCompass = { if (following) liveViewModel.toggleNorthUp() else following = true },
                        onTilt = liveViewModel::toggleTilt,
                        onRecenter = { following = true },
                        onReport = {
                            viewModel.reportEcoIncident(
                                live.location?.latitude ?: state.lastPoint?.latitude,
                                live.location?.longitude ?: state.lastPoint?.longitude
                            )
                        },
                        modifier = Modifier.align(Alignment.CenterEnd)
                    )
                }

                Panel(Modifier.fillMaxWidth().animateContentSize().onSizeChanged { panelHeightPx = it.height }) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        live.progress?.let { NavigationStats(it) }
                        if (state.isRecording) {
                            Row(Modifier.fillMaxWidth()) {
                                ElapsedTimeStat(snapshot, Modifier.weight(1f))
                                Stat(
                                    stringResource(R.string.activity_metrics_distance),
                                    formatDistanceKm(state.metrics.distanceMeters / 1000.0),
                                    Modifier.weight(1f)
                                )
                                Stat(
                                    stringResource(R.string.trail_elevation_gain_label),
                                    formatElevationGain(state.metrics.elevationGainMeters.toInt()),
                                    Modifier.weight(1f)
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            FilledTonalIconButton(onClick = { showSearch = true }, modifier = Modifier.size(48.dp)) {
                                Icon(Icons.Default.Search, contentDescription = stringResource(R.string.livenav_search))
                            }
                            val buttonModifier = Modifier.weight(1f).heightIn(min = 52.dp)
                            if (!state.isRecording) {
                                Button(onClick = { buzz(); startWithPermissionCheck() }, enabled = state.canStart, modifier = buttonModifier) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(stringResource(R.string.tracker_start), fontWeight = FontWeight.Bold, maxLines = 1)
                                }
                            } else {
                                Button(
                                    onClick = { buzz(); viewModel.pauseTracking(context) },
                                    modifier = buttonModifier,
                                    contentPadding = PaddingValues(horizontal = 4.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (state.isPaused) MountainGreenPrimary else Color(0xFFFFB300),
                                        contentColor = if (state.isPaused) MaterialTheme.colorScheme.onPrimary else Color.Black
                                    )
                                ) {
                                    Text(
                                        stringResource(if (state.isPaused) R.string.tracker_resume else R.string.tracker_pause),
                                        fontSize = 13.sp,
                                        maxLines = 1
                                    )
                                }
                                Button(
                                    onClick = {
                                        buzz()
                                        voiceGuide.speak(context.getString(R.string.tracker_voice_finish))
                                        viewModel.stopAndSaveTracking(context, publishToCatalog = false)
                                    },
                                    modifier = buttonModifier,
                                    contentPadding = PaddingValues(horizontal = 4.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = EcoRed, contentColor = Color.White)
                                ) {
                                    Text(stringResource(R.string.tracker_finish), fontSize = 13.sp, maxLines = 1)
                                }
                            }
                            FilledTonalIconButton(onClick = { showSettings = true }, modifier = Modifier.size(48.dp)) {
                                Icon(Icons.Default.Menu, contentDescription = stringResource(R.string.livenav_menu))
                            }
                        }
                    }
                }
            }

            if (showSearch) {
                SearchSheet(
                    state = live,
                    onSearch = liveViewModel::search,
                    onMode = liveViewModel::setTravelMode,
                    onPick = ::startNavigation,
                    onDismiss = { showSearch = false }
                )
            }
            if (showSettings) {
                SettingsSheet(
                    state = live,
                    tracker = state,
                    viewModel = liveViewModel,
                    onActivityType = { tick(); viewModel.setActivityType(it) },
                    onDismiss = { showSettings = false }
                )
            }
        }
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

/** One-second GPS fixes for the on-screen puck, speed and guidance. Removed when collection stops. */
private fun screenLocationUpdates(context: Context): Flow<Location> = callbackFlow {
    val stop = requestDeviceLocation(context, 1000L, 500L, 0f) { trySend(it) }
    awaitClose { stop() }
}

@Composable
private fun ElapsedTimeStat(snapshot: androidx.compose.runtime.State<TrackerUiState>, modifier: Modifier) {
    val seconds = snapshot.value.elapsedSeconds
    Stat(
        stringResource(R.string.tracker_time_elapsed),
        String.format(Locale.US, "%02d:%02d:%02d", seconds / 3600, seconds % 3600 / 60, seconds % 60),
        modifier
    )
}
