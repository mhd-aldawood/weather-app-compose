package com.example.weatherapp

import com.example.weatherapp.repo.ApiService
import com.example.weatherapp.repo.City
import com.example.weatherapp.repo.WeatherResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FakeApiService(
    private val response: WeatherResponse
) : ApiService {

    override suspend fun getFiveDaysWeatherInfo(
        lat: String,
        lon: String
    ): Flow<WeatherResponse> {
        return flow {
            emit(
                WeatherResponse(
                    cod = "200",
                    message = 0,
                    cnt = 1,
                    weatherInfo = listOf(), // irrelevant
                    city = City()
                )
            )
        }    }
}