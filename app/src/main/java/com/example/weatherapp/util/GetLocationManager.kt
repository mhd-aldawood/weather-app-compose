package com.example.weatherapp.util

import android.content.Context
import android.location.LocationManager
import androidx.compose.ui.contentcapture.ContentCaptureManager
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resumeWithException

class GetLocationManager @Inject constructor(
    private val appLocationManager: AppLocationManager
) : LocationProvider {

    @Throws(SecurityException::class)
    override suspend fun getCurrentLocation(): Pair<Double, Double>? =
        appLocationManager.getCurrentLocation()
}