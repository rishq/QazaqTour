package com.qazaqtour.app.core.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Header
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
    val geometry: OsrmGeometry? = null,
    val legs: List<OsrmLeg> = emptyList()
)

@Serializable
data class OsrmLeg(val steps: List<OsrmStep> = emptyList())

@Serializable
data class OsrmStep(
    val distance: Double = 0.0,
    val name: String = "",
    val maneuver: OsrmManeuver = OsrmManeuver()
)

@Serializable
data class OsrmManeuver(
    val type: String = "",
    val modifier: String? = null,
    val exit: Int? = null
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
 * FOSSGIS OSRM routing (one server per travel mode, fair-use policy) plus Open-Meteo elevation (both keyless).
 */
interface RoutingApi {
    @GET("routed-{server}/route/v1/driving/{coordinates}")
    suspend fun route(
        @Path("server") server: String,
        @Path("coordinates", encoded = true) coordinates: String,
        @Query("overview") overview: String = "full",
        @Query("geometries") geometries: String = "geojson",
        @Query("steps") steps: Boolean = true,
        @Header("User-Agent") userAgent: String = "QazaqTour/1.0"
    ): OsrmResponse

    @GET("https://api.open-meteo.com/v1/elevation")
    suspend fun elevation(
        @Query("latitude") latitudes: String,
        @Query("longitude") longitudes: String
    ): ElevationResponse
}
