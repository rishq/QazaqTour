package com.qazaqtour.app.ui.place

import com.qazaqtour.app.data.PlaceRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceCardContentTest {
    @Test
    fun cardHasAllOnSiteSections() {
        val place = PlaceRepository().byId("kolsai")!!
        val sections = cardSections(place)

        val expected = listOf(
            "Вход",
            "Парковка",
            "Туалеты",
            "Развлечения",
            "Климат",
        )
        assertTrue(expected.all { sections.containsKey(it) })
        assertTrue(expected.all { !sections[it].isNullOrBlank() })
    }

    @Test
    fun blankFieldsShowNoDataPlaceholder() {
        val base = PlaceRepository().byId("kolsai")!!
        val blank = base.copy(
            entranceFee = "",
            toilets = "",
            weather = "",
        )
        val sections = cardSections(blank)

        assertEquals("нет данных", sections["Вход"])
        assertEquals("нет данных", sections["Туалеты"])
        assertEquals("нет данных", sections["Климат"])
    }
}
