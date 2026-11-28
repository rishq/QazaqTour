package com.qazaqtour.app.feature.navigation

import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.saveable.rememberSaveable
import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import android.os.Looper
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.automirrored.filled.DirectionsBike
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.qazaqtour.app.core.ui.components.PermissionPermanentlyDeniedDialog
import com.qazaqtour.app.core.ui.components.PermissionRationaleDialog
import com.qazaqtour.app.core.ui.components.openAppSettings
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.ui.theme.LocalMapDarkTheme
import com.qazaqtour.app.core.ui.theme.MapStyles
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
import java.util.Locale
import kotlin.math.roundToInt

private val NavBlack = Color(0xFF111311)
private val NavGreen = Color(0xFF7BE05A)

@Composable
fun NavigationScreen(
    viewModel: NavigationViewModel,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    fun shouldShowRationale(permission: String): Boolean =
        context is Activity && ActivityCompat.shouldShowRequestPermissionRationale(context, permission)

    var showLocationRationale by remember { mutableStateOf(false) }
    var showPermanentlyDenied by remember { mutableStateOf(false) }
    val view = LocalView.current
    val snackbarHostState = remember { SnackbarHostState() }

    remember { MapLibre.getInstance(context) }
    val mapView = remember { MapView(context) }
    var mapLibreMap by remember { mutableStateOf<MapLibreMap?>(null) }
    var styleReady by remember { mutableStateOf(false) }
    var created by remember { mutableStateOf(false) }
    var destroyed by remember { mutableStateOf(false) }
    var reportNote by rememberSaveable { mutableStateOf("") }

    var hasLocationPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        )
    }
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val locationRequest = remember {
        LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 2_000L)
            .setMinUpdateDistanceMeters(2f)
            .build()
    }
    val locationCallback = remember {
        object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    viewModel.onLocation(
                        lat = location.latitude,
                        lon = location.longitude,
                        altitudeMeters = if (location.hasAltitude()) location.altitude else null,
                        speedMetersPerSecond = if (location.hasSpeed()) location.speed else -1f,
                        accuracyMeters = location.accuracy
                    )
                }
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        hasLocationPermission = granted
        if (!granted && !shouldShowRationale(Manifest.permission.ACCESS_FINE_LOCATION)) {
            showPermanentlyDenied = true
        }
    }

    LaunchedEffect(Unit) {
        if (!hasLocationPermission) {
            if (shouldShowRationale(Manifest.permission.ACCESS_FINE_LOCATION) ||
                shouldShowRationale(Manifest.permission.ACCESS_COARSE_LOCATION)
            ) {
                showLocationRationale = true
            } else {
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    DisposableEffect(hasLocationPermission) {
        if (hasLocationPermission) {
            try {
                fusedLocationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
                )
            } catch (_: SecurityException) {
                Unit
            }
        }
        onDispose {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
    }

    DisposableEffect(Unit) {
        view.keepScreenOn = true
        onDispose { view.keepScreenOn = false }
    }

    DisposableEffect(lifecycleOwner, mapView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> {
                    mapView.onResume()
                    hasLocationPermission =
                        ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                        ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                }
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

    BackHandler {
        when {
            state.showReportDialog -> viewModel.dismissReportDialog()
            state.showSummary -> onExit()
            else -> viewModel.finish()
        }
    }

    val routeGeoJson = remember(state.route) { buildNavRouteGeoJson(state.route) }
    val userGeoJson = remember(state.userLat, state.userLon) {
        buildNavPointGeoJson(state.userLat, state.userLon)
    }
    val destinationGeoJson = remember(state.route) {
        val route = state.route
        if (route == null) emptyCollection() else buildNavPointGeoJson(
            route.points.last().lat,
            route.points.last().lon
        )
    }

    val darkMap = LocalMapDarkTheme.current
    val navStyleUri = MapStyles.uri(dark = darkMap, online = false)

    LaunchedEffect(mapLibreMap, navStyleUri) {
        val map = mapLibreMap ?: return@LaunchedEffect
        map.uiSettings.isCompassEnabled = false
        map.uiSettings.isRotateGesturesEnabled = false
        map.uiSettings.isTiltGesturesEnabled = false
        styleReady = false
        map.setStyle(Style.Builder().fromUri(navStyleUri)) { style ->
            setupNavigationStyle(style, dark = darkMap)
            styleReady = true
        }
    }

    LaunchedEffect(styleReady, routeGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("nav-route-source")?.setGeoJson(routeGeoJson)
    }
    LaunchedEffect(styleReady, userGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("nav-user-source")?.setGeoJson(userGeoJson)
    }
    LaunchedEffect(styleReady, destinationGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("nav-dest-source")?.setGeoJson(destinationGeoJson)
    }

    LaunchedEffect(state.userLat, state.userLon, state.bearing, state.route) {
        val map = mapLibreMap ?: return@LaunchedEffect
        if (state.route == null) return@LaunchedEffect
        map.animateCamera(
            CameraUpdateFactory.newCameraPosition(
                CameraPosition.Builder()
                    .target(LatLng(state.userLat, state.userLon))
                    .zoom(16.5)
                    .bearing(state.bearing.toDouble())
                    .tilt(45.0)
                    .build()
            ),
            900
        )
    }

    LaunchedEffect(state.reportSent, state.reportError) {
        when {
            state.reportSent -> {
                snackbarHostState.showSnackbar(context.getString(R.string.navigation_report_sent))
                viewModel.clearReportStatus()
            }
            state.reportError -> {
                snackbarHostState.showSnackbar(context.getString(R.string.navigation_report_failed))
                viewModel.clearReportStatus()
            }
        }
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
                        map.cameraPosition = CameraPosition.Builder()
                            .target(LatLng(state.userLat, state.userLon))
                            .zoom(15.0)
                            .build()
                        mapLibreMap = map
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(14.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = NavBlack,
                contentColor = Color.White,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = travelModeIcon(state.route?.mode ?: TravelMode.WALK),
                        contentDescription = null,
                        tint = NavGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = state.destinationName,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.navigation_title),
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.55f)
                        )
                    }
                    IconButton(onClick = viewModel::finish) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.navigation_exit),
                            tint = Color.White
                        )
                    }
                }
            }
        }

        if (state.isLoading) {
            Surface(
                modifier = Modifier.align(Alignment.Center),
                shape = RoundedCornerShape(18.dp),
                color = NavBlack
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = NavGreen
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.navigation_loading),
                        color = Color.White,
                        fontSize = 13.sp
                    )
                }
            }
        }

        if (state.hasError) {
            Surface(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp),
                shape = RoundedCornerShape(20.dp),
                color = NavBlack,
                contentColor = Color.White
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = stringResource(R.string.navigation_route_error),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = onExit,
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                        ) {
                            Text(stringResource(R.string.common_back))
                        }
                        Button(
                            onClick = viewModel::retry,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NavGreen,
                                contentColor = NavBlack
                            )
                        ) {
                            Text(stringResource(R.string.common_retry))
                        }
                    }
                }
            }
        }

        if (!hasLocationPermission) {
            Surface(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp),
                shape = RoundedCornerShape(20.dp),
                color = NavBlack,
                contentColor = Color.White
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = stringResource(R.string.navigation_location_needed),
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            permissionLauncher.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NavGreen,
                            contentColor = NavBlack
                        )
                    ) {
                        Text(stringResource(R.string.navigation_allow_location))
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 84.dp)
        )

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            color = NavBlack,
            contentColor = Color.White,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp)
                    .padding(bottom = 12.dp)
                    .animateContentSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clickable { viewModel.togglePanel() },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.35f))
                    )
                }

                if (state.isPanelExpanded) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        NavMetric(
                            value = formatClock(state.elapsedSeconds),
                            label = stringResource(R.string.navigation_time),
                            modifier = Modifier.weight(1f)
                        )
                        NavMetric(
                            value = formatDistance(state.distanceTraveledMeters),
                            label = stringResource(R.string.navigation_distance),
                            modifier = Modifier.weight(1f)
                        )
                        NavMetric(
                            value = stringResource(
                                R.string.map_distance_m,
                                state.elevationGainMeters.roundToInt()
                            ),
                            label = stringResource(R.string.navigation_elevation_gain),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        NavMetric(
                            value = formatDistance(state.remainingMeters),
                            label = stringResource(R.string.navigation_remaining),
                            modifier = Modifier.weight(1f)
                        )
                        NavMetric(
                            value = if (state.averagePaceMinPerKm > 0.0) {
                                stringResource(
                                    R.string.navigation_pace_value,
                                    formatPace(state.averagePaceMinPerKm)
                                )
                            } else {
                                stringResource(R.string.map_distance_unknown)
                            },
                            label = stringResource(R.string.navigation_avg_pace),
                            modifier = Modifier.weight(1f)
                        )
                        NavMetric(
                            value = stringResource(
                                R.string.navigation_speed_value,
                                String.format(Locale.US, "%.1f", state.currentSpeedKmh)
                            ),
                            label = stringResource(R.string.navigation_speed),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    val elevations = state.route?.elevations.orEmpty()
                    if (elevations.size >= 2) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.navigation_elevation_profile),
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.55f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        ElevationChart(
                            elevations = elevations,
                            progress = state.progress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(72.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = viewModel::togglePause,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 46.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NavGreen,
                                contentColor = NavBlack
                            )
                        ) {
                            Icon(
                                imageVector = if (state.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(
                                    if (state.isPaused) R.string.navigation_resume else R.string.navigation_pause
                                ),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                        OutlinedButton(
                            onClick = viewModel::finish,
                            modifier = Modifier.heightIn(min = 46.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                        ) {
                            Text(stringResource(R.string.navigation_finish), fontSize = 13.sp)
                        }
                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable { viewModel.openReportDialog() },
                            shape = CircleShape,
                            color = Color.Transparent,
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Flag,
                                    contentDescription = stringResource(R.string.navigation_report),
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.togglePanel() }
                            .padding(bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = formatClock(state.elapsedSeconds),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = formatDistance(state.remainingMeters),
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(
                            imageVector = Icons.Default.ExpandMore,
                            contentDescription = stringResource(R.string.navigation_expand),
                            tint = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }

    if (state.showReportDialog) {
        AlertDialog(
            onDismissRequest = viewModel::dismissReportDialog,
            title = { Text(stringResource(R.string.navigation_report_title)) },
            text = {
                OutlinedTextField(
                    value = reportNote,
                    onValueChange = { reportNote = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    placeholder = { Text(stringResource(R.string.navigation_report_hint)) }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.reportProblem(reportNote.trim()) },
                    enabled = reportNote.isNotBlank()
                ) {
                    Text(stringResource(R.string.navigation_report_send))
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissReportDialog) {
                    Text(stringResource(R.string.common_cancel))
                }
            }
        )
    }

    if (state.showSummary) {
        AlertDialog(
            onDismissRequest = onExit,
            title = { Text(stringResource(R.string.navigation_finish_title)) },
            text = {
                Column {
                    SummaryRow(
                        label = stringResource(R.string.navigation_summary_time),
                        value = formatClock(state.elapsedSeconds)
                    )
                    SummaryRow(
                        label = stringResource(R.string.navigation_summary_distance),
                        value = formatDistance(state.distanceTraveledMeters)
                    )
                    SummaryRow(
                        label = stringResource(R.string.navigation_summary_elevation),
                        value = stringResource(
                            R.string.map_distance_m,
                            state.elevationGainMeters.roundToInt()
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onExit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NavGreen,
                        contentColor = NavBlack
                    )
                ) {
                    Text(stringResource(R.string.navigation_finish_done))
                }
            }
        )
    }

    if (showLocationRationale) {
        PermissionRationaleDialog(
            message = stringResource(R.string.map_location_permission),
            onDismiss = { showLocationRationale = false },
            onContinue = {
                showLocationRationale = false
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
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

@Composable
private fun NavMetric(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = Color.White.copy(alpha = 0.55f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp)
        Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ElevationChart(
    elevations: List<Double>,
    progress: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        if (elevations.size < 2) return@Canvas
        val min = elevations.min()
        val max = elevations.max()
        val range = (max - min).coerceAtLeast(1.0)
        val verticalPadding = 4.dp.toPx()
        val usableHeight = (size.height - verticalPadding * 2).coerceAtLeast(1f)
        val stepX = size.width / (elevations.size - 1)

        fun yFor(value: Double): Float =
            (size.height - verticalPadding - ((value - min) / range * usableHeight)).toFloat()

        val line = Path()
        elevations.forEachIndexed { index, value ->
            val x = index * stepX
            val y = yFor(value)
            if (index == 0) line.moveTo(x, y) else line.lineTo(x, y)
        }
        val fill = Path().apply {
            addPath(line)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(
            path = fill,
            brush = Brush.verticalGradient(
                listOf(NavGreen.copy(alpha = 0.32f), Color.Transparent)
            )
        )
        drawPath(
            path = line,
            color = NavGreen,
            style = Stroke(
                width = 2.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
        val index = (progress * (elevations.size - 1)).roundToInt()
            .coerceIn(0, elevations.size - 1)
        val point = Offset(index * stepX, yFor(elevations[index]))
        drawCircle(NavGreen, radius = 4.dp.toPx(), center = point)
        drawCircle(Color.White, radius = 1.8.dp.toPx(), center = point)
    }
}

private fun setupNavigationStyle(style: Style, dark: Boolean = false) {
    style.addSource(GeoJsonSource("nav-route-source", emptyCollection()))
    style.addLayer(
        LineLayer("nav-route-casing", "nav-route-source").withProperties(
            PropertyFactory.lineColor(
                AndroidColor.parseColor(if (dark) "#E6E4DC" else "#111311")
            ),
            PropertyFactory.lineOpacity(0.28f),
            PropertyFactory.lineWidth(12f),
            PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
            PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
        )
    )
    style.addLayer(
        LineLayer("nav-route-line", "nav-route-source").withProperties(
            PropertyFactory.lineColor(AndroidColor.parseColor("#7BE05A")),
            PropertyFactory.lineWidth(7f),
            PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
            PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
        )
    )
    style.addSource(GeoJsonSource("nav-user-source", emptyCollection()))
    style.addLayer(
        CircleLayer("nav-user-halo", "nav-user-source").withProperties(
            PropertyFactory.circleRadius(18f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#7BE05A")),
            PropertyFactory.circleOpacity(0.2f)
        )
    )
    style.addLayer(
        CircleLayer("nav-user-dot", "nav-user-source").withProperties(
            PropertyFactory.circleRadius(7f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#0A84FF")),
            PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
            PropertyFactory.circleStrokeWidth(2.5f)
        )
    )
    style.addSource(GeoJsonSource("nav-dest-source", emptyCollection()))
    style.addLayer(
        CircleLayer("nav-dest-outer", "nav-dest-source").withProperties(
            PropertyFactory.circleRadius(10f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#111311")),
            PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
            PropertyFactory.circleStrokeWidth(2f)
        )
    )
    style.addLayer(
        CircleLayer("nav-dest-inner", "nav-dest-source").withProperties(
            PropertyFactory.circleRadius(5f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#7BE05A"))
        )
    )
}

private fun buildNavRouteGeoJson(route: RoutePlan?): String {
    if (route == null || route.points.size < 2) return emptyCollection()
    val coordinates = JSONArray()
    route.points.forEach { point ->
        coordinates.put(JSONArray().put(point.lon).put(point.lat))
    }
    val feature = JSONObject()
        .put("type", "Feature")
        .put("properties", JSONObject())
        .put(
            "geometry",
            JSONObject().put("type", "LineString").put("coordinates", coordinates)
        )
    return JSONObject()
        .put("type", "FeatureCollection")
        .put("features", JSONArray().put(feature))
        .toString()
}

private fun buildNavPointGeoJson(lat: Double, lon: Double): String {
    val feature = JSONObject()
        .put("type", "Feature")
        .put("properties", JSONObject())
        .put(
            "geometry",
            JSONObject()
                .put("type", "Point")
                .put("coordinates", JSONArray().put(lon).put(lat))
        )
    return JSONObject()
        .put("type", "FeatureCollection")
        .put("features", JSONArray().put(feature))
        .toString()
}

private fun emptyCollection(): String =
    """{"type":"FeatureCollection","features":[]}"""

private fun travelModeIcon(mode: TravelMode): ImageVector = when (mode) {
    TravelMode.CAR -> Icons.Default.DirectionsCar
    TravelMode.WALK -> Icons.AutoMirrored.Filled.DirectionsWalk
    TravelMode.BIKE -> Icons.AutoMirrored.Filled.DirectionsBike
}

private fun formatClock(totalSeconds: Long): String {
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) {
        String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

@Composable
private fun formatDistance(meters: Double): String {
    return if (meters < 1000.0) {
        stringResource(R.string.map_distance_m, meters.roundToInt())
    } else {
        stringResource(
            R.string.map_distance_km,
            String.format(Locale.getDefault(), "%.1f", meters / 1000.0)
        )
    }
}

private fun formatPace(minutesPerKm: Double): String {
    val totalSeconds = (minutesPerKm * 60.0).roundToInt().coerceAtLeast(1)
    return String.format(Locale.US, "%d:%02d", totalSeconds / 60, totalSeconds % 60)
}
