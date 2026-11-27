package com.qazaqtour.app.core.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class StatsPeriodTest {

    private val almatyZone = ZoneId.of("Asia/Almaty")
    private val utcZone = ZoneId.of("UTC")

    @Test
    fun `ALL_TIME always returns 0`() {
        val now = System.currentTimeMillis()
        assertEquals(0L, periodStartMillis(StatsPeriod.ALL_TIME, now, almatyZone))
        assertEquals(0L, periodStartMillis(StatsPeriod.ALL_TIME, now, utcZone))
    }

    @Test
    fun `THIS_MONTH starts on 1st of current month at midnight`() {
        // 2026-07-15 14:30 in Almaty
        val instant = LocalDate.of(2026, 7, 15).atTime(14, 30).atZone(almatyZone).toInstant()
        val expectedStart = LocalDate.of(2026, 7, 1).atStartOfDay(almatyZone).toInstant().toEpochMilli()

        val actual = periodStartMillis(StatsPeriod.THIS_MONTH, instant.toEpochMilli(), almatyZone)
        assertEquals(expectedStart, actual)
    }

    @Test
    fun `THIS_YEAR starts on Jan 1st at midnight`() {
        // 2026-11-27 in UTC
        val instant = LocalDate.of(2026, 11, 27).atTime(12, 0).atZone(utcZone).toInstant()
        val expectedStart = LocalDate.of(2026, 1, 1).atStartOfDay(utcZone).toInstant().toEpochMilli()

        val actual = periodStartMillis(StatsPeriod.THIS_YEAR, instant.toEpochMilli(), utcZone)
        assertEquals(expectedStart, actual)
    }

    @Test
    fun `end of year boundary Dec 31st resolves to Jan 1st of same year`() {
        val instant = LocalDate.of(2026, 12, 31).atTime(23, 59).atZone(almatyZone).toInstant()
        val expectedYearStart = LocalDate.of(2026, 1, 1).atStartOfDay(almatyZone).toInstant().toEpochMilli()
        val expectedMonthStart = LocalDate.of(2026, 12, 1).atStartOfDay(almatyZone).toInstant().toEpochMilli()

        assertEquals(expectedYearStart, periodStartMillis(StatsPeriod.THIS_YEAR, instant.toEpochMilli(), almatyZone))
        assertEquals(expectedMonthStart, periodStartMillis(StatsPeriod.THIS_MONTH, instant.toEpochMilli(), almatyZone))
    }

    @Test
    fun `leap year February 29th resolves properly`() {
        // 2024 is a leap year
        val instant = LocalDate.of(2024, 2, 29).atTime(10, 0).atZone(almatyZone).toInstant()
        val expectedMonthStart = LocalDate.of(2024, 2, 1).atStartOfDay(almatyZone).toInstant().toEpochMilli()

        assertEquals(expectedMonthStart, periodStartMillis(StatsPeriod.THIS_MONTH, instant.toEpochMilli(), almatyZone))
    }
}
