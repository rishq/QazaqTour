package com.qazaqtour.app.feature.tracker

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GoogleApiAvailability
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

/**
 * High-accuracy fixes on the main thread: FusedLocationProvider, or the platform GPS provider
 * on devices without Google Play services. Call the returned function to stop.
 */
@SuppressLint("MissingPermission")
internal fun requestDeviceLocation(
    context: Context,
    intervalMillis: Long,
    minIntervalMillis: Long,
    minDistanceMeters: Float,
    onFix: (Location) -> Unit
): () -> Unit {
    val playServices = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == ConnectionResult.SUCCESS
    if (playServices) {
        val client = LocationServices.getFusedLocationProviderClient(context)
        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, intervalMillis)
            .setMinUpdateIntervalMillis(minIntervalMillis)
            .setMinUpdateDistanceMeters(minDistanceMeters)
            .build()
        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.locations.forEach(onFix)
            }
        }
        runCatching { client.requestLocationUpdates(request, callback, Looper.getMainLooper()) }
        return { client.removeLocationUpdates(callback) }
    }

    val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    val listener = object : LocationListener {
        override fun onLocationChanged(location: Location) = onFix(location)

        // Abstract before API 30; leaving them out crashes on older devices.
        @Deprecated("Deprecated in Java")
        override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) = Unit
        override fun onProviderEnabled(provider: String) = Unit
        override fun onProviderDisabled(provider: String) = Unit
    }
    // Fails on devices with no GPS hardware or without permission; the UI keeps "searching".
    runCatching {
        manager.requestLocationUpdates(
            LocationManager.GPS_PROVIDER, intervalMillis, minDistanceMeters, listener, Looper.getMainLooper()
        )
    }
    return { manager.removeUpdates(listener) }
}
