package com.qazaqtour.app.ui.navigation

import android.location.Location
import android.view.ViewGroup
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.qazaqtour.app.data.HikingRoute
import com.qazaqtour.app.ui.map.MapAssets
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.Terracotta
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.geometry.LatLngBounds
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.Property
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource
import kotlin.math.roundToInt

private class MapLifecycleFlags {
    var started = false
    var resumed = false
}

@Composable
fun RouteMap(
    route: HikingRoute,
    phase: RoutePhase,
    userLocation: Location?,
    follow: Boolean,
    fitBottomPadding: Dp,
    onUserPan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var mapView by remember { mutableStateOf<MapView?>(null) }
    var map by remember { mutableStateOf<MapLibreMap?>(null) }
    var styleReady by remember { mutableStateOf(false) }
    var cameraTick by remember { mutableIntStateOf(0) }
    val lifecycle = lifecycleOwner.lifecycle
    val mapLifecycle = remember { MapLifecycleFlags() }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                MapLibre.getInstance(context, "", WellKnownTileServer.MapLibre)
                val view = MapView(context).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT,
                    )
                    onCreate(null)
                }
                mapView = view
                if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED) &&
                    !mapLifecycle.started
                ) {
                    view.onStart()
                    mapLifecycle.started = true
                }
                if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED) &&
                    !mapLifecycle.resumed
                ) {
                    view.onResume()
                    mapLifecycle.resumed = true
                }

                view.getMapAsync { mapLibreMap ->
                    mapLibreMap.uiSettings.isAttributionEnabled = false
                    mapLibreMap.uiSettings.isLogoEnabled = false
                    mapLibreMap.uiSettings.isCompassEnabled = false
                    mapLibreMap.setMinZoomPreference(5.0)
                    mapLibreMap.setMaxZoomPreference(15.5)
                    mapLibreMap.addOnCameraMoveListener { cameraTick++ }
                    mapLibreMap.addOnCameraIdleListener { cameraTick++ }
                    mapLibreMap.addOnCameraMoveStartedListener { reason ->
                        if (reason == MapLibreMap.OnCameraMoveStartedListener.REASON_API_GESTURE) {
                            onUserPan()
                        }
                    }
                    mapLibreMap.setStyle(
                        Style.Builder().fromUri("asset://${MapAssets.stylePath()}"),
                    ) { style ->
                        style.addSource(GeoJsonSource("route-source", routeGeoJson(route)))
                        style.addLayer(
                            LineLayer("route-casing", "route-source").withProperties(
                                PropertyFactory.lineColor(android.graphics.Color.WHITE),
                                PropertyFactory.lineWidth(8.5f),
                                PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
                                PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND),
                            ),
                        )
                        style.addLayer(
                            LineLayer("route-line", "route-source").withProperties(
                                PropertyFactory.lineColor(android.graphics.Color.parseColor("#1F6B4A")),
                                PropertyFactory.lineWidth(4.5f),
                                PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
                                PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND),
                            ),
                        )
                        styleReady = true
                        fitRoute(mapLibreMap, view, route, fitBottomPadding, context)
                    }
                    map = mapLibreMap
                }
                view
            },
        )

        map?.let { mapLibreMap ->
            RouteOverlay(
                map = mapLibreMap,
                route = route,
                userLocation = userLocation,
                cameraTick = cameraTick,
            )
        }

        LaunchedEffect(styleReady, phase, fitBottomPadding) {
            if (styleReady && phase == RoutePhase.PREVIEW) {
                map?.let { fitRoute(it, mapView, route, fitBottomPadding, context) }
            }
        }

        LaunchedEffect(userLocation, follow, phase) {
            val location = userLocation ?: return@LaunchedEffect
            if (phase == RoutePhase.ACTIVE && follow) {
                map?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(
                        LatLng(location.latitude, location.longitude),
                        15.2,
                    ),
                    700,
                )
            }
        }

        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    androidx.lifecycle.Lifecycle.Event.ON_START -> {
                        if (!mapLifecycle.started) {
                            mapView?.onStart()
                            mapLifecycle.started = true
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_RESUME -> {
                        if (!mapLifecycle.resumed) {
                            mapView?.onResume()
                            mapLifecycle.resumed = true
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> {
                        if (mapLifecycle.resumed) {
                            mapView?.onPause()
                            mapLifecycle.resumed = false
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_STOP -> {
                        if (mapLifecycle.started) {
                            mapView?.onStop()
                            mapLifecycle.started = false
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_DESTROY -> mapView?.onDestroy()
                    else -> Unit
                }
            }
            lifecycle.addObserver(observer)
            onDispose {
                lifecycle.removeObserver(observer)
                mapView?.let { view ->
                    if (mapLifecycle.resumed) view.onPause()
                    if (mapLifecycle.started) view.onStop()
                    view.onDestroy()
                }
                mapView = null
                map = null
            }
        }
    }
}

@Composable
private fun RouteOverlay(
    map: MapLibreMap,
    route: HikingRoute,
    userLocation: Location?,
    cameraTick: Int,
) {
    val density = LocalDensity.current
    val dotSize = 24.dp
    val dotPx = with(density) { dotSize.toPx() }

    val start = remember(cameraTick, map, route.id) {
        map.projection.toScreenLocation(LatLng(route.start.latitude, route.start.longitude))
    }
    val finish = remember(cameraTick, map, route.id) {
        map.projection.toScreenLocation(LatLng(route.finish.latitude, route.finish.longitude))
    }
    val user = remember(cameraTick, map, userLocation?.latitude, userLocation?.longitude) {
        userLocation?.let {
            map.projection.toScreenLocation(LatLng(it.latitude, it.longitude))
        }
    }

    RouteDot(
        x = start.x,
        y = start.y,
        dotPx = dotPx,
        color = Forest,
        text = "С",
    )
    RouteDot(
        x = finish.x,
        y = finish.y,
        dotPx = dotPx,
        color = Terracotta,
        text = "Ф",
    )
    if (user != null) {
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        (user.x - dotPx * 1.6f / 2f).roundToInt(),
                        (user.y - dotPx * 1.6f / 2f).roundToInt(),
                    )
                }
                .size(dotSize * 1.6f)
                .clip(CircleShape)
                .background(Color(0xFF2F80ED).copy(alpha = 0.18f)),
        )
        RouteDot(
            x = user.x,
            y = user.y,
            dotPx = dotPx,
            color = Color(0xFF2F80ED),
            text = "",
        )
    }
}

@Composable
private fun RouteDot(
    x: Float,
    y: Float,
    dotPx: Float,
    color: Color,
    text: String,
) {
    Surface(
        modifier = Modifier
            .offset {
                IntOffset(
                    (x - dotPx / 2f).roundToInt(),
                    (y - dotPx / 2f).roundToInt(),
                )
            }
            .size(24.dp),
        shape = CircleShape,
        color = color,
        border = BorderStroke(2.5.dp, Color.White),
        shadowElevation = 3.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (text.isNotEmpty()) {
                Text(text, color = Color.White, fontSize = 10.sp)
            }
        }
    }
}

private fun routeGeoJson(route: HikingRoute): String = buildString {
    append("""{"type":"Feature","properties":{},"geometry":{"type":"LineString","coordinates":[""")
    route.points.forEachIndexed { index, point ->
        if (index > 0) append(',')
        append('[').append(point.longitude).append(',').append(point.latitude).append(']')
    }
    append("]}}")
}

private fun fitRoute(
    map: MapLibreMap,
    view: MapView?,
    route: HikingRoute,
    bottomPadding: Dp,
    context: android.content.Context,
) {
    val bounds = LatLngBounds.Builder().apply {
        route.points.forEach { include(LatLng(it.latitude, it.longitude)) }
    }.build()
    val bottom = minOf(
        dp(bottomPadding.value.roundToInt(), context),
        ((view?.height ?: 0) * 0.58f).roundToInt().coerceAtLeast(dp(120, context)),
    )
    view?.post {
        map.moveCamera(
            CameraUpdateFactory.newLatLngBounds(
                bounds,
                dp(40, context),
                dp(110, context),
                dp(40, context),
                bottom,
            ),
        )
    }
}

private fun dp(value: Int, context: android.content.Context): Int =
    (value * context.resources.displayMetrics.density).roundToInt()
