package com.qazaqtour.app.ui.map

import android.view.ViewGroup
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.qazaqtour.app.data.PlaceRepository
import kotlin.math.abs
import org.maplibre.android.MapLibre
import org.maplibre.android.WellKnownTileServer
import org.maplibre.android.geometry.LatLng
import org.maplibre.geojson.Feature
import org.maplibre.geojson.FeatureCollection
import org.maplibre.geojson.Point
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.OnMapReadyCallback
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource

fun isNearPlace(
    tappedLat: Double,
    tappedLon: Double,
    placeLat: Double,
    placeLon: Double,
): Boolean = abs(tappedLat - placeLat) < 0.5 && abs(tappedLon - placeLon) < 0.5

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    onPlaceClick: (String) -> Unit,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val places = PlaceRepository().all()
    val hasTiles = (context.assets.list("map/tiles")?.count { it == "3" } ?: 0) > 0
    var mapViewRef: MapView? = null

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
                mapViewRef = mapView

                mapView.getMapAsync(object : OnMapReadyCallback {
                    override fun onMapReady(map: MapLibreMap) {
                        map.moveCamera(
                            CameraUpdateFactory.newLatLngZoom(LatLng(48.0, 68.0), 3.5),
                        )
                        map.setStyle(Style.Builder().fromUri("asset://${MapAssets.stylePath()}")) { style ->
                            val features = places.map { place ->
                                Feature.fromGeometry(Point.fromLngLat(place.longitude, place.latitude))
                            }
                            style.addSource(GeoJsonSource("places", FeatureCollection.fromFeatures(features)))
                            style.addLayer(
                                CircleLayer("place-circles", "places").withProperties(
                                    PropertyFactory.circleColor("#2E7D5B"),
                                    PropertyFactory.circleRadius(9f),
                                ),
                            )
                        }
                        map.addOnMapClickListener { tapped ->
                            val nearest = places.minByOrNull { place ->
                                val dLat = place.latitude - tapped.latitude
                                val dLon = place.longitude - tapped.longitude
                                dLat * dLat + dLon * dLon
                            }
                            if (nearest != null && isNearPlace(
                                    tapped.latitude,
                                    tapped.longitude,
                                    nearest.latitude,
                                    nearest.longitude,
                                )
                            ) {
                                onPlaceClick(nearest.id)
                                true
                            } else {
                                false
                            }
                        }
                    }
                })
                mapView
            },
        )

        if (!hasTiles) {
            Text(
                "Карта недоступна офлайн",
                modifier = Modifier.align(Alignment.Center),
            )
        }

        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    androidx.lifecycle.Lifecycle.Event.ON_START -> mapViewRef?.onStart()
                    androidx.lifecycle.Lifecycle.Event.ON_RESUME -> mapViewRef?.onResume()
                    androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> mapViewRef?.onPause()
                    androidx.lifecycle.Lifecycle.Event.ON_STOP -> mapViewRef?.onStop()
                    androidx.lifecycle.Lifecycle.Event.ON_DESTROY -> mapViewRef?.onDestroy()
                    else -> Unit
                }
            }
            lifecycleOwner.lifecycle.addObserver(observer)
            onDispose {
                lifecycleOwner.lifecycle.removeObserver(observer)
                mapViewRef?.onDestroy()
                mapViewRef = null
            }
        }
    }
}
