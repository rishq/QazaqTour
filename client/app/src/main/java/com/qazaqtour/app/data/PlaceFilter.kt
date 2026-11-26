package com.qazaqtour.app.data

val PLACE_CATEGORIES = listOf("Озёра", "Горы", "История", "Пустыни")

fun filterPlaces(
    places: List<Place>,
    query: String,
    category: String?,
): List<Place> {
    val needle = query.trim().lowercase()
    return places.filter { place ->
        val matchesCategory = category == null || place.category == category
        val matchesQuery = needle.isEmpty() ||
            place.name.lowercase().contains(needle) ||
            place.region.lowercase().contains(needle) ||
            place.tags.any { it.lowercase().contains(needle) }
        matchesCategory && matchesQuery
    }
}
