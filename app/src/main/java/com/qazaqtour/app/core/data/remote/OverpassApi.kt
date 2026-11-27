package com.qazaqtour.app.core.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query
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

@Serializable
data class NominatimPlace(
    @kotlinx.serialization.SerialName("place_id") val placeId: Long,
    val lat: String,
    val lon: String,
    val name: String = "",
    @kotlinx.serialization.SerialName("display_name") val displayName: String = ""
)

/**
 * Live OpenStreetMap Overpass & Nominatim API client to fetch real national park POIs
 * and rapidly discover new hiking locations in Kazakhstan regions.
 */
interface OverpassApi {
    @FormUrlEncoded
    @POST("api/interpreter")
    suspend fun queryPois(@Field("data") query: String): OverpassResponse

    @FormUrlEncoded
    @POST
    suspend fun queryPoisAtUrl(@Url url: String, @Field("data") query: String): OverpassResponse

    @GET("https://nominatim.openstreetmap.org/search")
    suspend fun searchPlaces(
        @Query("q") query: String,
        @Query("format") format: String = "json",
        @Query("limit") limit: Int = 6,
        @Query("countrycodes") countryCodes: String = "kz",
        @Query("accept-language") lang: String = "ru",
        @Header("User-Agent") userAgent: String = "QazaqTour/1.0"
    ): List<NominatimPlace>
}
