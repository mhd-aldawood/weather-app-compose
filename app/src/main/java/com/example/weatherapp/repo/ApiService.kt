package com.example.weatherapp.repo

import kotlinx.coroutines.flow.Flow

interface ApiService {
   suspend fun getFiveDaysWeatherInfo(lat:String, lon:String): Flow<WeatherResponse>

}