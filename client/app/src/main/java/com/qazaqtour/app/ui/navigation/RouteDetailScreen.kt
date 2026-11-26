package com.qazaqtour.app.ui.navigation

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import android.os.SystemClock
import android.speech.tts.TextToSpeech
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.data.HikingRoute
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.data.RouteRepository
import com.qazaqtour.app.data.RouteTracker
import com.qazaqtour.app.data.TrackerSnapshot
import com.qazaqtour.app.data.activityLabel
import com.qazaqtour.app.data.formatClock
import com.qazaqtour.app.data.formatDistance
import com.qazaqtour.app.data.formatDuration
import com.qazaqtour.app.data.formatElevation
import com.qazaqtour.app.data.formatPace
import com.qazaqtour.app.data.formatSpeed
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestLight
import com.qazaqtour.app.ui.theme.OutlineWarm
import com.qazaqtour.app.ui.theme.Terracotta
import com.qazaqtour.app.ui.theme.TextPrimary
import com.qazaqtour.app.ui.theme.TextSecondary
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.roundToInt

enum class RoutePhase { PREVIEW, CONFIG, ACTIVE }

private val Panel = Color(0xFF1B221E)
private val PanelSoft = Color(0xFF29322C)
private val PanelMuted = Color(0xFFA6B1A9)
private val StartGreen = Color(0xFF2F9E63)
private val Danger = Color(0xFFE06054)
private const val FIX_MAX_AGE_NS = 60_000_000_000L

@Composable
fun RouteDetailScreen(routeId: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val route = remember(routeId) { RouteRepository.get(context).byId(routeId) }
    if (route == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Маршрут не найден", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onBack) { Text("Назад") }
        }
        return
    }
    RouteDetailContent(route = route, onBack = onBack)
}

@Composable
private fun RouteDetailContent(route: HikingRoute, onBack: () -> Unit) {
    val context = LocalContext.current
    val place = remember(route.placeId) { PlaceRepository().byId(route.placeId) }

    var phase by rememberSaveable { mutableStateOf(RoutePhase.PREVIEW) }
    var activity by rememberSaveable(route.id) { mutableStateOf(activityLabel(route.activity)) }
    var liveShare by rememberSaveable { mutableStateOf(false) }
    var turnByTurn by rememberSaveable { mutableStateOf(true) }
    var wrongTurn by rememberSaveable { mutableStateOf(true) }
    var voice by rememberSaveable { mutableStateOf(true) }
    var autoPause by rememberSaveable { mutableStateOf(false) }
    var keepScreenOn by rememberSaveable { mutableStateOf(true) }
    var downloaded by rememberSaveable { mutableStateOf(false) }

    var showMore by remember { mutableStateOf(false) }
    var showActivityPicker by remember { mutableStateOf(false) }
    var showPermissionDialog by remember { mutableStateOf(false) }
    var showFinishConfirm by remember { mutableStateOf(false) }
    var showSummary by remember { mutableStateOf(false) }
    var finishedSnapshot by remember { mutableStateOf<TrackerSnapshot?>(null) }
    var follow by remember { mutableStateOf(false) }

    var tracker by remember(route.id) { mutableStateOf(RouteTracker(route)) }
    var snapshot by remember { mutableStateOf(tracker.snapshot(SystemClock.elapsedRealtime())) }
    var spokenStep by remember { mutableIntStateOf(-1) }

    var permissionGranted by remember {
        mutableStateOf(
            context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED,
        )
    }

    var location by remember { mutableStateOf<Location?>(null) }
    rememberLocationUpdates(enabled = permissionGranted) { location = it }

    fun beginSession() {
        val fresh = RouteTracker(route)
        fresh.start(SystemClock.elapsedRealtime())
        tracker = fresh
        snapshot = fresh.snapshot(SystemClock.elapsedRealtime())
        location = null
        spokenStep = -1
        follow = true
        phase = RoutePhase.ACTIVE
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        permissionGranted = granted
        if (granted) beginSession() else showPermissionDialog = true
    }

    fun requestStart() {
        if (permissionGranted) {
            beginSession()
        } else {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    fun shareLocation() {
        val current = location?.takeIf {
            SystemClock.elapsedRealtimeNanos() - it.elapsedRealtimeNanos <= FIX_MAX_AGE_NS
        }
        if (current == null) {
            liveShare = false
            Toast.makeText(context, "Ждём сигнал GPS…", Toast.LENGTH_SHORT).show()
            return
        }
        val text = "Я на маршруте «${route.name}»: https://maps.google.com/?q=${current.latitude},${current.longitude}"
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(send, "Поделиться позицией"))
    }

    fun finishSession() {
        val now = SystemClock.elapsedRealtime()
        tracker.tick(now, autoPause)
        finishedSnapshot = tracker.snapshot(now)
        phase = RoutePhase.PREVIEW
        follow = false
        showSummary = true
        val fresh = RouteTracker(route)
        tracker = fresh
        snapshot = fresh.snapshot(now)
    }

    fun onBackAction() {
        when (phase) {
            RoutePhase.ACTIVE -> showFinishConfirm = true
            RoutePhase.CONFIG -> phase = RoutePhase.PREVIEW
            RoutePhase.PREVIEW -> onBack()
        }
    }

    BackHandler(enabled = phase != RoutePhase.PREVIEW) {
        when (phase) {
            RoutePhase.ACTIVE -> showFinishConfirm = true
            RoutePhase.CONFIG -> phase = RoutePhase.PREVIEW
            RoutePhase.PREVIEW -> Unit
        }
    }

    val restoredActive = remember { phase == RoutePhase.ACTIVE }
    LaunchedEffect(restoredActive) {
        if (restoredActive) {
            phase = RoutePhase.PREVIEW
            Toast.makeText(context, "Сессия прервана — начните заново", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(location, phase) {
        val current = location ?: return@LaunchedEffect
        if (SystemClock.elapsedRealtimeNanos() - current.elapsedRealtimeNanos > FIX_MAX_AGE_NS) {
            return@LaunchedEffect
        }
        if (phase == RoutePhase.ACTIVE) {
            tracker.addLocation(
                latitude = current.latitude,
                longitude = current.longitude,
                elevationM = if (current.hasAltitude()) current.altitude else null,
                reportedSpeedMps = if (current.hasSpeed()) current.speed else null,
                accuracyM = current.accuracy,
                nowMs = SystemClock.elapsedRealtime(),
            )
            snapshot = tracker.snapshot(SystemClock.elapsedRealtime())
        }
    }

    LaunchedEffect(phase, tracker, autoPause) {
        while (phase == RoutePhase.ACTIVE) {
            kotlinx.coroutines.delay(1_000)
            val now = SystemClock.elapsedRealtime()
            tracker.tick(now, autoPause)
            snapshot = tracker.snapshot(now)
        }
    }

    val window = (context as? Activity)?.window
    DisposableEffect(phase, keepScreenOn) {
        if (phase == RoutePhase.ACTIVE && keepScreenOn) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        onDispose { window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) }
    }

    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember {
        TextToSpeech(context.applicationContext) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
    }
    LaunchedEffect(ttsReady) {
        if (ttsReady) {
            tts.setLanguage(Locale("ru", "RU"))
            tts.setSpeechRate(0.95f)
        }
    }
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    LaunchedEffect(
        snapshot.nextStepIndex,
        snapshot.distanceToStepM,
        voice,
        phase,
        ttsReady,
    ) {
        val step = snapshot.nextStep ?: return@LaunchedEffect
        if (phase == RoutePhase.ACTIVE && voice && ttsReady &&
            snapshot.distanceToStepM <= 80.0 && snapshot.nextStepIndex != spokenStep
        ) {
            tts.speak(step.instruction, TextToSpeech.QUEUE_FLUSH, null, "step-${snapshot.nextStepIndex}")
            spokenStep = snapshot.nextStepIndex
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val previewHeight = (maxHeight * 0.50f).coerceIn(300.dp, 360.dp)
        val configHeight = maxHeight * 0.90f
        val activeHeight = (maxHeight * 0.58f).coerceIn(330.dp, 410.dp)
        val density = LocalDensity.current
        val previewPx = with(density) { previewHeight.toPx() }
        val configPx = with(density) { configHeight.toPx() }
        val activePx = with(density) { activeHeight.toPx() }
        val maxStretchPx = with(density) { 56.dp.toPx() }

        fun targetPx(target: RoutePhase): Float = when (target) {
            RoutePhase.PREVIEW -> previewPx
            RoutePhase.CONFIG -> configPx
            RoutePhase.ACTIVE -> activePx
        }

        val scope = rememberCoroutineScope()
        var panelPx by remember { mutableFloatStateOf(previewPx) }
        var panelJob by remember { mutableStateOf<Job?>(null) }
        var releaseVelocity by remember { mutableFloatStateOf(0f) }

        fun settlePanel(target: Float, velocity: Float = 0f) {
            panelJob?.cancel()
            panelJob = scope.launch {
                animate(
                    initialValue = panelPx,
                    targetValue = target,
                    initialVelocity = velocity,
                    animationSpec = spring(dampingRatio = 0.86f, stiffness = 450f),
                ) { value, _ -> panelPx = value }
            }
        }

        LaunchedEffect(phase) {
            val velocity = releaseVelocity
            releaseVelocity = 0f
            settlePanel(targetPx(phase), velocity)
        }

        val panelDrag = rememberDraggableState { delta ->
            val raw = panelPx - delta
            panelPx = when {
                raw < previewPx -> previewPx - ((previewPx - raw) * 0.25f).coerceAtMost(maxStretchPx)
                raw > configPx -> configPx + ((raw - configPx) * 0.25f).coerceAtMost(maxStretchPx)
                else -> raw
            }
        }
        val navBarBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

        Box(modifier = Modifier.fillMaxSize()) {
            RouteMap(
                route = route,
                phase = phase,
                userLocation = location,
                follow = follow,
                fitBottomPadding = previewHeight + 18.dp,
                onUserPan = { if (phase == RoutePhase.ACTIVE) follow = false },
                modifier = Modifier.fillMaxSize(),
            )

            Surface(
                onClick = ::onBackAction,
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .statusBarsPadding()
                    .padding(12.dp)
                    .size(44.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Назад",
                        tint = TextPrimary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }

            Text(
                text = "© OpenStreetMap · OpenFreeMap",
                fontSize = 9.sp,
                color = TextSecondary,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = 14.dp, end = 12.dp),
            )

            if (phase == RoutePhase.ACTIVE) {
                Surface(
                    onClick = { follow = true },
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(top = 38.dp, end = 12.dp)
                        .size(44.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "К моей позиции",
                            tint = if (follow) Forest else TextSecondary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }

            val nextStep = snapshot.nextStep
            if (phase == RoutePhase.ACTIVE && turnByTurn &&
                nextStep != null && !snapshot.arrived
            ) {
                Surface(
                    color = Panel.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(16.dp),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .statusBarsPadding()
                        .padding(start = 12.dp, end = 64.dp, top = 64.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            Icons.Default.KeyboardArrowRight,
                            contentDescription = null,
                            tint = Color(0xFF7AD9A0),
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                "Через ${formatDistance(snapshot.distanceToStepM)}",
                                color = PanelMuted,
                                fontSize = 10.sp,
                            )
                            Text(
                                nextStep.instruction,
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 2,
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .layout { measurable, constraints ->
                        val height = panelPx.roundToInt().coerceIn(0, constraints.maxHeight)
                        val placeable = measurable.measure(Constraints.fixed(constraints.maxWidth, height))
                        layout(constraints.maxWidth, height) { placeable.place(0, 0) }
                    },
                color = Panel,
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                shadowElevation = 18.dp,
            ) {
                Column(modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
                    SheetHandle(
                        onClick = {
                            when (phase) {
                                RoutePhase.PREVIEW -> phase = RoutePhase.CONFIG
                                RoutePhase.CONFIG -> phase = RoutePhase.PREVIEW
                                RoutePhase.ACTIVE -> Unit
                            }
                        },
                        modifier = if (phase != RoutePhase.ACTIVE) {
                            Modifier.draggable(
                                state = panelDrag,
                                orientation = Orientation.Vertical,
                                onDragStarted = {
                                    panelJob?.cancel()
                                    releaseVelocity = 0f
                                },
                                onDragStopped = { velocity ->
                                    val expandVelocity = -velocity
                                    val target = when {
                                        expandVelocity > 800f -> RoutePhase.CONFIG
                                        expandVelocity < -800f -> RoutePhase.PREVIEW
                                        panelPx > (previewPx + configPx) / 2f -> RoutePhase.CONFIG
                                        else -> RoutePhase.PREVIEW
                                    }
                                    if (target == phase) {
                                        settlePanel(targetPx(target), expandVelocity)
                                    } else {
                                        releaseVelocity = expandVelocity
                                        phase = target
                                    }
                                },
                            )
                        } else {
                            Modifier
                        },
                    )
                    Crossfade(
                        targetState = phase,
                        animationSpec = tween(180),
                        label = "route-phase",
                        modifier = Modifier.fillMaxSize(),
                    ) { current ->
                        when (current) {
                            RoutePhase.PREVIEW -> PreviewContent(
                                route = route,
                                place = place,
                                activity = activity,
                                downloaded = downloaded,
                                onClose = ::onBackAction,
                                onMore = { showMore = true },
                                onActivity = { showActivityPicker = true },
                                onDownload = {
                                    downloaded = !downloaded
                                    Toast.makeText(
                                        context,
                                        if (downloaded) "Маршрут доступен офлайн" else "Отметка снята",
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                },
                                onStart = { phase = RoutePhase.CONFIG },
                                bottomPadding = navBarBottom,
                            )

                            RoutePhase.CONFIG -> ConfigContent(
                                route = route,
                                activity = activity,
                                snapshot = snapshot,
                                liveShare = liveShare,
                                turnByTurn = turnByTurn,
                                wrongTurn = wrongTurn,
                                voice = voice,
                                autoPause = autoPause,
                                keepScreenOn = keepScreenOn,
                                onClose = { phase = RoutePhase.PREVIEW },
                                onActivity = { showActivityPicker = true },
                                onLiveShare = {
                                    liveShare = it
                                    if (it) shareLocation()
                                },
                                onTurnByTurn = { turnByTurn = it },
                                onWrongTurn = { wrongTurn = it },
                                onVoice = { voice = it },
                                onAutoPause = { autoPause = it },
                                onKeepScreenOn = { keepScreenOn = it },
                                onStart = ::requestStart,
                                bottomPadding = navBarBottom,
                            )

                            RoutePhase.ACTIVE -> ActiveContent(
                                route = route,
                                snapshot = snapshot,
                                wrongTurn = wrongTurn,
                                hasFix = location != null,
                                onShare = ::shareLocation,
                                onPauseToggle = {
                                    val now = SystemClock.elapsedRealtime()
                                    if (snapshot.paused) tracker.resume(now) else tracker.pause(now)
                                    snapshot = tracker.snapshot(now)
                                },
                                onFinish = ::finishSession,
                                onClose = { showFinishConfirm = true },
                                bottomPadding = navBarBottom,
                            )
                        }
                    }
                }
            }
        }
    }

    if (showMore) {
        RouteDetailsDialog(route = route, onDismiss = { showMore = false })
    }
    if (showActivityPicker) {
        ActivityDialog(
            selected = activity,
            onSelect = {
                activity = it
                showActivityPicker = false
            },
            onDismiss = { showActivityPicker = false },
        )
    }
    if (showPermissionDialog) {
        AlertDialog(
            onDismissRequest = { showPermissionDialog = false },
            title = { Text("Нужен доступ к геолокации") },
            text = {
                Text(
                    "Для трекинга маршрута разрешите доступ к местоположению. Без GPS карта откроется, " +
                        "но время, дистанция и набор высоты не будут считаться.",
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPermissionDialog = false
                        permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    },
                ) { Text("Разрешить") }
            },
            dismissButton = {
                TextButton(onClick = { showPermissionDialog = false }) { Text("Не сейчас") }
            },
        )
    }
    if (showFinishConfirm) {
        AlertDialog(
            onDismissRequest = { showFinishConfirm = false },
            title = { Text("Завершить маршрут?") },
            text = { Text("Текущая статистика сохранится в итогах маршрута.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showFinishConfirm = false
                        finishSession()
                    },
                ) { Text("Завершить") }
            },
            dismissButton = {
                TextButton(onClick = { showFinishConfirm = false }) { Text("Продолжить") }
            },
        )
    }
    finishedSnapshot?.let { finished ->
        if (showSummary) {
            SummaryDialog(
                snapshot = finished,
                onDismiss = {
                    showSummary = false
                    finishedSnapshot = null
                },
            )
        }
    }
}

@Composable
private fun SheetHandle(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.White.copy(alpha = 0.24f)),
        )
    }
}

@Composable
private fun PreviewContent(
    route: HikingRoute,
    place: Place?,
    activity: String,
    downloaded: Boolean,
    onClose: () -> Unit,
    onMore: () -> Unit,
    onActivity: () -> Unit,
    onDownload: () -> Unit,
    onStart: () -> Unit,
    bottomPadding: androidx.compose.ui.unit.Dp,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    route.name,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    "${place?.name ?: route.subtitle} · ${route.difficulty}",
                    color = PanelMuted,
                    fontSize = 12.sp,
                )
            }
            IconButton(onClick = onClose) {
                Icon(Icons.Default.Close, contentDescription = "Закрыть", tint = Color.White)
            }
        }
        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RouteMetric("Дистанция", formatDistance(route.distanceM), Modifier.weight(1f))
                RouteMetric("Набор", "+${route.ascentM} / −${route.descentM} м", Modifier.weight(1f))
                RouteMetric("Время", formatDuration(route.durationFor(activity)), Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            ElevationChart(route = route, modifier = Modifier.fillMaxWidth().height(50.dp))
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SheetAction("Ещё", Icons.Default.MoreVert, onMore, Modifier.weight(1f))
                SheetAction("Activity", Icons.Default.PlayArrow, onActivity, Modifier.weight(1f))
                SheetAction(
                    if (downloaded) "Скачано" else "Скачать",
                    Icons.Default.Check,
                    onDownload,
                    Modifier.weight(1f),
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                "Открыть в карте",
                color = PanelMuted,
                fontSize = 10.sp,
                modifier = Modifier.padding(bottom = 6.dp),
            )
            ExternalMapsRow(
                latitude = route.start.latitude,
                longitude = route.start.longitude,
                label = route.name,
                dark = true,
            )
        }
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(52.dp).padding(bottom = 2.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = StartGreen, contentColor = Color.White),
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(6.dp))
            Text("Старт", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(bottomPadding + 10.dp))
    }
}

@Composable
private fun ConfigContent(
    route: HikingRoute,
    activity: String,
    snapshot: TrackerSnapshot,
    liveShare: Boolean,
    turnByTurn: Boolean,
    wrongTurn: Boolean,
    voice: Boolean,
    autoPause: Boolean,
    keepScreenOn: Boolean,
    onClose: () -> Unit,
    onActivity: () -> Unit,
    onLiveShare: (Boolean) -> Unit,
    onTurnByTurn: (Boolean) -> Unit,
    onWrongTurn: (Boolean) -> Unit,
    onVoice: (Boolean) -> Unit,
    onAutoPause: (Boolean) -> Unit,
    onKeepScreenOn: (Boolean) -> Unit,
    onStart: () -> Unit,
    bottomPadding: androidx.compose.ui.unit.Dp,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Настройки маршрута",
                    color = Color.White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(route.name, color = PanelMuted, fontSize = 12.sp)
            }
            IconButton(onClick = onClose) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Свернуть", tint = Color.White)
            }
        }
        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
        ) {
            StatsGrid(snapshot)
            Spacer(Modifier.height(12.dp))
            Text(
                "Настройки",
                color = PanelMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 2.dp),
            )
            ActivityRow(activity = activity, onClick = onActivity)
            PanelDivider()
            SettingRow(
                title = "Live Share",
                subtitle = "Отправить ссылку на позицию",
                checked = liveShare,
                onCheckedChange = onLiveShare,
            )
            PanelDivider()
            SettingRow(
                title = "Turn by turn",
                subtitle = "Подсказки по маршруту",
                checked = turnByTurn,
                onCheckedChange = onTurnByTurn,
            )
            PanelDivider()
            SettingRow(
                title = "Wrong-turn alerts",
                subtitle = "Если вы отклонились",
                checked = wrongTurn,
                onCheckedChange = onWrongTurn,
            )
            PanelDivider()
            SettingRow(
                title = "Voice navigation",
                subtitle = "Голосовые подсказки",
                checked = voice,
                onCheckedChange = onVoice,
            )
            PanelDivider()
            SettingRow(
                title = "Auto-pause",
                subtitle = "Пауза при остановке",
                checked = autoPause,
                onCheckedChange = onAutoPause,
            )
            PanelDivider()
            SettingRow(
                title = "Keep screen on",
                subtitle = "Не гасить экран",
                checked = keepScreenOn,
                onCheckedChange = onKeepScreenOn,
            )
        }
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(52.dp).padding(bottom = 2.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = StartGreen, contentColor = Color.White),
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(6.dp))
            Text("Начать навигацию", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(bottomPadding + 10.dp))
    }
}

@Composable
private fun ActiveContent(
    route: HikingRoute,
    snapshot: TrackerSnapshot,
    wrongTurn: Boolean,
    hasFix: Boolean,
    onShare: () -> Unit,
    onPauseToggle: () -> Unit,
    onFinish: () -> Unit,
    onClose: () -> Unit,
    bottomPadding: androidx.compose.ui.unit.Dp,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    route.name,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    when {
                        snapshot.autoPaused -> "Авто-пауза"
                        snapshot.paused -> "Пауза"
                        snapshot.arrived -> "Вы на месте"
                        else -> "На маршруте"
                    },
                    color = if (snapshot.paused) Terracotta else PanelMuted,
                    fontSize = 11.sp,
                )
            }
            IconButton(onClick = onShare) {
                Icon(Icons.Default.Share, contentDescription = "Поделиться", tint = Color.White)
            }
            IconButton(onClick = onClose) {
                Icon(Icons.Default.Close, contentDescription = "Завершить", tint = Color.White)
            }
        }

        if (wrongTurn && snapshot.offRoute) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Danger.copy(alpha = 0.18f),
                border = BorderStroke(1.dp, Danger.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = Danger, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Вы отклонились от маршрута · ${formatDistance(snapshot.offRouteM)}",
                        color = Danger,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }
        }

        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCell("Время", formatClock(snapshot.elapsedMs), Modifier.weight(1f))
                StatCell("Дистанция", formatDistance(snapshot.distanceM), Modifier.weight(1f))
                StatCell("Набор", formatElevation(snapshot.ascentM.roundToInt()), Modifier.weight(1f))
            }
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCell("Осталось", formatDistance(snapshot.remainingM), Modifier.weight(1f))
                StatCell("Темп", formatPace(snapshot.paceMinPerKm), Modifier.weight(1f))
                StatCell("Скорость", formatSpeed(snapshot.speedKmh), Modifier.weight(1f))
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = {
                    if (route.totalM <= 0.0) 0f
                    else (snapshot.progressM / route.totalM).toFloat().coerceIn(0f, 1f)
                },
                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                color = StartGreen,
                trackColor = PanelSoft,
            )
            if (!hasFix) {
                Spacer(Modifier.height(6.dp))
                Text(
                    "Ждём сигнал GPS…",
                    color = PanelMuted,
                    fontSize = 11.sp,
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = onPauseToggle,
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
            ) {
                if (snapshot.paused) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                } else {
                    PauseGlyph(Color.White)
                }
                Spacer(Modifier.width(6.dp))
                Text(if (snapshot.paused) "Продолжить" else "Пауза", fontSize = 13.sp)
            }
            Button(
                onClick = onFinish,
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = StartGreen, contentColor = Color.White),
            ) {
                Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Финиш", fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(bottomPadding + 10.dp))
    }
}

@Composable
private fun PauseGlyph(color: Color) {
    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        Box(Modifier.width(3.dp).height(13.dp).background(color))
        Box(Modifier.width(3.dp).height(13.dp).background(color))
    }
}

@Composable
private fun RouteMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(label, color = PanelMuted, fontSize = 10.sp)
        Text(
            value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun SheetAction(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(PanelSoft)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(17.dp))
        Spacer(Modifier.height(2.dp))
        Text(label, color = PanelMuted, fontSize = 10.sp)
    }
}

@Composable
private fun StatsGrid(snapshot: TrackerSnapshot) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCell("Время", formatClock(snapshot.elapsedMs), Modifier.weight(1f))
            StatCell("Дистанция", formatDistance(snapshot.distanceM), Modifier.weight(1f))
            StatCell("Набор", formatElevation(snapshot.ascentM.roundToInt()), Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCell("Осталось", formatDistance(snapshot.remainingM), Modifier.weight(1f))
            StatCell("Темп", formatPace(snapshot.paceMinPerKm), Modifier.weight(1f))
            StatCell("Скорость", formatSpeed(snapshot.speedKmh), Modifier.weight(1f))
        }
    }
}

@Composable
private fun StatCell(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(PanelSoft)
            .padding(horizontal = 9.dp, vertical = 7.dp),
    ) {
        Text(label, color = PanelMuted, fontSize = 9.sp)
        Text(
            value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun ActivityRow(activity: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("Activity", color = Color.White, fontSize = 14.sp)
            Text(activity, color = PanelMuted, fontSize = 10.sp)
        }
        Text(activity, color = Color(0xFF7AD9A0), fontSize = 12.sp)
        Icon(
            Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = PanelMuted,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun SettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 14.sp)
            Text(subtitle, color = PanelMuted, fontSize = 10.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = StartGreen,
                checkedBorderColor = StartGreen,
                uncheckedThumbColor = PanelMuted,
                uncheckedTrackColor = PanelSoft,
                uncheckedBorderColor = PanelMuted.copy(alpha = 0.4f),
            ),
        )
    }
}

@Composable
private fun PanelDivider() {
    HorizontalDivider(color = Color.White.copy(alpha = 0.07f))
}

@Composable
private fun ElevationChart(route: HikingRoute, modifier: Modifier = Modifier) {
    val elevations = remember(route.id) { route.points.map { it.elevationM } }
    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            if (elevations.size < 2) return@Canvas
            val min = elevations.min().toFloat()
            val max = elevations.max().toFloat()
            val range = (max - min).coerceAtLeast(10f)
            val path = Path()
            elevations.forEachIndexed { index, elevation ->
                val x = size.width * index / (elevations.size - 1)
                val y = size.height - ((elevation - min) / range) * size.height
                if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            val fill = Path().apply {
                addPath(path)
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }
            drawPath(
                path = fill,
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF6FD39A).copy(alpha = 0.34f), Color.Transparent),
                ),
            )
            drawPath(
                path = path,
                color = Color(0xFF6FD39A),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
            )
            drawCircle(
                color = Color(0xFFB9F3CE),
                radius = 2.5.dp.toPx(),
                center = Offset(0f, size.height - ((elevations.first() - min) / range) * size.height),
            )
            drawCircle(
                color = Color(0xFFB9F3CE),
                radius = 2.5.dp.toPx(),
                center = Offset(size.width, size.height - ((elevations.last() - min) / range) * size.height),
            )
        }
    }
}

@Composable
private fun RouteDetailsDialog(route: HikingRoute, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(route.name) },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 430.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Text(route.description, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(12.dp))
                Text("Маршрут", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(4.dp))
                route.steps.forEach { step ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Text(
                            formatDistance(step.atM),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            modifier = Modifier.width(58.dp),
                        )
                        Text(step.instruction, style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "Набор: +${route.ascentM} м · Сброс: −${route.descentM} м",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Закрыть") }
        },
    )
}

@Composable
private fun ActivityDialog(selected: String, onSelect: (String) -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Activity") },
        text = {
            Column {
                listOf("Хайкинг", "Прогулка", "Велосипед").forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(option) }
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(
                            selected = selected == option,
                            onClick = { onSelect(option) },
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(option, style = MaterialTheme.typography.bodyLarge)
                            Text(
                                when (option) {
                                    "Велосипед" -> "Быстрее, для грунтовых дорог"
                                    "Прогулка" -> "Спокойный темп"
                                    else -> "Пеший поход, по умолчанию"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        },
    )
}

@Composable
private fun SummaryDialog(snapshot: TrackerSnapshot, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Маршрут завершён") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                SummaryRow("Время", formatClock(snapshot.elapsedMs))
                SummaryRow("Дистанция", formatDistance(snapshot.distanceM))
                SummaryRow("Набор высоты", formatElevation(snapshot.ascentM.roundToInt()))
                SummaryRow("Средний темп", formatPace(snapshot.paceMinPerKm))
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Готово") }
        },
    )
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Text(value, style = MaterialTheme.typography.titleSmall)
    }
}

@Composable
private fun rememberLocationUpdates(enabled: Boolean, onLocation: (Location) -> Unit) {
    val context = LocalContext.current
    val currentOnLocation by rememberUpdatedState(onLocation)
    DisposableEffect(enabled) {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        val listener = object : LocationListener {
            override fun onLocationChanged(newLocation: Location) {
                currentOnLocation(newLocation)
            }

            @Deprecated("Deprecated in Java")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) = Unit

            override fun onProviderEnabled(provider: String) = Unit

            override fun onProviderDisabled(provider: String) = Unit
        }
        if (enabled && manager != null &&
            context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            try {
                manager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    1_000L,
                    1f,
                    listener,
                    Looper.getMainLooper(),
                )
                manager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER,
                    2_000L,
                    5f,
                    listener,
                    Looper.getMainLooper(),
                )
            } catch (_: SecurityException) {
                // Permission was revoked between the check and the request.
            } catch (_: IllegalArgumentException) {
                // The provider is absent on this device.
            }
        }
        onDispose {
            try {
                manager?.removeUpdates(listener)
            } catch (_: IllegalArgumentException) {
                // The listener was never registered.
            }
        }
    }
}
