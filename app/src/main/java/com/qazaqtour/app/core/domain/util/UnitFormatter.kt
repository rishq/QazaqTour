package com.qazaqtour.app.core.domain.util

import java.util.Locale
import kotlin.math.roundToInt

enum class UnitSystem {
    METRIC,
    IMPERIAL;

    companion object {
        fun fromString(value: String): UnitSystem = when (value.lowercase()) {
            "imperial" -> IMPERIAL
            else -> METRIC
        }
    }
}

enum class UnitType {
    KM,
    M,
    MI,
    FT,
    KMH,
    MPH,
    MIN_PER_KM,
    MIN_PER_MI,
    H_MIN,
    MIN,
    SEC
}

data class FormattedValue(
    val formattedNumber: String,
    val unitType: UnitType
)

data class FormattedDuration(
    val hours: Int? = null,
    val minutes: Int = 0,
    val seconds: Int? = null,
    val unitType: UnitType
)

class UnitFormatter(
    private val unitSystem: UnitSystem = UnitSystem.METRIC,
    private val locale: Locale = Locale.getDefault()
) {

    fun formatDistance(distanceKm: Double): FormattedValue {
        return if (unitSystem == UnitSystem.METRIC) {
            if (distanceKm < 1.0) {
                val meters = (distanceKm * 1000.0).roundToInt()
                FormattedValue(String.format(locale, "%d", meters), UnitType.M)
            } else {
                FormattedValue(String.format(locale, "%.1f", distanceKm), UnitType.KM)
            }
        } else {
            val miles = distanceKm * 0.621371192
            FormattedValue(String.format(locale, "%.1f", miles), UnitType.MI)
        }
    }

    fun formatElevation(elevationMeters: Double): FormattedValue {
        return if (unitSystem == UnitSystem.METRIC) {
            val rounded = elevationMeters.roundToInt()
            FormattedValue(String.format(locale, "%d", rounded), UnitType.M)
        } else {
            val feet = (elevationMeters * 3.280839895).roundToInt()
            FormattedValue(String.format(locale, "%d", feet), UnitType.FT)
        }
    }

    fun formatElevationGain(elevationGainMeters: Int): FormattedValue {
        return formatElevation(elevationGainMeters.toDouble())
    }

    fun formatSpeed(speedMps: Double): FormattedValue {
        return if (unitSystem == UnitSystem.METRIC) {
            val kmh = speedMps * 3.6
            FormattedValue(String.format(locale, "%.1f", kmh), UnitType.KMH)
        } else {
            val mph = speedMps * 2.23693629
            FormattedValue(String.format(locale, "%.1f", mph), UnitType.MPH)
        }
    }

    fun formatPace(speedMps: Double): FormattedValue {
        if (speedMps <= 0.05) {
            val placeholder = "--:--"
            return FormattedValue(placeholder, if (unitSystem == UnitSystem.METRIC) UnitType.MIN_PER_KM else UnitType.MIN_PER_MI)
        }

        return if (unitSystem == UnitSystem.METRIC) {
            val secondsPerKm = (1000.0 / speedMps).roundToInt()
            val minutes = secondsPerKm / 60
            val seconds = secondsPerKm % 60
            FormattedValue(String.format(locale, "%d:%02d", minutes, seconds), UnitType.MIN_PER_KM)
        } else {
            val secondsPerMile = (1609.344 / speedMps).roundToInt()
            val minutes = secondsPerMile / 60
            val seconds = secondsPerMile % 60
            FormattedValue(String.format(locale, "%d:%02d", minutes, seconds), UnitType.MIN_PER_MI)
        }
    }

    fun formatDuration(totalSeconds: Long): FormattedDuration {
        val safeSeconds = if (totalSeconds < 0) 0L else totalSeconds
        return when {
            safeSeconds < 60 -> {
                FormattedDuration(seconds = safeSeconds.toInt(), unitType = UnitType.SEC)
            }
            safeSeconds < 3600 -> {
                val mins = (safeSeconds / 60).toInt()
                FormattedDuration(minutes = mins, unitType = UnitType.MIN)
            }
            else -> {
                val hours = (safeSeconds / 3600).toInt()
                val mins = ((safeSeconds % 3600) / 60).toInt()
                FormattedDuration(hours = hours, minutes = mins, unitType = UnitType.H_MIN)
            }
        }
    }
}
