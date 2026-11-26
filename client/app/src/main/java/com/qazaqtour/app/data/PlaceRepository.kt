package com.qazaqtour.app.data

class PlaceRepository {
    fun all(): List<Place> = DemoPlaces.places

    fun byId(id: String): Place? = DemoPlaces.places.firstOrNull { it.id == id }
}
