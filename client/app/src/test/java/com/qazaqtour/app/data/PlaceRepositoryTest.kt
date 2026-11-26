package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceRepositoryTest {
    private val repository = PlaceRepository()

    @Test
    fun repositoryContainsKolsai() {
        assertTrue(repository.all().any { it.name == "Кольсай" })
    }

    @Test
    fun byIdReturnsKolsai() {
        val place = repository.byId("kolsai")
        assertNotNull(place)
        assertEquals("Кольсай", place!!.name)
    }

    @Test
    fun cardFieldsArePresent() {
        val place = repository.byId("kolsai")!!
        val fields = listOf(
            place.howToGet,
            place.withoutCar,
            place.entranceFee,
            place.parking,
            place.toilets,
            place.activities,
            place.weather,
            place.source,
        )
        assertTrue(fields.all { it.isNotBlank() })
    }
}
