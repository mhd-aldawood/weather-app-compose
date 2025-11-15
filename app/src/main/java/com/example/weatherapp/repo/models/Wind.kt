package com.example.weatherapp.repo

import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class Wind(

    var speed: Double? = null,
    var deg: Int? = null,
    var gust: Double? = null

)