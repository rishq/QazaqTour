package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceFilterTest {
    private val places = PlaceRepository().all()

    @Test
    fun emptyQueryAndCategoryReturnsAll() {
        assertEquals(places.size, filterPlaces(places, "", null).size)
    }

    @Test
    fun queryMatchesNameIgnoringCase() {
        val result = filterPlaces(places, "кольсай", null)
        assertEquals(listOf("kolsai"), result.map { it.id })
    }

    @Test
    fun categoryFiltersPlaces() {
        val result = filterPlaces(places, "", "История")
        assertEquals(listOf("tamgaly"), result.map { it.id })
    }

    @Test
    fun queryMatchesTag() {
        val result = filterPlaces(places, "ЮНЕСКО", null)
        assertEquals(listOf("tamgaly"), result.map { it.id })
    }

    @Test
    fun unknownQueryReturnsEmpty() {
        assertTrue(filterPlaces(places, "Марс", null).isEmpty())
    }
}
