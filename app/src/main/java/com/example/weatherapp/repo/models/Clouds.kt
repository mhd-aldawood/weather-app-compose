package com.example.weatherapp.repo

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class Clouds(

    var all: Int? = null

)