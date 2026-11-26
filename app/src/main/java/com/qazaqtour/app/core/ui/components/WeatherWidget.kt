package com.qazaqtour.app.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.core.data.remote.WeatherApi
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import org.koin.compose.koinInject
import java.util.Calendar
import kotlin.math.roundToInt

/**
 * Live weather widget backed by Open-Meteo API with automatic offline fallback
 * based on trail altitude and current month when there is no cell coverage.
 */
@Composable
fun WeatherWidget(
    latitude: Double,
    longitude: Double,
    elevationMeters: Int,
    regionName: String,
    modifier: Modifier = Modifier,
    weatherApi: WeatherApi = koinInject()
) {
    var weather by remember(latitude, longitude, elevationMeters) {
        mutableStateOf(estimateOfflineWeather(elevationMeters))
    }

    LaunchedEffect(latitude, longitude) {
        runCatching {
            weatherApi.getCurrentWeather(latitude, longitude).current
        }.onSuccess { dto ->
            if (dto != null) {
                val (emoji, condition) = mapWmoCode(dto.weatherCode)
                val temp = dto.temperature2m.roundToInt()
                val feels = dto.apparentTemperature.roundToInt()
                val wind = dto.windSpeed10m.roundToInt()
                val warning = buildWarning(temp, elevationMeters, wind)
                weather = TrailWeather(
                    emoji = emoji,
                    condition = condition,
                    tempCelsius = temp,
                    feelsLike = feels,
                    windKmH = wind,
                    isLive = true,
                    warning = warning
                )
            }
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Погода на маршруте",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (weather.isLive) "Open-Meteo Live" else "Офлайн-оценка",
                    fontSize = 11.sp,
                    color = if (weather.isLive) MountainGreenPrimary else TextMuted
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(weather.emoji, fontSize = 32.sp)
                    Text(weather.condition, fontSize = 12.sp, color = TextMuted)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${weather.tempCelsius}°C", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Ощущается ${weather.feelsLike}°C", fontSize = 11.sp, color = TextMuted)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("💨 ${weather.windKmH} км/ч", fontSize = 13.sp)
                    Text(regionName, fontSize = 11.sp, color = TextMuted)
                }
            }

            if (weather.warning != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = weather.warning!!,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MountainGreenPrimary
                )
            }
        }
    }
}

data class TrailWeather(
    val emoji: String,
    val condition: String,
    val tempCelsius: Int,
    val feelsLike: Int,
    val windKmH: Int,
    val isLive: Boolean,
    val warning: String?
)

private fun mapWmoCode(code: Int): Pair<String, String> = when (code) {
    0 -> "☀️" to "Ясно"
    1, 2 -> "🌤️" to "Малооблачно"
    3 -> "☁️" to "Облачно"
    45, 48 -> "🌫️" to "Туман"
    51, 53, 55, 61, 63, 65 -> "🌧️" to "Дождь"
    71, 73, 75, 77, 85, 86 -> "❄️" to "Снег"
    95, 96, 99 -> "⛈️" to "Гроза"
    else -> "⛅" to "Переменная"
}

private fun buildWarning(temp: Int, elevationMeters: Int, wind: Int): String? = when {
    temp < -5 -> "⚠️ Мороз! Возьмите теплую одежду, термос и запасные батарейки."
    elevationMeters > 3000 -> "⚠️ Высокогорье: возможна горная болезнь. Акклиматизация обязательна."
    wind > 20 -> "⚠️ Сильный ветер на хребте. Не рекомендуется выходить на открытые гребни."
    else -> null
}

private fun estimateOfflineWeather(elevationMeters: Int): TrailWeather {
    val month = Calendar.getInstance().get(Calendar.MONTH) + 1
    val baseTemp = when (month) {
        in 1..2 -> -8
        3 -> 2
        4 -> 12
        5 -> 18
        in 6..7 -> 26
        8 -> 24
        9 -> 18
        10 -> 10
        11 -> 2
        12 -> -5
        else -> 15
    }
    val altitudeOffset = ((elevationMeters - 1000).coerceAtLeast(0) * 6.5 / 1000).toInt()
    val temp = baseTemp - altitudeOffset
    val feelsLike = temp - 3
    val wind = if (elevationMeters > 2500) 25 else if (elevationMeters > 1500) 15 else 8
    val (emoji, condition) = when {
        month in 11..12 || month in 1..3 -> "❄️" to "Снег"
        month in 6..8 -> "☀️" to "Ясно"
        else -> "⛅" to "Переменная облачность"
    }
    return TrailWeather(emoji, condition, temp, feelsLike, wind, isLive = false, warning = buildWarning(temp, elevationMeters, wind))
}
