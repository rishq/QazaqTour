package com.qazaqtour.app.feature.map

import androidx.annotation.StringRes
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.model.TravelMode

enum class PlaceCategory(@StringRes val labelRes: Int) {
    ATTRACTION(R.string.map_cat_attraction),
    MOUNTAIN(R.string.map_cat_mountain),
    LAKE(R.string.map_cat_lake),
    PARK(R.string.map_cat_park),
    HISTORY(R.string.map_cat_history)
}

/**
 * One marker on the map. Either a local QazaqTour trail or a live OSM object.
 */
data class MapPlace(
    val id: String,
    val name: String,
    val category: PlaceCategory,
    val latitude: Double,
    val longitude: Double,
    val description: String = "",
    val imageUrl: String? = null,
    val ratingText: String? = null,
    val trailId: String? = null,
    val isTrail: Boolean = false
)

data class PlaceSearchResult(
    val name: String,
    val subtitle: String,
    val latitude: Double,
    val longitude: Double
)

data class CameraTarget(
    val latitude: Double,
    val longitude: Double,
    val zoom: Double,
    val nonce: Long = System.nanoTime()
)

data class Viewport(
    val north: Double,
    val south: Double,
    val east: Double,
    val west: Double,
    val zoom: Double
)

val TravelMode.labelRes: Int
    get() = when (this) {
        TravelMode.CAR -> R.string.map_mode_car
        TravelMode.WALK -> R.string.map_mode_walk
        TravelMode.BIKE -> R.string.map_mode_bike
    }

fun Trail.toMapPlace(ratingText: String?): MapPlace {
    val category = when (com.qazaqtour.app.core.ui.model.TrailPresentation.getCategoryRes(this)) {
        R.string.category_lakes -> PlaceCategory.LAKE
        R.string.category_mountains -> PlaceCategory.MOUNTAIN
        R.string.category_history -> PlaceCategory.HISTORY
        R.string.category_canyons -> PlaceCategory.ATTRACTION
        else -> PlaceCategory.PARK
    }
    return MapPlace(
        id = "trail-$id",
        name = name,
        category = category,
        latitude = startLat,
        longitude = startLon,
        description = description,
        imageUrl = imageUrls.firstOrNull(),
        ratingText = ratingText,
        trailId = id,
        isTrail = true
    )
}
