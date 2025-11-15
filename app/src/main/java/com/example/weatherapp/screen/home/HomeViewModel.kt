package com.example.weatherapp.screen.home

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.R
import com.example.weatherapp.core.BaseViewModel
import com.example.weatherapp.core.toDailyWeather
import com.example.weatherapp.repo.ApiService
import com.example.weatherapp.screen.home.model.WeatherItem
import com.example.weatherapp.util.GetLocationManager
import com.example.weatherapp.util.LocationProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
data class HomeState(val showLoader: Boolean=true,
                     val backgroundImage:Int=R.drawable.sunny,
                     val list: List<WeatherItem> = mutableListOf<WeatherItem>())
data object HomeEvents
sealed class HomeAction(){
    data object GetWeatherInfo: HomeAction()
}
@HiltViewModel
class HomeViewModel @Inject constructor(private val apiService: ApiService,
                                        private val locationProvider: LocationProvider
): BaseViewModel<HomeState, HomeEvents, HomeAction>(
    initialState = HomeState()
) {
    override fun handleAction(action: HomeAction) {
        when (action) {
            is HomeAction.GetWeatherInfo -> handleGetWeatherInfo()
        }
    }
    private  val TAG = "HomeViewModel"
    @RequiresApi(Build.VERSION_CODES.O)
    private fun handleGetWeatherInfo() {
        viewModelScope.launch (Dispatchers.IO){
            val location = locationProvider.getCurrentLocation() ?: return@launch

            if (location == null) {
                mutableState.update { it.copy(showLoader = false) }
                return@launch
            }

            val (lat, lon) = location
            apiService.getFiveDaysWeatherInfo(lat=lat.toString(),lon=lon.toString())
                .flowOn(Dispatchers.IO)//defaultDispatcher
                .catch { Log.e(TAG,it.message.toString())}
                .collect {
                    it.let {
                        val weatherItems=it.toDailyWeather()
                        mutableState.update {
                            it.copy(showLoader = false,list=weatherItems, backgroundImage = weatherItems[0].backgroundImage.icon)
                        }
                    }
                }
        }

    }

}
