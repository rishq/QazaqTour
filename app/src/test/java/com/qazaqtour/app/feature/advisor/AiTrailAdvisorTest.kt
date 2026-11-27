package com.qazaqtour.app.feature.advisor

import com.qazaqtour.app.core.data.remote.GeminiApi
import com.qazaqtour.app.core.data.remote.GeminiContent
import com.qazaqtour.app.core.data.remote.GeminiPart
import com.qazaqtour.app.core.data.remote.GeminiRequest
import com.qazaqtour.app.core.data.remote.GeminiResponse
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying AI Trail Advisor RAG context formatting and offline fallback logic.
 */
class AiTrailAdvisorTest {

    private val testCatalog = listOf(
        Trail(
            id = "test-bao",
            name = "Большое Алматинское Озеро",
            region = Region.ALMATY,
            difficulty = Difficulty.MODERATE,
            distanceKm = 14.5,
            elevationGainMeters = 980,
            durationMinutes = 320,
            description = "Высокогорное озеро",
            imageResName = "bao",
            gpxAssetPath = "gpx/bao.gpx",
            infrastructure = ParkInfrastructure(false, true, true, 500, true)
        ),
        Trail(
            id = "test-burabay",
            name = "Скала Окжетпес",
            region = Region.BURABAY,
            difficulty = Difficulty.EASY,
            distanceKm = 5.0,
            elevationGainMeters = 80,
            durationMinutes = 90,
            description = "Боровое, легкая прогулка",
            imageResName = "burabay",
            gpxAssetPath = "gpx/burabay.gpx",
            infrastructure = ParkInfrastructure(true, true, true, 350, true)
        )
    )

    private val mockApi = object : GeminiApi {
        override suspend fun generateContent(apiKey: String, body: GeminiRequest): GeminiResponse {
            return GeminiResponse()
        }
    }

    @Test
    fun `recommend should trigger offline fallback when API key is blank`() = runBlocking {
        val advisor = AiTrailAdvisor(api = mockApi, apiKey = "")
        val result = advisor.recommend("Покажи Алматы", testCatalog)

        assertTrue(result.isSuccess)
        val response = result.getOrNull()
        assertTrue("Should be offline", response?.isOffline == true)
        val text = response?.text.orEmpty()
        assertTrue("Should recommend matching trail", text.contains("Большое Алматинское Озеро"))
    }

    @Test
    fun `recommend offline fallback should match Burabay when queried`() = runBlocking {
        val advisor = AiTrailAdvisor(api = mockApi, apiKey = "")
        val result = advisor.recommend("Бурабай", testCatalog)

        assertTrue(result.isSuccess)
        val response = result.getOrNull()
        assertTrue("Should be offline", response?.isOffline == true)
        val text = response?.text.orEmpty()
        assertTrue("Should recommend Burabay trail", text.contains("Скала Окжетпес"))
    }
}
