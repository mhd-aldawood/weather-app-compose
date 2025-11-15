package com.example.weatherapp.repo

import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class Weather(

    var id: Int? = null,
    var main: String? = null,
    var description: String? = null,
    var icon: String? = null

)