package com.qazaqtour.app.core.ui.components

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.util.TrackSimplifier
import com.qazaqtour.app.core.ui.theme.LocalMapDarkTheme
import com.qazaqtour.app.core.ui.theme.MapStyles
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.geometry.LatLngBounds
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.LineLayer
import org.maplibre.android.style.layers.Property
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.expressions.Expression
import org.maplibre.android.style.sources.GeoJsonSource

@Composable
fun TrackMapView(
    points: List<GeoPoint>,
    modifier: Modifier = Modifier,
    heightDp: Int = 240
) {
    if (points.size < 2) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(heightDp.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.LocationOff,
                    contentDescription = null,
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.activity_no_gps_points),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    remember { MapLibre.getInstance(context) }
    val mapView = remember { MapView(context).also { it.onCreate(null) } }
    var mapLibreMap by remember { mutableStateOf<MapLibreMap?>(null) }
    var styleReady by remember { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner, mapView) {
        var destroyed = false
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                Lifecycle.Event.ON_DESTROY -> if (!destroyed) {
                    mapView.onDestroy()
                    destroyed = true
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onPause()
            mapView.onStop()
            if (!destroyed) mapView.onDestroy()
        }
    }

    val simplifiedPoints = remember(points) {
        TrackSimplifier.simplify(points, toleranceMeters = 5.0, maxPoints = 1500)
    }

    val lineGeoJson = remember(simplifiedPoints) {
        val coords = simplifiedPoints.joinToString(",") { "[${it.longitude}, ${it.latitude}]" }
        """
        {
          "type": "FeatureCollection",
          "features": [
            {
              "type": "Feature",
              "properties": {},
              "geometry": {
                "type": "LineString",
                "coordinates": [$coords]
              }
            }
          ]
        }
        """.trimIndent()
    }

    val startFinishGeoJson = remember(simplifiedPoints) {
        val start = simplifiedPoints.first()
        val finish = simplifiedPoints.last()
        """
        {
          "type": "FeatureCollection",
          "features": [
            {
              "type": "Feature",
              "properties": { "role": "start" },
              "geometry": { "type": "Point", "coordinates": [${start.longitude}, ${start.latitude}] }
            },
            {
              "type": "Feature",
              "properties": { "role": "finish" },
              "geometry": { "type": "Point", "coordinates": [${finish.longitude}, ${finish.latitude}] }
            }
          ]
        }
        """.trimIndent()
    }

    val darkMap = LocalMapDarkTheme.current
    val trackStyleUri = MapStyles.uri(dark = darkMap, online = false)

    LaunchedEffect(mapLibreMap, trackStyleUri) {
        val map = mapLibreMap ?: return@LaunchedEffect
        styleReady = false
        map.setStyle(Style.Builder().fromUri(trackStyleUri)) { style ->
            styleReady = true
        }
    }

    LaunchedEffect(mapLibreMap, styleReady, lineGeoJson, startFinishGeoJson, simplifiedPoints) {
        val map = mapLibreMap ?: return@LaunchedEffect
        if (!styleReady) return@LaunchedEffect
        val style = map.style ?: return@LaunchedEffect
            val trackSourceId = "track-line-source"
            val trackLayerId = "track-line-layer"
            val markersSourceId = "track-markers-source"
            val startLayerId = "track-start-layer"
            val finishLayerId = "track-finish-layer"

            if (style.getSource(trackSourceId) == null) {
                style.addSource(GeoJsonSource(trackSourceId, lineGeoJson))
                style.addLayer(
                    LineLayer(trackLayerId, trackSourceId).withProperties(
                        PropertyFactory.lineColor(AndroidColor.parseColor("#2E7D32")),
                        PropertyFactory.lineWidth(4.5f),
                        PropertyFactory.lineCap(Property.LINE_CAP_ROUND),
                        PropertyFactory.lineJoin(Property.LINE_JOIN_ROUND)
                    )
                )
            } else {
                (style.getSource(trackSourceId) as? GeoJsonSource)?.setGeoJson(lineGeoJson)
            }

            if (style.getSource(markersSourceId) == null) {
                style.addSource(GeoJsonSource(markersSourceId, startFinishGeoJson))

                // Start marker (green)
                style.addLayer(
                    CircleLayer(startLayerId, markersSourceId).withProperties(
                        PropertyFactory.circleColor(AndroidColor.parseColor("#2E7D32")),
                        PropertyFactory.circleRadius(7f),
                        PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
                        PropertyFactory.circleStrokeWidth(2.5f)
                    ).withFilter(Expression.eq(Expression.get("role"), Expression.literal("start")))
                )

                // Finish marker (red)
                style.addLayer(
                    CircleLayer(finishLayerId, markersSourceId).withProperties(
                        PropertyFactory.circleColor(AndroidColor.parseColor("#D32F2F")),
                        PropertyFactory.circleRadius(7f),
                        PropertyFactory.circleStrokeColor(AndroidColor.WHITE),
                        PropertyFactory.circleStrokeWidth(2.5f)
                    ).withFilter(Expression.eq(Expression.get("role"), Expression.literal("finish")))
                )
            } else {
                (style.getSource(markersSourceId) as? GeoJsonSource)?.setGeoJson(startFinishGeoJson)
            }

            if (simplifiedPoints.isNotEmpty()) {
                val boundsBuilder = LatLngBounds.Builder()
                simplifiedPoints.forEach { pt ->
                    boundsBuilder.include(LatLng(pt.latitude, pt.longitude))
                }
                val bounds = boundsBuilder.build()
                runCatching {
                    map.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 60))
                }.onFailure {
                    val center = LatLng(simplifiedPoints[0].latitude, simplifiedPoints[0].longitude)
                    map.animateCamera(CameraUpdateFactory.newCameraPosition(CameraPosition.Builder().target(center).zoom(13.0).build()))
                }
            }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        AndroidView(
            factory = {
                mapView.apply {
                    getMapAsync { map ->
                        mapLibreMap = map
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}
