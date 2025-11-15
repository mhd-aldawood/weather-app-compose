package com.example.weatherapp.repo

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class Sys (

  @SerialName("pod" ) var pod : String? = null

)