package com.example.weatherapp

import com.example.weatherapp.repo.ApiService
import com.example.weatherapp.repo.City
import com.example.weatherapp.repo.ForecastItem
import com.example.weatherapp.repo.Main
import com.example.weatherapp.repo.Weather
import com.example.weatherapp.repo.WeatherResponse
import com.example.weatherapp.screen.home.HomeAction
import com.example.weatherapp.screen.home.HomeViewModel
import com.example.weatherapp.screen.home.model.BackgroundImage
import com.example.weatherapp.screen.home.model.WeatherItem
import com.example.weatherapp.util.LocationProvider
import junit.framework.Assert.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class HomeViewModelTest {
    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    @Test
    fun `GetWeatherInfo updates state correctly`() = runBlocking {

        val fakeForecastItem = ForecastItem(
            dtTxt = "2024-01-05 12:00:00",  // valid date format
            main = Main(temp = 295.15),    // 22°C
            weather = listOf(
                Weather(
                    main = "Clouds",
                    id = 802
                )
            ) // clouds → backgroundImage = CLOUDY
        )

        val response = WeatherResponse(
            cod = "200",
            message = 0,
            cnt = 1,
            weatherInfo = listOf(fakeForecastItem),
            city = City()
        )

        // Fake ApiService returns real WeatherResponse mapping
        val apiService = object : ApiService {
            override suspend fun getFiveDaysWeatherInfo(
                lat: String,
                lon: String
            ): Flow<WeatherResponse> = flow { emit(response) }
        }
        val fakeLocationProvider = object : LocationProvider {
            override suspend fun getCurrentLocation(): Pair<Double, Double>? {
                return 31.95 to 35.91
            }
        }
        // ------- Create ViewModel -------
        val viewModel = HomeViewModel(apiService,fakeLocationProvider)

        // Trigger ViewModel action
        viewModel.trySendAction(HomeAction.GetWeatherInfo)

        // Wait for IO coroutine to finish (real time)
        delay(300)

        // ------- Verify -------
        val state = viewModel.stateFlow.value

        // temp converted: 295.15 → 22°C
        assertEquals("22", state.list[0].temp)

        // day name from dtTxt (Fri, Sat, …)
        assert(state.list[0].dayText.isNotEmpty())

        // background is derived from "Clouds"
        assertEquals(
            BackgroundImage.from("Clouds").icon,
            state.backgroundImage
        )
    }
}
