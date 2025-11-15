package com.example.weatherapp.core

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.weatherapp.repo.WeatherResponse
import com.example.weatherapp.screen.home.model.BackgroundImage
import com.example.weatherapp.screen.home.model.WeatherItem
import com.example.weatherapp.util.ImageLoader
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale
import kotlin.math.roundToInt

@RequiresApi(Build.VERSION_CODES.O)
fun WeatherResponse.toDailyWeather(): List<WeatherItem> {

    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    val nowTime = LocalTime.now()
    val nowMinutes = nowTime.hour * 60 + nowTime.minute

    return this.weatherInfo
        .filter { !it.dtTxt.isNullOrBlank() }
        .groupBy { item ->
            // Parse full date-time -> LocalDate
            val dateTime = LocalDateTime.parse(item.dtTxt, inputFormatter)
            dateTime.toLocalDate()
        }
        .toSortedMap()
        .map { (localDate, itemsForDay) ->

            val closestItem = itemsForDay.minBy { item ->
                val time = LocalDateTime.parse(item.dtTxt, inputFormatter).toLocalTime()
                val minutes = time.hour * 60 + time.minute
                kotlin.math.abs(minutes - nowMinutes)
            }

            val tempKelvin = closestItem.main?.temp ?: 0.0
            val tempCelsius = tempKelvin - 273.15
            val tempText = "${tempCelsius.roundToInt()}"

            val dayName = localDate.dayOfWeek
                .getDisplayName(TextStyle.SHORT, Locale.ENGLISH)

            val mainWeather = closestItem.weather.firstOrNull()?.main ?: ""
            val weatherId = closestItem.weather.firstOrNull()?.id ?: 800

            WeatherItem(
                dayText = dayName,
                temp = tempText,
                backgroundImage = BackgroundImage.from(mainWeather),
                icon = ImageLoader.getIcon(weatherId)
            )
        }
}

