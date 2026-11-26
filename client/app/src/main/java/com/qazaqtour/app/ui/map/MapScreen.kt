package com.qazaqtour.app.ui.map

import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.qazaqtour.app.data.PlaceRepository
import org.maplibre.android.geometry.LatLng
import org.maplibre.geojson.Feature
import org.maplibre.geojson.FeatureCollection
import org.maplibre.geojson.Point
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.OnMapReadyCallback
import org.maplibre.android.maps.Style
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.PropertyFactory
import org.maplibre.android.style.sources.GeoJsonSource

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    onPlaceClick: (String) -> Unit,
) {
    val context = LocalContext.current
    val places = PlaceRepository().all()

    AndroidView(
        modifier = modifier,
        factory = {
            val mapView = MapView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                )
                onCreate(null)
            }
            mapView.getMapAsync(object : OnMapReadyCallback {
                override fun onMapReady(map: MapLibreMap) {
                    map.setStyle(Style.Builder().fromUri("asset://${MapAssets.stylePath()}")) { style ->
                        val features = places.map { place ->
                            Feature.fromGeometry(
                                Point.fromLngLat(place.longitude, place.latitude),
                            )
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
                            val deltaLat = place.latitude - tapped.latitude
                            val deltaLon = place.longitude - tapped.longitude
                            deltaLat * deltaLat + deltaLon * deltaLon
                        }
                        if (nearest != null && nearest.latitude - tapped.latitude < 0.5 &&
                            nearest.longitude - tapped.longitude < 0.5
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

    DisposableEffect(Unit) {
        onDispose { }
    }
}
