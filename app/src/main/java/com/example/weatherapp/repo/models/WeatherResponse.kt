package com.example.weatherapp.repo

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class WeatherResponse(

    var cod: String? = null,
    var message: Int? = null,
    var cnt: Int? = null,
    @SerialName("list") var weatherInfo: List<ForecastItem> = listOf(),
    var city: City? = City()

)