package com.qazaqtour.app.data

data class ForecastDay(val label: String, val icon: String, val day: Int, val night: Int)

private data class Climate(val day: Int, val night: Int, val icon: String)

private val CLIMATE = mapOf(
    "Озёра" to Climate(24, 12, "☀️"),
    "Горы" to Climate(18, 7, "⛅"),
    "История" to Climate(28, 14, "☀️"),
    "Пустыни" to Climate(34, 19, "🌤"),
)

// Офлайн-демо: погода считается из категории места, без сети и API.
fun forecastFor(place: Place): List<ForecastDay> {
    val base = CLIMATE[place.category] ?: Climate(22, 11, "⛅")
    val labels = listOf("Сегодня", "Завтра", "Послезавтра")
    val icons = listOf(base.icon, "⛅", "🌤")
    return labels.mapIndexed { index, label ->
        ForecastDay(
            label = label,
            icon = icons[index],
            day = base.day + listOf(0, 1, -2)[index],
            night = base.night + listOf(0, 1, -1)[index],
        )
    }
}
