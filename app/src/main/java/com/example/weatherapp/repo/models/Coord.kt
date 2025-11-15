package com.example.weatherapp.repo

import kotlinx.serialization.SerialName


@kotlinx.serialization.Serializable
data class Coord (

 var lat : Double? = null,
 var lon : Double? = null

)