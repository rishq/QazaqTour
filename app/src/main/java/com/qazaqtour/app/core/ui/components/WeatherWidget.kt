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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import java.util.Calendar

/**
 * Offline-friendly weather widget for trail detail screen.
 * Estimates mountain conditions based on altitude and current month.
 */
@Composable
fun WeatherWidget(
    elevationMeters: Int,
    regionName: String,
    modifier: Modifier = Modifier
) {
    val weather = remember(elevationMeters, regionName) {
        estimateWeather(elevationMeters)
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Погода на маршруте",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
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
                    Text("UV: ${weather.uvIndex}", fontSize = 11.sp, color = TextMuted)
                }
            }

            if (weather.warning != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = weather.warning,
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
    val uvIndex: Int,
    val warning: String?
)

private fun estimateWeather(elevationMeters: Int): TrailWeather {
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
    val uv = if (month in 5..8 && elevationMeters > 2000) 8 else if (month in 5..8) 6 else 3

    val (emoji, condition) = when {
        month in 11..12 || month in 1..3 -> "❄️" to "Снег"
        month in 4..5 && elevationMeters > 2500 -> "🌨️" to "Снег на вершине"
        month in 6..8 -> "☀️" to "Ясно"
        month in 9..10 -> "⛅" to "Переменная облачность"
        else -> "🌤️" to "Малооблачно"
    }

    val warning = when {
        temp < -5 -> "⚠️ Мороз! Возьмите теплую одежду, термос и запасные батарейки."
        elevationMeters > 3000 -> "⚠️ Высокогорье: возможна горная болезнь. Акклиматизация обязательна."
        wind > 20 -> "⚠️ Сильный ветер на хребте. Не рекомендуется выходить на открытые гребни."
        uv > 7 -> "☀️ Высокий UV-индекс! Используйте солнцезащитный крем SPF50+ и головной убор."
        else -> null
    }

    return TrailWeather(emoji, condition, temp, feelsLike, wind, uv, warning)
}
