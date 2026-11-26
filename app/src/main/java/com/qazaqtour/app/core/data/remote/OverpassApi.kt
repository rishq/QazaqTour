package com.qazaqtour.app.core.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

@Serializable
data class OverpassResponse(
    val elements: List<OverpassElement> = emptyList()
)

@Serializable
data class OverpassElement(
    val id: Long,
    val lat: Double? = null,
    val lon: Double? = null,
    val tags: Map<String, String> = emptyMap()
)

/**
 * Live OpenStreetMap Overpass API client to fetch real national park POIs
 * (springs/water, toilets, viewpoints, peaks) around any trailhead.
 */
interface OverpassApi {
    @FormUrlEncoded
    @POST("api/interpreter")
    suspend fun queryPois(@Field("data") query: String): OverpassResponse
}
