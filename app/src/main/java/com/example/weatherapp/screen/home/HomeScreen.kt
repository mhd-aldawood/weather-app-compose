package com.example.weatherapp.screen.home

import android.Manifest
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.checkSelfPermission
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weatherapp.R
import com.example.weatherapp.component.LoadingOverlay
import com.example.weatherapp.component.Ring
import com.example.weatherapp.screen.home.model.WeatherItem
import com.example.weatherapp.ui.theme.PoppinsBold
import com.example.weatherapp.ui.theme.PoppinsSemiBold
import com.example.weatherapp.util.PermissionManager.checkPermissions
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel(), padding: PaddingValues) {

    val context = LocalContext.current
    val permissions = listOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.INTERNET,
    )

    val permissionsGranted = remember { mutableStateOf(false) }
    var fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    val permissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { result ->
            permissionsGranted.value = result.all { it.value }
            if (permissionsGranted.value) {
                requestLocation(fusedLocationClient) { it1, it2 ->
                    viewModel.trySendAction(
                        HomeAction.GetWeatherInfo(
                            it1.toString(),
                            it2.toString()
                        )
                    )
                }
            }
        }
    )

    // Check if permissions are granted on first launch and update state
    LaunchedEffect(Unit) {
        permissionsGranted.value = checkPermissions(context, permissions)
        if (!permissionsGranted.value) {
            permissionsLauncher.launch(permissions.toTypedArray())
        } else
            requestLocation(fusedLocationClient) { it1, it2 ->
                viewModel.trySendAction(HomeAction.GetWeatherInfo(it1.toString(), it2.toString()))
            }
    }

    val uiState by viewModel.stateFlow.collectAsStateWithLifecycle()
    LoadingOverlay(isLoading = uiState.showLoader)
    if (!uiState.showLoader) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(uiState.backgroundImage),
                contentDescription = null
            )
            CardListSection(uiState.list, padding)
        }
    }
}

private fun requestLocation(
    fusedLocationClient: FusedLocationProviderClient,
    onLocationReceived: (Double, Double) -> Unit
) {
    fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
        .addOnSuccessListener { location ->
            if (location != null) {
                onLocationReceived(location.latitude, location.longitude)
                val lat = location.latitude
                val lon = location.longitude
            } else {
                Log.d("Location", "Location is null, requesting again…")
            }
        }
}

@Composable
fun CardListSection(cardList: List<WeatherItem>, padding: PaddingValues) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = padding.calculateTopPadding() + 30.dp)
            .padding(horizontal = 40.dp),
    ) {
        itemsIndexed(cardList) { index, item ->

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                CardBody(item)
            }

            if (index != cardList.size - 1) {
                // Space between cards
                VerticalDivider(modifier = Modifier.height(20.dp))
            }
        }
    }
}


@Composable
fun CardBody(item: WeatherItem) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Text(
            text = item.dayText,
            style = MaterialTheme.typography.PoppinsBold.copy(
                color = Color.Black,
                fontSize = 16.sp,
                lineHeight = 24.sp
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Image(
                painter = painterResource(R.mipmap.ic_sun_light),
                contentDescription = null
            )
            Column(modifier = Modifier.wrapContentSize()) {
                Ring(
                    modifier = Modifier
                        .size(10.dp)
                        .offset(x = 40.dp, y = 5.dp),
                    ringWidth = 2.dp
                )
                Text(
                    text = item.temp,
                    style = MaterialTheme.typography.PoppinsSemiBold.copy(
                        color = Color.Black,
                        fontSize = 36.sp,
                        lineHeight = 44.sp
                    )
                )
            }

        }
    }

}
