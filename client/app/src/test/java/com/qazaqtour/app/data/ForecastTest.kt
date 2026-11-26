package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ForecastTest {
    @Test
    fun forecastHasThreeDaysWithDayWarmerThanNight() {
        val place = PlaceRepository().byId("kolsai")!!
        val forecast = forecastFor(place)

        assertEquals(
            listOf("Сегодня", "Завтра", "Послезавтра"),
            forecast.map { it.label },
        )
        assertTrue(forecast.all { it.day > it.night })
    }

    @Test
    fun unknownCategoryFallsBackToMildClimate() {
        val place = PlaceRepository().byId("kolsai")!!.copy(category = "Неизвестно")
        assertEquals(22, forecastFor(place).first().day)
    }
}
