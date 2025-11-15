package com.example.weatherapp.util

import android.content.Context
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class AppLocationManager(private val context: Context) {

    private val fusedClient = LocationServices.getFusedLocationProviderClient(context)

    @Throws(SecurityException::class)
    suspend fun getCurrentLocation(): Pair<Double, Double>? =
        suspendCancellableCoroutine { cont ->

            try {
                fusedClient.lastLocation
                    .addOnSuccessListener { loc ->
                        if (loc != null)
                            cont.resume(loc.latitude to loc.longitude)
                        else
                            cont.resume(null)
                    }
                    .addOnFailureListener { cont.resume(null) }
            } catch (e: SecurityException) {
                cont.resumeWithException(e)
            }
        }
}
