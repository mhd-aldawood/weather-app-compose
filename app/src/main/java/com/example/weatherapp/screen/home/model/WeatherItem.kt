package com.example.weatherapp.screen.home.model

import com.example.weatherapp.R

data class WeatherItem(val dayText:String, val backgroundImage:BackgroundImage= BackgroundImage.SUNNY, val temp:String="66", val icon:Int=0)
enum class BackgroundImage(val icon:Int){
    SUNNY(R.drawable.sunny),
    CLOUDY(R.drawable.cloudy),
    FOREST(R.drawable.forest),
    RAINY(R.drawable.rainy);
    companion object {
        fun from(main: String?): BackgroundImage {
            return when (main?.lowercase()) {
                "clear" -> SUNNY
                "clouds" -> CLOUDY
                "rain" -> RAINY
                else -> FOREST
            }
        }
    }}
