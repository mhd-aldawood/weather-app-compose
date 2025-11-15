package com.example.weatherapp.repo

import com.example.weatherapp.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.URLProtocol
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.Json
import javax.inject.Inject

//
class ApiServiceImpl @Inject constructor(private val httpClient: HttpClient) : ApiService {
    private val json = Json { ignoreUnknownKeys = true } // Ignore unknown fields

    override suspend fun getFiveDaysWeatherInfo(
        lat: String,
        lon: String
    ): Flow<WeatherResponse> =flow{
        try {
            val responseBody: WeatherResponse  = httpClient.get(BuildConfig.BASE_URL) {
                url {
                    protocol = URLProtocol.HTTPS
                    parameters.append("lat", lat)
                    parameters.append("lon", lon)
                    parameters.append("appid", BuildConfig.API_KEY)
                    parameters.append("units", "Kelvin")  // or "metric" / "imperial"
                }
            }.body()
            emit(responseBody)
        }catch (e:Exception){
            e.printStackTrace()
        }
    }
}