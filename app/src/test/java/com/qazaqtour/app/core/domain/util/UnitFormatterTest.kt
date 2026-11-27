package com.qazaqtour.app.core.domain.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class UnitFormatterTest {

    @Test
    fun `metric distance under 1km formats in meters and above in km`() {
        val formatter = UnitFormatter(UnitSystem.METRIC, Locale.US)

        val subKm = formatter.formatDistance(0.95) // 950m
        assertEquals("950", subKm.formattedNumber)
        assertEquals(UnitType.M, subKm.unitType)

        val multiKm = formatter.formatDistance(12.34)
        assertEquals("12.3", multiKm.formattedNumber)
        assertEquals(UnitType.KM, multiKm.unitType)
    }

    @Test
    fun `imperial distance converts kilometers to miles`() {
        val formatter = UnitFormatter(UnitSystem.IMPERIAL, Locale.US)

        // 1.609344 km = 1.0 mile
        val oneMile = formatter.formatDistance(1.609344)
        assertEquals("1.0", oneMile.formattedNumber)
        assertEquals(UnitType.MI, oneMile.unitType)

        // 10 km = 6.2 miles
        val tenKm = formatter.formatDistance(10.0)
        assertEquals("6.2", tenKm.formattedNumber)
    }

    @Test
    fun `metric elevation in meters and imperial in feet`() {
        val metric = UnitFormatter(UnitSystem.METRIC, Locale.US)
        val imperial = UnitFormatter(UnitSystem.IMPERIAL, Locale.US)

        val mResult = metric.formatElevation(1000.0)
        assertEquals("1000", mResult.formattedNumber)
        assertEquals(UnitType.M, mResult.unitType)

        // 1000m * 3.28084 = 3281 ft
        val ftResult = imperial.formatElevation(1000.0)
        assertEquals("3281", ftResult.formattedNumber)
        assertEquals(UnitType.FT, ftResult.unitType)
    }

    @Test
    fun `speed and pace formatting`() {
        val metric = UnitFormatter(UnitSystem.METRIC, Locale.US)
        val imperial = UnitFormatter(UnitSystem.IMPERIAL, Locale.US)

        // 5.0 m/s = 18.0 km/h = 11.2 mph
        val metricSpeed = metric.formatSpeed(5.0)
        assertEquals("18.0", metricSpeed.formattedNumber)
        assertEquals(UnitType.KMH, metricSpeed.unitType)

        val imperialSpeed = imperial.formatSpeed(5.0)
        assertEquals("11.2", imperialSpeed.formattedNumber)
        assertEquals(UnitType.MPH, imperialSpeed.unitType)

        // 2.7778 m/s = 10 km/h -> 6:00 min/km
        val pace = metric.formatPace(2.7778)
        assertEquals("6:00", pace.formattedNumber)
        assertEquals(UnitType.MIN_PER_KM, pace.unitType)
    }

    @Test
    fun `duration formatting at thresholds 59s 60s 3599s 3600s`() {
        val formatter = UnitFormatter()

        val sec59 = formatter.formatDuration(59)
        assertEquals(59, sec59.seconds)
        assertEquals(UnitType.SEC, sec59.unitType)

        val sec60 = formatter.formatDuration(60)
        assertEquals(1, sec60.minutes)
        assertEquals(UnitType.MIN, sec60.unitType)

        val sec3599 = formatter.formatDuration(3599)
        assertEquals(59, sec3599.minutes)
        assertEquals(UnitType.MIN, sec3599.unitType)

        val sec3600 = formatter.formatDuration(3600)
        assertEquals(1, sec3600.hours)
        assertEquals(0, sec3600.minutes)
        assertEquals(UnitType.H_MIN, sec3600.unitType)
    }

    @Test
    fun `locale decimal separators are respected`() {
        val ruFormatter = UnitFormatter(UnitSystem.METRIC, Locale("ru", "RU"))
        val enFormatter = UnitFormatter(UnitSystem.METRIC, Locale("en", "US"))

        val ruFormatted = ruFormatter.formatDistance(12.5)
        val enFormatted = enFormatter.formatDistance(12.5)

        // RU uses comma, EN uses dot
        assertTrue("RU should format with comma", ruFormatted.formattedNumber.contains(","))
        assertTrue("EN should format with dot", enFormatted.formattedNumber.contains("."))
    }
}
