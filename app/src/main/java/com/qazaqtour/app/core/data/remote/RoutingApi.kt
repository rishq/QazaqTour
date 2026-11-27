package com.qazaqtour.app.core.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

@Serializable
data class OsrmResponse(
    val code: String = "",
    val message: String? = null,
    val routes: List<OsrmRoute> = emptyList()
)

@Serializable
data class OsrmRoute(
    val distance: Double = 0.0,
    val duration: Double = 0.0,
    val geometry: OsrmGeometry? = null
)

@Serializable
data class OsrmGeometry(
    val coordinates: List<List<Double>> = emptyList()
)

@Serializable
data class ElevationResponse(
    val elevation: List<Double> = emptyList()
)

/**
 * Free OSRM demo routing plus Open-Meteo elevation (both keyless).
 */
interface RoutingApi {
    @GET("route/v1/{profile}/{coordinates}")
    suspend fun route(
        @Path("profile") profile: String,
        @Path("coordinates", encoded = true) coordinates: String,
        @Query("overview") overview: String = "full",
        @Query("geometries") geometries: String = "geojson",
        @Query("steps") steps: Boolean = false
    ): OsrmResponse

    @GET("https://api.open-meteo.com/v1/elevation")
    suspend fun elevation(
        @Query("latitude") latitudes: String,
        @Query("longitude") longitudes: String
    ): ElevationResponse
}
