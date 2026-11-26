package com.qazaqtour.app.core.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.Url

@Serializable
data class OverpassResponse(
    val elements: List<OverpassElement> = emptyList()
)

@Serializable
data class OverpassLatLon(
    val lat: Double,
    val lon: Double
)

@Serializable
data class OverpassElement(
    val id: Long,
    val lat: Double? = null,
    val lon: Double? = null,
    val center: OverpassLatLon? = null,
    val geometry: List<OverpassLatLon> = emptyList(),
    val tags: Map<String, String> = emptyMap()
)

/**
 * Live OpenStreetMap Overpass API client to fetch real national park POIs
 * and discover new hiking trails in Kazakhstan regions.
 */
interface OverpassApi {
    @FormUrlEncoded
    @POST("api/interpreter")
    suspend fun queryPois(@Field("data") query: String): OverpassResponse

    @FormUrlEncoded
    @POST
    suspend fun queryPoisAtUrl(@Url url: String, @Field("data") query: String): OverpassResponse
}
