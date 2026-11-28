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
import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.remote.WeatherApi
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import org.koin.compose.koinInject
import java.util.Calendar
import kotlin.math.roundToInt
import kotlinx.coroutines.CancellationException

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
    val isImperial = LocalUnitSystem.current == UnitSystem.IMPERIAL
    val toFahrenheit = { celsius: Int -> (celsius * 9.0 / 5.0 + 32.0).roundToInt() }
    val temperatureText = if (isImperial) {
        stringResource(R.string.weather_temp_f, toFahrenheit(weather.tempCelsius))
    } else {
        "${weather.tempCelsius}°C"
    }
    val feelsLikeText = if (isImperial) {
        stringResource(R.string.weather_feels_like_f, toFahrenheit(weather.feelsLike))
    } else {
        stringResource(R.string.weather_feels_like, weather.feelsLike)
    }
    val windText = if (isImperial) {
        stringResource(R.string.weather_wind_mph, (weather.windKmH * 0.621371).roundToInt())
    } else {
        stringResource(R.string.weather_wind, weather.windKmH)
    }

    LaunchedEffect(latitude, longitude, elevationMeters) {
        val dto = try {
            weatherApi.getCurrentWeather(latitude, longitude).current
        } catch (exception: CancellationException) {
            throw exception
        } catch (_: Throwable) {
            null
        }
        if (dto != null) {
                val (emoji, conditionRes) = mapWmoCode(dto.weatherCode)
                val temp = dto.temperature2m.roundToInt()
                val feels = dto.apparentTemperature.roundToInt()
                val wind = dto.windSpeed10m.roundToInt()
                val warningRes = buildWarning(temp, elevationMeters, wind)
                weather = TrailWeather(
                    emoji = emoji,
                    conditionRes = conditionRes,
                    tempCelsius = temp,
                    feelsLike = feels,
                    windKmH = wind,
                    isLive = true,
                    warningRes = warningRes
                )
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
                    text = stringResource(R.string.weather_title),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (weather.isLive) stringResource(R.string.weather_live_source) else stringResource(R.string.weather_offline_estimate),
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
                    Text(stringResource(weather.conditionRes), fontSize = 12.sp, color = TextMuted)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(temperatureText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text(feelsLikeText, fontSize = 11.sp, color = TextMuted)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(windText, fontSize = 13.sp)
                    Text(regionName, fontSize = 11.sp, color = TextMuted)
                }
            }

            weather.warningRes?.let { warningRes ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(warningRes),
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
    @StringRes val conditionRes: Int,
    val tempCelsius: Int,
    val feelsLike: Int,
    val windKmH: Int,
    val isLive: Boolean,
    @StringRes val warningRes: Int?
)

private fun mapWmoCode(code: Int): Pair<String, Int> = when (code) {
    0 -> "☀️" to R.string.weather_condition_clear
    1, 2 -> "🌤️" to R.string.weather_condition_partly_cloudy
    3 -> "☁️" to R.string.weather_condition_cloudy
    45, 48 -> "🌫️" to R.string.weather_condition_fog
    51, 53, 55, 61, 63, 65 -> "🌧️" to R.string.weather_condition_rain
    71, 73, 75, 77, 85, 86 -> "❄️" to R.string.weather_condition_snow
    95, 96, 99 -> "⛈️" to R.string.weather_condition_thunderstorm
    else -> "⛅" to R.string.weather_condition_variable
}

private fun buildWarning(temp: Int, elevationMeters: Int, wind: Int): Int? = when {
    temp < -5 -> R.string.weather_warning_cold
    elevationMeters > 3000 -> R.string.weather_warning_altitude
    wind > 20 -> R.string.weather_warning_wind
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
    val (emoji, conditionRes) = when {
        month in 11..12 || month in 1..3 -> "❄️" to R.string.weather_condition_snow
        month in 6..8 -> "☀️" to R.string.weather_condition_clear
        else -> "⛅" to R.string.weather_condition_variable
    }
    return TrailWeather(emoji, conditionRes, temp, feelsLike, wind, isLive = false, warningRes = buildWarning(temp, elevationMeters, wind))
}
