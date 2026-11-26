package com.qazaqtour.app.ui.place

import com.qazaqtour.app.data.PlaceRepository
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceCardContentTest {
    @Test
    fun cardHasAllTripSections() {
        val place = PlaceRepository().byId("kolsai")!!
        val sections = cardSections(place)

        val expected = listOf(
            "Как добраться",
            "Без машины",
            "Вход",
            "Парковка",
            "Туалеты",
            "Развлечения",
            "Погода",
            "Источник",
        )
        assertTrue(expected.all { sections.containsKey(it) })
        assertTrue(expected.all { !sections[it].isNullOrBlank() })
    }
}
