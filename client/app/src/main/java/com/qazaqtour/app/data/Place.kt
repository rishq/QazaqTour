package com.qazaqtour.app.data

data class Place(
    val id: String,
    val name: String,
    val region: String,
    val category: String,
    val tags: List<String>,
    val latitude: Double,
    val longitude: Double,
    val description: String,
    val driveTime: String,
    val bestSeason: String,
    val howToGet: String,
    val withoutCar: String,
    val entranceFee: String,
    val parking: String,
    val toilets: String,
    val activities: String,
    val weather: String,
    val source: String,
    val photoRes: Int,
    val photoCredit: String,
)
