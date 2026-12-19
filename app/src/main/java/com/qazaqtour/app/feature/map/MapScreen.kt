package com.qazaqtour.app.feature.map

import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color as AndroidColor
import android.graphics.Paint
import android.graphics.PointF
import android.os.Looper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Attractions
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.automirrored.filled.DirectionsBike
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Water
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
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
import coil.compose.AsyncImage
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
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.geometry.LatLngBounds
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.expressions.Expression
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.HillshadeLayer
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.Property
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.layers.SymbolLayer
import org.maplibre.android.style.sources.GeoJsonOptions
import org.maplibre.android.style.sources.GeoJsonSource
import org.maplibre.android.style.sources.RasterDemSource
import java.util.Locale
import kotlin.math.roundToInt

private val MapBlack = Color(0xFF111311)
private val MapGreen = Color(0xFF93D4AE)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    viewModel: MapViewModel,
    onOpenTrail: (String) -> Unit,
    onStartNavigation: (
        startLat: Double,
        startLon: Double,
        destinationLat: Double,
        destinationLon: Double,
        mode: TravelMode,
        name: String
    ) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    fun shouldShowRationale(permission: String): Boolean =
        context is Activity && ActivityCompat.shouldShowRequestPermissionRationale(context, permission)

    var showLocationRationale by remember { mutableStateOf(false) }
    var showPermanentlyDenied by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val keyboardController = LocalSoftwareKeyboardController.current

    remember { MapLibre.getInstance(context) }
    val mapView = remember { MapView(context) }
    var mapLibreMap by remember { mutableStateOf<MapLibreMap?>(null) }
    var styleReady by remember { mutableStateOf(false) }
    var showLayers by rememberSaveable { mutableStateOf(false) }
    var created by remember { mutableStateOf(false) }
    var destroyed by remember { mutableStateOf(false) }

    var hasLocationPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        )
    }
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val locationRequest = remember {
        LocationRequest.Builder(Priority.PRIORITY_BALANCED_POWER_ACCURACY, 5_000L)
            .setMinUpdateDistanceMeters(10f)
            .build()
    }
    val locationCallback = remember {
        object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    viewModel.setUserLocation(location.latitude, location.longitude)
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
        if (granted) {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) {
                        viewModel.setUserLocation(location.latitude, location.longitude)
                        mapLibreMap?.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(location.latitude, location.longitude),
                                15.0
                            ),
                            800
                        )
                    }
                }
            } catch (_: SecurityException) {
                Unit
            }
        } else {
            scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
            if (!shouldShowRationale(Manifest.permission.ACCESS_FINE_LOCATION)) {
                showPermanentlyDenied = true
            }
        }
    }

    val locateMe: () -> Unit = {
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
        } else {
            try {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) {
                        viewModel.setUserLocation(location.latitude, location.longitude)
                        mapLibreMap?.animateCamera(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(location.latitude, location.longitude),
                                15.0
                            ),
                            800
                        )
                    } else {
                        scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
                    }
                }
            } catch (_: SecurityException) {
                scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.location_unavailable)) }
            }
        }
    }

    androidx.lifecycle.compose.LifecycleStartEffect(hasLocationPermission) {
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
        onStopOrDispose {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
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

    val selectedId = state.selectedPlace?.id ?: state.routeDestination?.id
    val poisGeoJson = remember(state.places, selectedId) { buildPlacesGeoJson(state.places, selectedId) }
    val routeGeoJson = remember(state.route) { buildRouteGeoJson(state.route) }
    val userGeoJson = remember(state.userLat, state.userLon) {
        buildUserGeoJson(state.userLat, state.userLon)
    }
    val darkMap = LocalMapDarkTheme.current
    val styleUri = MapStyles.uri(dark = darkMap, online = state.isOnlineStyle)
    val styleKey = "$styleUri|${state.isTerrainEnabled}"

    DisposableEffect(mapLibreMap) {
        val map = mapLibreMap ?: return@DisposableEffect onDispose { }
        map.uiSettings.isCompassEnabled = false
        val idleListener = MapLibreMap.OnCameraIdleListener {
            val bounds = map.projection.visibleRegion.latLngBounds
            viewModel.onViewportChanged(
                Viewport(
                    north = bounds.latitudeNorth,
                    south = bounds.latitudeSouth,
                    east = bounds.longitudeEast,
                    west = bounds.longitudeWest,
                    zoom = map.cameraPosition.zoom
                )
            )
        }
        val clickListener = MapLibreMap.OnMapClickListener { latLng ->
            val point = map.projection.toScreenLocation(latLng)
            val features = map.queryRenderedFeatures(
                PointF(point.x, point.y),
                "poi-symbol",
                "poi-symbol-selected",
                "poi-cluster"
            )
            val feature = features.firstOrNull()
            if (feature == null) {
                viewModel.clearSelection()
                false
            } else {
                if (feature.hasProperty("point_count")) {
                    map.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(latLng, map.cameraPosition.zoom + 2.0),
                        500
                    )
                } else {
                    feature.getStringProperty("id")?.let(viewModel::selectPlace)
                }
                true
            }
        }
        map.addOnCameraIdleListener(idleListener)
        map.addOnMapClickListener(clickListener)
        onDispose {
            map.removeOnCameraIdleListener(idleListener)
            map.removeOnMapClickListener(clickListener)
        }
    }

    LaunchedEffect(mapLibreMap, styleKey) {
        val map = mapLibreMap ?: return@LaunchedEffect
        styleReady = false
        map.setStyle(Style.Builder().fromUri(styleUri)) { style ->
            setupMapStyle(style, state.isTerrainEnabled, online = state.isOnlineStyle, dark = darkMap)
            styleReady = true
        }
    }

    LaunchedEffect(styleReady, poisGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("pois-source")?.setGeoJson(poisGeoJson)
    }
    LaunchedEffect(styleReady, routeGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("route-source")?.setGeoJson(routeGeoJson)
    }
    LaunchedEffect(styleReady, userGeoJson) {
        if (!styleReady) return@LaunchedEffect
        mapLibreMap?.style?.getSourceAs<GeoJsonSource>("user-source")?.setGeoJson(userGeoJson)
    }

    LaunchedEffect(state.cameraTarget) {
        val target = state.cameraTarget ?: return@LaunchedEffect
        mapLibreMap?.animateCamera(
            CameraUpdateFactory.newLatLngZoom(LatLng(target.latitude, target.longitude), target.zoom),
            800
        )
    }

    LaunchedEffect(state.selectedPlace) {
        val place = state.selectedPlace ?: return@LaunchedEffect
        val map = mapLibreMap ?: return@LaunchedEffect
        val bounds = map.projection.visibleRegion.latLngBounds
        val offset = (bounds.latitudeNorth - bounds.latitudeSouth) * 0.18
        val targetZoom = if (map.cameraPosition.zoom < 12.0) 13.0 else map.cameraPosition.zoom
        map.animateCamera(
            CameraUpdateFactory.newLatLngZoom(
                LatLng(place.latitude - offset, place.longitude),
                targetZoom
            ),
            500
        )
    }

    LaunchedEffect(state.route) {
        val route = state.route ?: return@LaunchedEffect
        val map = mapLibreMap ?: return@LaunchedEffect
        if (route.points.size < 2) return@LaunchedEffect
        val builder = LatLngBounds.Builder()
        route.points.forEachIndexed { index, point ->
            if (index % 5 == 0) builder.include(LatLng(point.lat, point.lon))
        }
        builder.include(LatLng(route.points.last().lat, route.points.last().lon))
        runCatching {
            map.animateCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 120), 900)
        }
    }

    val barPadding = LocalBottomBarPadding.current
    val barPaddingPx = with(LocalDensity.current) { barPadding.roundToPx() }
    LaunchedEffect(mapLibreMap, barPaddingPx) {
        mapLibreMap?.uiSettings?.apply {
            setLogoMargins(logoMarginLeft, logoMarginTop, logoMarginRight, barPaddingPx)
            setAttributionMargins(attributionMarginLeft, attributionMarginTop, attributionMarginRight, barPaddingPx)
        }
    }
    val controlsBottomPadding by animateDpAsState(
        targetValue = barPadding + if (state.routeDestination != null) 270.dp else 16.dp,
        label = "mapControlsPadding"
    )

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            factory = {
                mapView.apply {
                    if (!created) {
                        onCreate(null)
                        created = true
                    }
                    getMapAsync { map ->
                        val initialLat = state.userLat ?: state.cameraTarget?.latitude ?: 43.1333
                        val initialLon = state.userLon ?: state.cameraTarget?.longitude ?: 76.9455
                        map.cameraPosition = CameraPosition.Builder()
                            .target(LatLng(initialLat, initialLon))
                            .zoom(if (state.userLat != null) 13.0 else 11.5)
                            .build()
                        mapLibreMap = map
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier.heightIn(min = 48.dp).padding(start = 16.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    BasicTextField(
                        value = state.searchQuery,
                        onValueChange = viewModel::onSearchQueryChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium
                        ),
                        cursorBrush = SolidColor(MountainGreenPrimary),
                        modifier = Modifier.weight(1f),
                        decorationBox = { innerTextField ->
                            Box {
                                if (state.searchQuery.isEmpty()) {
                                    Text(
                                        text = stringResource(R.string.map_search_hint),
                                        fontSize = 14.sp,
                                        color = TextMuted
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                    if (state.isSearching) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = MountainGreenPrimary
                        )
                    } else if (state.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = viewModel::clearSearch,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.map_search_clear),
                                tint = TextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = state.searchResults.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 6.dp
                ) {
                    Column {
                        state.searchResults.take(5).forEach { result ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.selectSearchResult(result)
                                        keyboardController?.hide()
                                    }
                                    .heightIn(min = 48.dp)
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    tint = TextMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = result.name,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = result.subtitle,
                                        fontSize = 11.sp,
                                        color = TextMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CategoryChip(
                        label = stringResource(R.string.map_cat_all),
                        selected = state.category == null,
                        onClick = { viewModel.setCategory(null) }
                    )
                    PlaceCategory.entries.forEach { category ->
                        CategoryChip(
                            label = stringResource(category.labelRes),
                            selected = state.category == category,
                            onClick = { viewModel.setCategory(category) }
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                MapControlButton(
                    icon = Icons.Default.Layers,
                    contentDescription = stringResource(R.string.map_layers_title),
                    onClick = { showLayers = !showLayers }
                )
            }

            AnimatedVisibility(visible = showLayers) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Surface(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .width(220.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        shadowElevation = 6.dp
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                            LayerRow(
                                title = stringResource(R.string.map_layers_online),
                                checked = state.isOnlineStyle,
                                onCheckedChange = { viewModel.toggleMapStyle() }
                            )
                            LayerRow(
                                title = stringResource(R.string.map_layers_terrain),
                                checked = state.isTerrainEnabled,
                                onCheckedChange = { viewModel.toggleTerrain() }
                            )
                        }
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 14.dp)
                .offset { IntOffset(0, -controlsBottomPadding.roundToPx()) },
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // The route card leaves no room for these on small screens.
            if (state.routeDestination == null) {
            MapControlButton(
                icon = Icons.Default.Add,
                contentDescription = stringResource(R.string.map_zoom_in),
                onClick = { mapLibreMap?.animateCamera(CameraUpdateFactory.zoomIn(), 300) }
            )
            MapControlButton(
                icon = Icons.Default.Remove,
                contentDescription = stringResource(R.string.map_zoom_out),
                onClick = { mapLibreMap?.animateCamera(CameraUpdateFactory.zoomOut(), 300) }
            )
            MapControlButton(
                icon = Icons.Default.Explore,
                contentDescription = stringResource(R.string.map_compass),
                onClick = { mapLibreMap?.animateCamera(CameraUpdateFactory.bearingTo(0.0), 400) }
            )
            }
            MapControlButton(
                icon = Icons.Default.MyLocation,
                contentDescription = stringResource(R.string.map_locate),
                onClick = locateMe,
                highlighted = hasLocationPermission
            )
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset { IntOffset(0, -controlsBottomPadding.roundToPx()) }
        )

        val destination = state.routeDestination
        if (destination != null) {
            RoutePreviewCard(
                state = state,
                destination = destination,
                onModeChange = viewModel::setRouteMode,
                onCancel = viewModel::cancelRoute,
                onRetry = viewModel::retryRoute,
                onStart = {
                    val route = state.route
                    val startLat = state.userLat
                    val startLon = state.userLon
                    if (route != null && startLat != null && startLon != null) {
                        onStartNavigation(
                            startLat,
                            startLon,
                            destination.latitude,
                            destination.longitude,
                            route.mode,
                            destination.name
                        )
                    }
                },
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = barPadding)
            )
        }

        val selectedPlace = state.selectedPlace
        val haptics = LocalHapticFeedback.current
        LaunchedEffect(selectedPlace?.id) {
            if (selectedPlace != null) haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        }
        if (selectedPlace != null) {
            ModalBottomSheet(
                onDismissRequest = viewModel::clearSelection,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = MaterialTheme.colorScheme.surface,
                dragHandle = { BottomSheetDefaults.DragHandle() }
            ) {
                PlaceSheetContent(
                    place = selectedPlace,
                    userLat = state.userLat,
                    userLon = state.userLon,
                    onOpenTrail = onOpenTrail,
                    onStartRoute = { viewModel.startRoutePreview(selectedPlace) }
                )
            }
        }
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
private fun PlaceSheetContent(
    place: MapPlace,
    userLat: Double?,
    userLon: Double?,
    onOpenTrail: (String) -> Unit,
    onStartRoute: () -> Unit
) {
    var expanded by rememberSaveable(place.id) { mutableStateOf(false) }
    val distanceMeters = remember(userLat, userLon, place.latitude, place.longitude) {
        if (userLat != null && userLon != null) {
            haversineMeters(userLat, userLon, place.latitude, place.longitude)
        } else {
            null
        }
    }
    val travelSeconds = distanceMeters?.let { it / 1000.0 * 60.0 + 300.0 }

    val lift = remember(place.id) { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val threshold = with(LocalDensity.current) { 64.dp.toPx() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .pointerInput(place.id) {
                val trailId = place.trailId ?: return@pointerInput
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                    val velocity = VelocityTracker()
                    var delta = Offset.Zero
                    var change = down
                    while (change.pressed) {
                        change = awaitPointerEvent(PointerEventPass.Initial).changes
                            .firstOrNull { it.id == down.id } ?: break
                        velocity.addPosition(change.uptimeMillis, change.position)
                        delta += change.positionChange()
                        // Rubber band: the sheet is already fully expanded.
                        val target = (delta.y * 0.25f).coerceAtMost(0f)
                        scope.launch { lift.snapTo(target) }
                    }
                    val vertical = delta.y < 0 && -delta.y > kotlin.math.abs(delta.x)
                    val flung = velocity.calculateVelocity().y < -1500f && -delta.y > viewConfiguration.touchSlop
                    if (vertical && (-delta.y > threshold || flung)) onOpenTrail(trailId)
                    scope.launch { lift.animateTo(0f, spring()) }
                }
            }
            .graphicsLayer { translationY = lift.value }
            .padding(bottom = 28.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFFE8ECE5))
        ) {
            if (!place.imageUrl.isNullOrBlank()) {
                AsyncImage(
                    model = place.imageUrl,
                    contentDescription = place.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF2A3A2A), Color(0xFF111311))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIcon(place.category),
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.size(56.dp)
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.94f)
            ) {
                Text(
                    text = stringResource(place.category.labelRes),
                    color = MapBlack,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }

            if (!place.ratingText.isNullOrBlank()) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(50),
                    color = MapBlack.copy(alpha = 0.88f)
                ) {
                    Text(
                        text = place.ratingText,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
            Text(
                text = place.name,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 27.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            if (place.description.isNotBlank()) {
                Text(
                    text = place.description,
                    fontSize = 14.sp,
                    color = TextMuted,
                    maxLines = if (expanded) 30 else 3,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )
            } else {
                Text(
                    text = stringResource(R.string.map_osm_source),
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(
                        R.string.map_place_coordinates,
                        String.format(Locale.US, "%.5f", place.latitude),
                        String.format(Locale.US, "%.5f", place.longitude)
                    ),
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(28.dp)) {
                SheetMetric(
                    icon = Icons.Default.NearMe,
                    value = distanceMeters?.let { formatDistanceMeters(it) }
                        ?: stringResource(R.string.map_distance_unknown),
                    label = stringResource(R.string.map_distance_from_you)
                )
                SheetMetric(
                    icon = Icons.Default.Schedule,
                    value = travelSeconds?.let { formatDuration(it) }
                        ?: stringResource(R.string.map_distance_unknown),
                    label = stringResource(R.string.map_estimated_time)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = {
                        if (place.trailId != null) onOpenTrail(place.trailId) else expanded = !expanded
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (place.trailId != null) {
                            stringResource(R.string.map_details)
                        } else if (expanded) {
                            stringResource(R.string.common_less)
                        } else {
                            stringResource(R.string.map_details)
                        },
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Button(
                    onClick = onStartRoute,
                    modifier = Modifier
                        .weight(1.35f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.NearMe,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.map_start_route),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun SheetMetric(
    icon: ImageVector,
    value: String,
    label: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MountainGreenPrimary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = value,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun RoutePreviewCard(
    state: MapUiState,
    destination: MapPlace,
    onModeChange: (TravelMode) -> Unit,
    onCancel: () -> Unit,
    onRetry: () -> Unit,
    onStart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(26.dp),
        color = MapBlack,
        contentColor = Color.White,
        shadowElevation = 12.dp
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = destination.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stringResource(R.string.map_route_to),
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
                IconButton(onClick = onCancel) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.common_close),
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TravelMode.entries.forEach { mode ->
                    TravelModeChip(
                        mode = mode,
                        selected = state.routeMode == mode,
                        onClick = { onModeChange(mode) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            when {
                state.isRouteLoading -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MapGreen
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = stringResource(R.string.map_route_building),
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }

                state.route != null -> {
                    Row(horizontalArrangement = Arrangement.spacedBy(28.dp)) {
                        Column {
                            Text(
                                text = formatDistanceMeters(state.route.distanceMeters),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = stringResource(R.string.map_route_distance),
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        }
                        Column {
                            Text(
                                text = formatDuration(state.route.durationSeconds),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = stringResource(R.string.map_route_time),
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        }
                    }
                }

                state.routeError == RouteError.FAILED -> {
                    Text(
                        text = stringResource(R.string.map_route_failed),
                        fontSize = 13.sp,
                        color = Color(0xFFFF8A80)
                    )
                }

                state.routeError == RouteError.NO_LOCATION -> {
                    Text(
                        text = stringResource(R.string.map_route_no_location),
                        fontSize = 13.sp,
                        color = Color(0xFFFFD180)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.heightIn(min = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color.White.copy(alpha = 0.3f)
                    )
                ) {
                    Text(stringResource(R.string.common_cancel), fontSize = 13.sp)
                }
                if (state.routeError == RouteError.FAILED) {
                    OutlinedButton(
                        onClick = onRetry,
                        modifier = Modifier.heightIn(min = 48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            Color.White.copy(alpha = 0.3f)
                        )
                    ) {
                        Text(stringResource(R.string.common_retry), fontSize = 13.sp)
                    }
                }
                Button(
                    onClick = onStart,
                    enabled = state.route != null,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MapGreen,
                        contentColor = MapBlack,
                        disabledContainerColor = Color.White.copy(alpha = 0.12f),
                        disabledContentColor = Color.White.copy(alpha = 0.4f)
                    )
                ) {
                    Text(
                        text = stringResource(R.string.map_route_start),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun TravelModeChip(
    mode: TravelMode,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) Color.White else Color.White.copy(alpha = 0.12f),
        contentColor = if (selected) MapBlack else Color.White
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(travelModeIcon(mode), contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = stringResource(mode.labelRes),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun CategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val haptics = LocalHapticFeedback.current
    FilterChip(
        selected = selected,
        onClick = {
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onClick()
        },
        label = { Text(label, maxLines = 1) },
        shape = RoundedCornerShape(50),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = MaterialTheme.colorScheme.surface,
            labelColor = MaterialTheme.colorScheme.onSurface,
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
        ),
        elevation = FilterChipDefaults.filterChipElevation(elevation = 2.dp),
        border = null
    )
}

@Composable
private fun MapControlButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    highlighted: Boolean = false
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.size(48.dp),
        shape = CircleShape,
        color = if (highlighted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        contentColor = if (highlighted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
        shadowElevation = 4.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun LayerRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = MountainGreenPrimary
            )
        )
    }
}

private fun categoryIcon(category: PlaceCategory): ImageVector = when (category) {
    PlaceCategory.ATTRACTION -> Icons.Default.Attractions
    PlaceCategory.MOUNTAIN -> Icons.Default.Landscape
    PlaceCategory.LAKE -> Icons.Default.Water
    PlaceCategory.PARK -> Icons.Default.Park
    PlaceCategory.HISTORY -> Icons.Default.AccountBalance
}

private fun travelModeIcon(mode: TravelMode): ImageVector = when (mode) {
    TravelMode.CAR -> Icons.Default.DirectionsCar
    TravelMode.WALK -> Icons.AutoMirrored.Filled.DirectionsWalk
    TravelMode.BIKE -> Icons.AutoMirrored.Filled.DirectionsBike
}

@Composable
private fun formatDistanceMeters(meters: Double): String {
    return if (meters < 1000.0) {
        stringResource(R.string.map_distance_m, meters.roundToInt())
    } else {
        stringResource(
            R.string.map_distance_km,
            String.format(Locale.getDefault(), "%.1f", meters / 1000.0)
        )
    }
}

@Composable
private fun formatDuration(seconds: Double): String {
    val totalMinutes = (seconds / 60.0).roundToInt().coerceAtLeast(1)
    return if (totalMinutes < 60) {
        stringResource(R.string.map_duration_min, totalMinutes)
    } else {
        stringResource(R.string.map_duration_hm, totalMinutes / 60, totalMinutes % 60)
    }
}

private fun haversineMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val earthRadius = 6_371_000.0
    val dLat = Math.toRadians(lat2 - lat1)
    val dLon = Math.toRadians(lon2 - lon1)
    val a = kotlin.math.sin(dLat / 2) * kotlin.math.sin(dLat / 2) +
        kotlin.math.cos(Math.toRadians(lat1)) * kotlin.math.cos(Math.toRadians(lat2)) *
        kotlin.math.sin(dLon / 2) * kotlin.math.sin(dLon / 2)
    return earthRadius * 2 * kotlin.math.atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
}

private fun setupMapStyle(
    style: Style,
    terrainEnabled: Boolean,
    online: Boolean,
    dark: Boolean = false
) {
    if (terrainEnabled && style.getSource("terrain-dem") == null) {
        runCatching {
            style.addSource(
                RasterDemSource(
                    "terrain-dem",
                    "https://demotiles.maplibre.org/terrain-tiles/tiles.json"
                )
            )
            val hillshade = HillshadeLayer("hillshade", "terrain-dem").withProperties(
                PropertyFactory.hillshadeExaggeration(0.35f),
                PropertyFactory.hillshadeShadowColor(AndroidColor.parseColor("#8FA08D")),
                PropertyFactory.hillshadeHighlightColor(AndroidColor.parseColor("#FFFFFF")),
                PropertyFactory.hillshadeAccentColor(AndroidColor.parseColor("#B9C7B2"))
            )
            if (style.getLayer("water") != null) {
                style.addLayerBelow(hillshade, "water")
            } else {
                style.addLayer(hillshade)
            }
        }
    }

    style.addSource(GeoJsonSource("route-source", emptyFeatureCollection()))
    style.addLayer(
        LineLayer("route-casing", "route-source").withProperties(
            PropertyFactory.lineColor(AndroidColor.WHITE),
            PropertyFactory.lineWidth(9f),
            PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
            PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
        )
    )
    style.addLayer(
        LineLayer("route-line", "route-source").withProperties(
            PropertyFactory.lineColor(
                AndroidColor.parseColor(if (dark) "#7BE05A" else "#1B5E20")
            ),
            PropertyFactory.lineWidth(5.5f),
            PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
            PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
        )
    )

    style.addSource(GeoJsonSource("user-source", emptyFeatureCollection()))
    style.addLayer(
        CircleLayer("user-halo", "user-source").withProperties(
            PropertyFactory.circleRadius(16f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#1B5E20")),
            PropertyFactory.circleOpacity(0.18f)
        )
    )
    style.addLayer(
        CircleLayer("user-dot", "user-source").withProperties(
            PropertyFactory.circleRadius(6.5f),
            PropertyFactory.circleColor(AndroidColor.parseColor("#0A84FF")),
            PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
            PropertyFactory.circleStrokeWidth(2.5f)
        )
    )

    style.addImage("poi-marker", createMarkerBitmap(selected = false))
    style.addImage("poi-marker-selected", createMarkerBitmap(selected = true))
    style.addSource(
        GeoJsonSource(
            "pois-source",
            emptyFeatureCollection(),
            GeoJsonOptions()
                .withCluster(true)
                .withClusterRadius(50)
                .withClusterMaxZoom(14)
        )
    )
    style.addLayer(
        CircleLayer("poi-cluster", "pois-source")
            .withFilter(Expression.has("point_count"))
            .withProperties(
                PropertyFactory.circleColor(AndroidColor.BLACK),
                PropertyFactory.circleRadius(
                    Expression.interpolate(
                        Expression.linear(),
                        Expression.get("point_count"),
                        Expression.stop(2, 15f),
                        Expression.stop(50, 21f),
                        Expression.stop(200, 28f)
                    )
                ),
                PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
                PropertyFactory.circleStrokeWidth(2.5f)
            )
    )
    style.addLayer(
        SymbolLayer("poi-cluster-count", "pois-source")
            .withFilter(Expression.has("point_count"))
            .withProperties(
                PropertyFactory.textField("{point_count}"),
                PropertyFactory.textFont(
                    arrayOf(if (online) "Noto Sans Bold" else "NotoSansBold")
                ),
                PropertyFactory.textSize(12f),
                PropertyFactory.textColor(AndroidColor.WHITE),
                PropertyFactory.textAllowOverlap(true),
                PropertyFactory.textIgnorePlacement(true)
            )
    )
    style.addLayer(
        SymbolLayer("poi-symbol", "pois-source")
            .withFilter(
                Expression.all(
                    Expression.not(Expression.has("point_count")),
                    Expression.neq(Expression.get("selected"), true)
                )
            )
            .withProperties(
                PropertyFactory.iconImage("poi-marker"),
                PropertyFactory.iconAllowOverlap(true),
                PropertyFactory.iconIgnorePlacement(true),
                PropertyFactory.iconAnchor(Property.ICON_ANCHOR_CENTER),
                PropertyFactory.iconSize(
                    Expression.interpolate(
                        Expression.linear(),
                        Expression.zoom(),
                        Expression.stop(6, 0.3f),
                        Expression.stop(12, 0.42f),
                        Expression.stop(16, 0.55f)
                    )
                )
            )
    )
    style.addLayer(
        SymbolLayer("poi-symbol-selected", "pois-source")
            .withFilter(
                Expression.all(
                    Expression.not(Expression.has("point_count")),
                    Expression.eq(Expression.get("selected"), true)
                )
            )
            .withProperties(
                PropertyFactory.iconImage("poi-marker-selected"),
                PropertyFactory.iconAllowOverlap(true),
                PropertyFactory.iconIgnorePlacement(true),
                PropertyFactory.iconAnchor(Property.ICON_ANCHOR_CENTER),
                PropertyFactory.iconSize(0.62f)
            )
    )
}

private fun createMarkerBitmap(selected: Boolean): Bitmap {
    val size = 96
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val center = size / 2f
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    if (selected) {
        paint.color = AndroidColor.parseColor("#7BE05A")
        canvas.drawCircle(center, center, center - 2f, paint)
    }
    paint.color = AndroidColor.BLACK
    canvas.drawCircle(center, center, if (selected) center * 0.78f else center * 0.86f, paint)
    paint.color = AndroidColor.WHITE
    canvas.drawCircle(center, center, size * 0.14f, paint)
    return bitmap
}

private fun emptyFeatureCollection(): String =
    """{"type":"FeatureCollection","features":[]}"""

private fun buildPlacesGeoJson(places: List<MapPlace>, selectedId: String?): String {
    val features = JSONArray()
    places.forEach { place ->
        features.put(
            JSONObject()
                .put("type", "Feature")
                .put(
                    "properties",
                    JSONObject()
                        .put("id", place.id)
                        .put("name", place.name)
                        .put("category", place.category.name)
                        .put("selected", place.id == selectedId)
                )
                .put(
                    "geometry",
                    JSONObject()
                        .put("type", "Point")
                        .put("coordinates", JSONArray().put(place.longitude).put(place.latitude))
                )
        )
    }
    return JSONObject()
        .put("type", "FeatureCollection")
        .put("features", features)
        .toString()
}

private fun buildRouteGeoJson(route: RoutePlan?): String {
    if (route == null || route.points.size < 2) return emptyFeatureCollection()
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

private fun buildUserGeoJson(lat: Double?, lon: Double?): String {
    if (lat == null || lon == null) return emptyFeatureCollection()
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
