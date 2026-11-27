package com.qazaqtour.app.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.util.UnitFormatter
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.domain.util.UnitType
import java.util.Locale

/** Current measurement system, provided once at the app root from user preferences. */
val LocalUnitSystem = staticCompositionLocalOf { UnitSystem.METRIC }

private fun UnitType.labelRes(): Int = when (this) {
    UnitType.KM -> R.string.unit_km
    UnitType.M -> R.string.unit_m
    UnitType.MI -> R.string.unit_mi
    UnitType.FT -> R.string.unit_ft
    UnitType.KMH -> R.string.unit_kmh
    UnitType.MPH -> R.string.unit_mph
    UnitType.MIN_PER_KM -> R.string.unit_min_per_km
    UnitType.MIN_PER_MI -> R.string.unit_min_per_mi
    UnitType.H_MIN -> R.string.unit_h
    UnitType.MIN -> R.string.unit_min
    UnitType.SEC -> R.string.unit_sec
}

@Composable
private fun rememberUnitFormatter(): UnitFormatter {
    val unitSystem = LocalUnitSystem.current
    return remember(unitSystem) { UnitFormatter(unitSystem, Locale.getDefault()) }
}

@Composable
fun formatDistanceKm(distanceKm: Double): String {
    val value = rememberUnitFormatter().formatDistance(distanceKm)
    return "${value.formattedNumber} ${stringResource(value.unitType.labelRes())}"
}

@Composable
fun formatElevationMeters(elevationMeters: Double): String {
    val value = rememberUnitFormatter().formatElevation(elevationMeters)
    return "${value.formattedNumber} ${stringResource(value.unitType.labelRes())}"
}

@Composable
fun formatElevationGain(elevationGainMeters: Int): String {
    val value = rememberUnitFormatter().formatElevationGain(elevationGainMeters)
    return "+${value.formattedNumber} ${stringResource(value.unitType.labelRes())}"
}
