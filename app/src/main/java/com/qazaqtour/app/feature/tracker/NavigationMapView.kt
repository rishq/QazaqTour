package com.qazaqtour.app.feature.tracker

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.RoutePoint
import com.qazaqtour.app.core.domain.util.TrackSimplifier
import com.qazaqtour.app.core.ui.theme.MapStyles
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.location.LocationComponentActivationOptions
import org.maplibre.android.location.LocationComponentOptions
import org.maplibre.android.location.OnCameraTrackingChangedListener
import org.maplibre.android.location.modes.CameraMode
import org.maplibre.android.location.modes.RenderMode
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.expressions.Expression
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.FillExtrusionLayer
import org.maplibre.android.style.layers.HillshadeLayer
import org.maplibre.android.style.layers.Layer
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.Property
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.layers.SymbolLayer
import org.maplibre.android.style.sources.GeoJsonSource
import org.maplibre.android.style.sources.RasterDemSource
import org.maplibre.android.style.sources.TileSet
import org.maplibre.geojson.Feature
import org.maplibre.geojson.FeatureCollection
import org.maplibre.geojson.LineString
import org.maplibre.geojson.Point

private const val SOURCE_ROUTE = "nav-route"
private const val SOURCE_TRACK = "nav-track"
private const val SOURCE_DESTINATION = "nav-destination"
private const val LAYER_BUILDINGS = "nav-buildings-3d"
private const val LAYER_HILLSHADE = "nav-hillshade"
private const val SOURCE_DEM = "nav-dem"
private const val FOLLOW_ZOOM = 17.0
private const val FOLLOW_TILT = 55.0
private const val CAMERA_TRANSITION_MS = 750L

/** Handle for the on-screen zoom buttons and compass. */
class NavMapController {
    internal var map: MapLibreMap? = null
    var bearing by mutableFloatStateOf(0f)
        internal set

    fun zoomBy(delta: Double) {
        val map = map ?: return
        val component = map.locationComponent
        // A plain camera update would be ignored while the location component owns the camera.
        if (component.isLocationComponentActivated && component.cameraMode != CameraMode.NONE) {
            component.zoomWhileTracking(map.cameraPosition.zoom + delta, 250)
        } else {
            map.animateCamera(CameraUpdateFactory.zoomBy(delta), 250)
        }
    }
}

private fun isOnline(context: Context): Boolean {
    val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val capabilities = manager.getNetworkCapabilities(manager.activeNetwork) ?: return false
    return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
}

@Composable
fun NavigationMapView(
    controller: NavMapController,
    location: Location?,
    route: List<RoutePoint>,
    destination: Destination?,
    track: List<GeoPoint>,
    following: Boolean,
    northUp: Boolean,
    tilted: Boolean,
    buildings3d: Boolean,
    terrain: Boolean,
    bottomInsetPx: Int,
    onFollowingLost: () -> Unit,
    onLongPress: (Double, Double) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnFollowingLost by rememberUpdatedState(onFollowingLost)
    val currentOnLongPress by rememberUpdatedState(onLongPress)

    val mapView = remember {
        MapLibre.getInstance(context)
        MapView(context).also {
            it.onCreate(null)
            it.setMaximumFps(30) // Following the user needs no more; saves battery on long hikes.
        }
    }
    var map by remember { mutableStateOf<MapLibreMap?>(null) }
    var style by remember { mutableStateOf<Style?>(null) }
    var online by remember { mutableStateOf(isOnline(context)) }
    var lastBearing by remember { mutableFloatStateOf(0f) }

    DisposableEffect(lifecycleOwner, mapView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> {
                    mapView.onResume()
                    if (isOnline(context)) online = true
                }
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                else -> Unit
            }
        }
        val failure = MapView.OnDidFailLoadingMapListener { online = false }
        mapView.addOnDidFailLoadingMapListener(failure)
        // addObserver replays ON_START/ON_RESUME, so the view catches up with the owner.
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.removeOnDidFailLoadingMapListener(failure)
            controller.map = null
            mapView.onPause()
            mapView.onStop()
            mapView.onDestroy()
        }
    }

    LaunchedEffect(map, online) {
        val ready = map ?: return@LaunchedEffect
        style = null
        // Always the dark style: this is the navigation look in both app themes.
        ready.setStyle(Style.Builder().fromUri(MapStyles.uri(dark = true, online = online))) {
            addNavigationLayers(it)
            style = it
        }
    }

    LaunchedEffect(style, buildings3d, terrain) {
        val loaded = style ?: return@LaunchedEffect
        loaded.getLayer(LAYER_BUILDINGS)?.setProperties(PropertyFactory.visibility(visibility(buildings3d)))
        loaded.getLayer(LAYER_HILLSHADE)?.setProperties(PropertyFactory.visibility(visibility(terrain)))
    }

    LaunchedEffect(style, route) {
        style?.getSourceAs<GeoJsonSource>(SOURCE_ROUTE)?.setGeoJson(line(route.map { Point.fromLngLat(it.lon, it.lat) }))
    }
    LaunchedEffect(style, track) {
        val source = style?.getSourceAs<GeoJsonSource>(SOURCE_TRACK) ?: return@LaunchedEffect
        val geometry = if (track.size > 1500) {
            withContext(Dispatchers.Default) {
                val shown = TrackSimplifier.simplify(track, toleranceMeters = 5.0, maxPoints = 1500)
                line(shown.map { Point.fromLngLat(it.longitude, it.latitude) })
            }
        } else {
            line(track.map { Point.fromLngLat(it.longitude, it.latitude) })
        }
        source.setGeoJson(geometry)
    }
    LaunchedEffect(style, destination) {
        val features = listOfNotNull(destination?.let {
            Feature.fromGeometry(Point.fromLngLat(it.longitude, it.latitude))
        })
        style?.getSourceAs<GeoJsonSource>(SOURCE_DESTINATION)?.setGeoJson(FeatureCollection.fromFeatures(features))
    }

    // The puck exists only once there is a real fix, which also implies location permission.
    val hasFix = location != null
    LaunchedEffect(style, hasFix) {
        val loaded = style ?: return@LaunchedEffect
        if (hasFix) map?.let { activatePuck(context, it, loaded) }
    }

    LaunchedEffect(style, location) {
        val component = map?.locationComponent ?: return@LaunchedEffect
        val fix = location ?: return@LaunchedEffect
        if (style == null || !component.isLocationComponentActivated) return@LaunchedEffect
        // GPS course is noise when nearly stationary; hold the last good one.
        if (fix.hasBearing() && fix.speed > 0.8f) lastBearing = fix.bearing
        component.forceLocationUpdate(Location(fix).apply { bearing = lastBearing })
    }

    LaunchedEffect(style, hasFix, following, northUp, tilted) {
        val ready = map ?: return@LaunchedEffect
        val component = ready.locationComponent
        if (style == null || !component.isLocationComponentActivated) return@LaunchedEffect
        val tilt = if (tilted) FOLLOW_TILT else 0.0
        if (following) {
            val mode = if (northUp) CameraMode.TRACKING_GPS_NORTH else CameraMode.TRACKING_GPS
            val zoom = ready.cameraPosition.zoom.takeIf { it >= 14.0 } ?: FOLLOW_ZOOM
            component.setCameraMode(mode, CAMERA_TRANSITION_MS, zoom, null, tilt, null)
        } else {
            component.cameraMode = CameraMode.NONE
            ready.animateCamera(CameraUpdateFactory.tiltTo(tilt))
        }
    }

    // Puts the arrow low in the area the panel leaves visible, so more road ahead shows.
    // Waits because MapLibre ignores padding mid-transition and the panel animates its height.
    LaunchedEffect(style, hasFix, following, northUp, tilted, bottomInsetPx) {
        delay(CAMERA_TRANSITION_MS + 150)
        val component = map?.locationComponent ?: return@LaunchedEffect
        if (style == null || !following || !component.isLocationComponentActivated) return@LaunchedEffect
        val visible = (mapView.height - bottomInsetPx).coerceAtLeast(0)
        component.paddingWhileTracking(doubleArrayOf(0.0, visible * 0.45, 0.0, bottomInsetPx.toDouble()), 300L)
    }

    LaunchedEffect(map, bottomInsetPx) {
        map?.uiSettings?.apply {
            setLogoMargins(logoMarginLeft, logoMarginTop, logoMarginRight, bottomInsetPx)
            setAttributionMargins(attributionMarginLeft, attributionMarginTop, attributionMarginRight, bottomInsetPx)
        }
    }

    AndroidView(
        modifier = modifier,
        factory = {
            mapView.apply {
                getMapAsync { ready ->
                    ready.cameraPosition = CameraPosition.Builder()
                        .target(LatLng(43.2380, 76.9450)) // Initial viewport only, until the first fix.
                        .zoom(11.0)
                        .tilt(FOLLOW_TILT)
                        .build()
                    ready.uiSettings.isCompassEnabled = false
                    ready.addOnCameraMoveListener { controller.bearing = ready.cameraPosition.bearing.toFloat() }
                    ready.addOnMapLongClickListener {
                        currentOnLongPress(it.latitude, it.longitude)
                        true
                    }
                    ready.locationComponent.addOnCameraTrackingChangedListener(object : OnCameraTrackingChangedListener {
                        override fun onCameraTrackingDismissed() = currentOnFollowingLost()
                        override fun onCameraTrackingChanged(currentMode: Int) = Unit
                    })
                    controller.map = ready
                    map = ready
                }
            }
        }
    )
}

private fun visibility(visible: Boolean) = if (visible) Property.VISIBLE else Property.NONE

private fun line(points: List<Point>): FeatureCollection = FeatureCollection.fromFeatures(
    if (points.size < 2) emptyList() else listOf(Feature.fromGeometry(LineString.fromLngLats(points)))
)

@SuppressLint("MissingPermission")
private fun activatePuck(context: Context, map: MapLibreMap, style: Style) {
    val options = LocationComponentOptions.builder(context)
        .gpsDrawable(R.drawable.ic_nav_arrow)
        .foregroundDrawable(R.drawable.ic_nav_arrow)
        .accuracyColor(Color(0xFF93D4AE).toArgb())
        .accuracyAlpha(0.15f)
        .trackingGesturesManagement(true)
        .build()
    map.locationComponent.apply {
        activateLocationComponent(
            LocationComponentActivationOptions.builder(context, style)
                .locationComponentOptions(options)
                .useDefaultLocationEngine(false)
                .build()
        )
        isLocationComponentEnabled = true
        renderMode = RenderMode.GPS
    }
}

private fun addNavigationLayers(style: Style) {
    // The stock dark roads nearly vanish against the background, especially when tilted.
    style.layers.filterIsInstance<LineLayer>()
        .filter { it.sourceLayer == "transportation" && "casing" !in it.id && "rail" !in it.id && "path" !in it.id }
        .forEach { it.setProperties(PropertyFactory.lineColor(Color(0xFF6B7A72).toArgb())) }

    // Everything we draw goes under the first label so street names stay readable.
    val firstLabel = style.layers.firstOrNull { it is SymbolLayer }?.id
    fun add(layer: Layer) {
        if (firstLabel != null) style.addLayerBelow(layer, firstLabel) else style.addLayer(layer)
    }

    val dem = TileSet("2.2.0", "https://s3.amazonaws.com/elevation-tiles-prod/terrarium/{z}/{x}/{y}.png").apply {
        encoding = "terrarium"
        setMaxZoom(14f)
        attribution = "Terrain: Mapzen, AWS Open Data"
    }
    style.addSource(RasterDemSource(SOURCE_DEM, dem, 256))
    val hillshade = HillshadeLayer(LAYER_HILLSHADE, SOURCE_DEM).withProperties(
        PropertyFactory.hillshadeExaggeration(0.5f),
        PropertyFactory.hillshadeShadowColor(Color.Black.toArgb()),
        PropertyFactory.hillshadeHighlightColor(Color(0xFF4F6358).toArgb())
    )
    if (style.getLayer("building") != null) style.addLayerBelow(hillshade, "building") else add(hillshade)

    // Only the online OpenMapTiles source carries building heights.
    if (style.getSource("openmaptiles") != null) {
        add(
            FillExtrusionLayer(LAYER_BUILDINGS, "openmaptiles").withProperties(
                PropertyFactory.fillExtrusionColor(Color(0xFF2E3833).toArgb()),
                PropertyFactory.fillExtrusionHeight(Expression.get("render_height")),
                PropertyFactory.fillExtrusionBase(Expression.get("render_min_height")),
                PropertyFactory.fillExtrusionOpacity(0.85f)
            ).apply {
                sourceLayer = "building"
                minZoom = 14f
            }
        )
    }

    fun addLine(sourceId: String, layerId: String, color: Color, width: Float) {
        add(
            LineLayer(layerId, sourceId).withProperties(
                PropertyFactory.lineColor(color.toArgb()),
                PropertyFactory.lineWidth(width),
                PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
                PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
            )
        )
    }
    style.addSource(GeoJsonSource(SOURCE_TRACK))
    style.addSource(GeoJsonSource(SOURCE_ROUTE))
    addLine(SOURCE_ROUTE, "nav-route-casing", Color(0xFF0A3622), 13f)
    addLine(SOURCE_ROUTE, "nav-route-line", Color(0xFF3DDC84), 8f)
    addLine(SOURCE_TRACK, "nav-track-line", Color(0xFFFFB300), 4f)

    style.addSource(GeoJsonSource(SOURCE_DESTINATION))
    style.addLayer(
        CircleLayer("nav-destination-dot", SOURCE_DESTINATION).withProperties(
            PropertyFactory.circleColor(Color(0xFF3DDC84).toArgb()),
            PropertyFactory.circleRadius(9f),
            PropertyFactory.circleStrokeColor(Color.White.toArgb()),
            PropertyFactory.circleStrokeWidth(3f)
        )
    )
}
