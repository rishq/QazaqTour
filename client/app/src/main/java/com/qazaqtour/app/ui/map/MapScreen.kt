package com.qazaqtour.app.ui.map

import android.view.ViewGroup
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.ui.components.CategoryChips
import com.qazaqtour.app.ui.components.PlaceMiniCard
import com.qazaqtour.app.ui.components.SearchPill
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestDark
import com.qazaqtour.app.ui.theme.Terracotta
import com.qazaqtour.app.ui.theme.TextSecondary
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.geometry.LatLngBounds
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import kotlin.math.roundToInt

private class MapLifecycleFlags {
    var started = false
    var resumed = false
}

private data class CityLabel(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val major: Boolean = false,
)

private val CITIES = listOf(
    CityLabel("Астана", 51.1694, 71.4491, true),
    CityLabel("Алматы", 43.2389, 76.8897, true),
    CityLabel("Шымкент", 42.3417, 69.5901, true),
    CityLabel("Караганда", 49.8047, 73.1094, true),
    CityLabel("Актобе", 50.2839, 57.1670, true),
    CityLabel("Атырау", 47.1167, 51.9333, true),
    CityLabel("Павлодар", 52.2873, 76.9674, true),
    CityLabel("Семей", 50.4111, 80.2275, true),
    CityLabel("Кызылорда", 44.8488, 65.4823, true),
    CityLabel("Костанай", 53.2144, 63.6246, true),
    CityLabel("Уральск", 51.1983, 51.3685, true),
    CityLabel("Талдыкорган", 45.0156, 78.3739, true),
    CityLabel("Капчагай", 43.8667, 77.0667),
    CityLabel("Есик", 43.3556, 77.4639),
    CityLabel("Шелек", 43.5961, 78.2497),
    CityLabel("Баканас", 44.8083, 76.2667),
    CityLabel("Сарканд", 45.4100, 79.9167),
    CityLabel("Жаркент", 44.1667, 80.0000),
    CityLabel("Нарынкол", 42.7167, 80.1833),
    CityLabel("Балхаш", 46.8431, 74.9800),
    CityLabel("Ушарал", 46.1667, 80.9333),
)

private data class PinCluster(val places: List<Place>, val point: Offset)

private val INITIAL_FOCUS = setOf("kolsai", "charyn", "issyk", "tamgaly", "dune")

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    onPlaceClick: (String) -> Unit,
    onSearchClick: () -> Unit,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val places = remember { PlaceRepository().all() }
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }
    val visiblePlaces = places.filter { selectedCategory == null || it.category == selectedCategory }

    val mapViewState = remember { mutableStateOf<MapView?>(null) }
    var map by remember { mutableStateOf<MapLibreMap?>(null) }
    var cameraTick by remember { mutableIntStateOf(0) }
    val lifecycle = lifecycleOwner.lifecycle
    val mapLifecycle = remember { MapLifecycleFlags() }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                MapLibre.getInstance(context, "", WellKnownTileServer.MapLibre)
                val mapView = MapView(context).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT,
                    )
                    onCreate(null)
                }
                mapViewState.value = mapView
                if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED) &&
                    !mapLifecycle.started
                ) {
                    mapView.onStart()
                    mapLifecycle.started = true
                }
                if (lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED) &&
                    !mapLifecycle.resumed
                ) {
                    mapView.onResume()
                    mapLifecycle.resumed = true
                }

                mapView.getMapAsync { mapLibreMap ->
                    mapLibreMap.uiSettings.isAttributionEnabled = false
                    mapLibreMap.uiSettings.isLogoEnabled = false
                    mapLibreMap.uiSettings.isCompassEnabled = false
                    mapLibreMap.setMinZoomPreference(4.0)
                    mapLibreMap.setMaxZoomPreference(12.0)
                    mapLibreMap.addOnCameraMoveListener { cameraTick++ }
                    mapLibreMap.addOnCameraIdleListener { cameraTick++ }
                    // A country-wide fit collapses into one blob on a phone screen, so the
                    // initial camera focuses the Almaty region; zoom out for the rest.
                    mapLibreMap.moveCamera(
                        CameraUpdateFactory.newLatLngBounds(
                            boundsOf(places.filter { it.id in INITIAL_FOCUS }),
                            dp(32, context),
                            dp(120, context),
                            dp(32, context),
                            dp(250, context),
                        ),
                    )
                    mapLibreMap.setStyle(
                        Style.Builder().fromUri("asset://${MapAssets.stylePath()}"),
                    )
                    map = mapLibreMap
                }
                mapView
            },
        )

        map?.let { mapLibreMap ->
            MapOverlay(
                map = mapLibreMap,
                places = visiblePlaces,
                cameraTick = cameraTick,
                onPlaceClick = onPlaceClick,
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SearchPill(onClick = onSearchClick)
            CategoryChips(
                selected = selectedCategory,
                onSelect = { selectedCategory = it },
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 8.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.94f),
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp),
            ) {
                Text(
                    text = "Лучшее в Казахстане",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(visiblePlaces, key = { it.id }) { place ->
                    PlaceMiniCard(place = place, onClick = { onPlaceClick(place.id) })
                }
            }
            Text(
                text = "© OpenStreetMap · OpenFreeMap",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                modifier = Modifier.align(Alignment.End).padding(end = 16.dp, top = 6.dp),
            )
        }

        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    androidx.lifecycle.Lifecycle.Event.ON_START -> {
                        if (!mapLifecycle.started) {
                            mapViewState.value?.onStart()
                            mapLifecycle.started = true
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_RESUME -> {
                        if (!mapLifecycle.resumed) {
                            mapViewState.value?.onResume()
                            mapLifecycle.resumed = true
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> {
                        if (mapLifecycle.resumed) {
                            mapViewState.value?.onPause()
                            mapLifecycle.resumed = false
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_STOP -> {
                        if (mapLifecycle.started) {
                            mapViewState.value?.onStop()
                            mapLifecycle.started = false
                        }
                    }
                    androidx.lifecycle.Lifecycle.Event.ON_DESTROY -> mapViewState.value?.onDestroy()
                    else -> Unit
                }
            }
            lifecycle.addObserver(observer)
            onDispose {
                lifecycle.removeObserver(observer)
                mapViewState.value?.let { view ->
                    if (mapLifecycle.resumed) view.onPause()
                    if (mapLifecycle.started) view.onStop()
                    view.onDestroy()
                }
                mapViewState.value = null
                map = null
            }
        }
    }
}

// MapLibre symbol layers do not render on this emulator's software GL, so pins and
// labels are Compose elements positioned through the map projection instead.
@Composable
private fun MapOverlay(
    map: MapLibreMap,
    places: List<Place>,
    cameraTick: Int,
    onPlaceClick: (String) -> Unit,
) {
    val density = LocalDensity.current
    val pinSize = 38.dp
    val pinPx = with(density) { pinSize.toPx() }
    val clusterGap = with(density) { 46.dp.toPx() }
    val cityDot = 5.dp
    val cityDotPx = with(density) { cityDot.toPx() }
    val labelTop = with(density) { 150.dp.toPx() }
    val labelHeight = with(density) { 15.dp.toPx() }
    val charWidth = with(density) { 6.5.dp.toPx() }
    val labelGap = with(density) { 9.dp.toPx() }
    val pinReach = pinPx / 2f + with(density) { 6.dp.toPx() }

    val clusters = remember(cameraTick, places) {
        clusterPlaces(map, places, clusterGap)
    }
    val cityPoints = remember(cameraTick) {
        CITIES.map { it to map.projection.toScreenLocation(LatLng(it.latitude, it.longitude)) }
    }
    val zoom = remember(cameraTick) { map.cameraPosition.zoom }

    cityPoints.forEach { (city, point) ->
        if (point.y < labelTop || (!city.major && zoom < 6.0)) return@forEach
        val width = city.name.length * charWidth
        val top = point.y - labelHeight / 2f
        val bottom = point.y + labelHeight / 2f
        val hitsPin = { left: Float ->
            clusters.any { cluster ->
                cluster.point.x + pinReach > left &&
                    cluster.point.x - pinReach < left + width &&
                    cluster.point.y + pinReach > top &&
                    cluster.point.y - pinReach < bottom
            }
        }
        val labelLeft = when {
            !hitsPin(point.x + labelGap) -> point.x + labelGap
            !hitsPin(point.x - labelGap - width) -> point.x - labelGap - width
            else -> return@forEach
        }
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        (point.x - cityDotPx / 2f).roundToInt(),
                        (point.y - cityDotPx / 2f).roundToInt(),
                    )
                }
                .size(cityDot)
                .clip(CircleShape)
                .background(Color(0xFF6B7A70)),
        )
        Text(
            text = city.name,
            fontSize = 11.sp,
            color = Color(0xFF33403A),
            style = TextStyle(shadow = Shadow(Color.White, Offset.Zero, 6f)),
            modifier = Modifier.offset {
                IntOffset(labelLeft.roundToInt(), (point.y - labelHeight / 2f).roundToInt())
            },
        )
    }

    clusters.forEach { cluster ->
        val offset = Modifier
            .offset {
                IntOffset(
                    (cluster.point.x - pinPx / 2f).roundToInt(),
                    (cluster.point.y - pinPx / 2f).roundToInt(),
                )
            }
            .size(pinSize)
        if (cluster.places.size == 1) {
            val place = cluster.places.first()
            MapPin(
                color = categoryColor(place.category),
                label = place.name,
                onClick = { onPlaceClick(place.id) },
                modifier = offset,
            )
        } else {
            MapClusterPin(
                count = cluster.places.size,
                onClick = {
                    map.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(
                                cluster.places.sumOf { it.latitude } / cluster.places.size,
                                cluster.places.sumOf { it.longitude } / cluster.places.size,
                            ),
                            (map.cameraPosition.zoom + 2.0).coerceAtMost(10.5),
                        ),
                    )
                },
                modifier = offset,
            )
        }
    }
}

@Composable
private fun MapPin(
    color: Color,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
        color = color,
        border = BorderStroke(3.dp, Color.White),
        shadowElevation = 6.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Default.Place,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun MapClusterPin(
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
        color = ForestDark,
        border = BorderStroke(3.dp, Color.White),
        shadowElevation = 6.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = count.toString(),
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

private fun categoryColor(category: String): Color = when (category) {
    "Озёра" -> Color(0xFF2A7F8F)
    "Горы" -> Forest
    "История" -> Terracotta
    "Пустыни" -> Color(0xFFB8863B)
    else -> Forest
}

private fun clusterPlaces(
    map: MapLibreMap,
    places: List<Place>,
    gapPx: Float,
): List<PinCluster> {
    val groups = mutableListOf<Pair<MutableList<Place>, Offset>>()
    places.forEach { place ->
        val point = map.projection.toScreenLocation(LatLng(place.latitude, place.longitude))
        val offset = Offset(point.x, point.y)
        val group = groups.firstOrNull { (_, anchor) -> (anchor - offset).getDistance() < gapPx }
        if (group == null) {
            groups += mutableListOf(place) to offset
        } else {
            group.first += place
        }
    }
    return groups.map { (members, anchor) -> PinCluster(members, anchor) }
}

private fun boundsOf(places: List<Place>): LatLngBounds =
    LatLngBounds.Builder().apply {
        places.forEach { include(LatLng(it.latitude, it.longitude)) }
    }.build()

private fun dp(value: Int, context: android.content.Context): Int =
    (value * context.resources.displayMetrics.density).roundToInt()
