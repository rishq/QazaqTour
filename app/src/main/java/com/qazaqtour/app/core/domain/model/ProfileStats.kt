package com.qazaqtour.app.core.domain.model

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

enum class StatsPeriod {
    ALL_TIME,
    THIS_YEAR,
    THIS_MONTH
}

fun periodStartMillis(
    period: StatsPeriod,
    nowMillis: Long = System.currentTimeMillis(),
    zoneId: ZoneId = ZoneId.systemDefault()
): Long {
    if (period == StatsPeriod.ALL_TIME) return 0L

    val localDate = Instant.ofEpochMilli(nowMillis).atZone(zoneId).toLocalDate()
    val targetDate = when (period) {
        StatsPeriod.ALL_TIME -> return 0L
        StatsPeriod.THIS_YEAR -> LocalDate.of(localDate.year, 1, 1)
        StatsPeriod.THIS_MONTH -> LocalDate.of(localDate.year, localDate.monthValue, 1)
    }

    return targetDate.atStartOfDay(zoneId).toInstant().toEpochMilli()
}

data class ProfileStats(
    val activitiesCount: Int = 0,
    val totalDistanceKm: Double = 0.0,
    val totalElevationGainMeters: Int = 0,
    val totalMovingTimeSeconds: Long = 0L,
    val longestActivityKm: Double = 0.0,
    val maxAltitudeMeters: Double? = null,
    val uniqueTrailsCompleted: Int = 0
)
