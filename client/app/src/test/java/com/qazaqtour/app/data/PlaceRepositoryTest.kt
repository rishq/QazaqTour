package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceRepositoryTest {
    private val repository = PlaceRepository()

    @Test
    fun repositoryContainsKolsai() {
        assertTrue(repository.all().any { it.name == "Кольсайские озёра" })
    }

    @Test
    fun byIdReturnsKolsai() {
        val place = repository.byId("kolsai")
        assertNotNull(place)
        assertEquals("Кольсайские озёра", place!!.name)
    }

    @Test
    fun demoHasSixPlaces() {
        assertEquals(6, repository.all().size)
    }

    @Test
    fun cardFieldsArePresent() {
        val place = repository.byId("kolsai")!!
        val fields = listOf(
            place.region,
            place.category,
            place.description,
            place.driveTime,
            place.bestSeason,
            place.howToGet,
            place.withoutCar,
            place.entranceFee,
            place.parking,
            place.toilets,
            place.activities,
            place.weather,
            place.source,
            place.photoCredit,
        )
        assertTrue(fields.all { it.isNotBlank() })
        assertTrue(place.tags.isNotEmpty())
    }
}
