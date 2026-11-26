package com.qazaqtour.app.data

data class Place(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val description: String,
    val howToGet: String,
    val withoutCar: String,
    val entranceFee: String,
    val parking: String,
    val toilets: String,
    val activities: String,
    val weather: String,
    val source: String,
)
