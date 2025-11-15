package com.example.weatherapp.screen.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.component.Ring
import com.example.weatherapp.screen.home.model.WeatherItem
import com.example.weatherapp.ui.theme.PoppinsBold
import com.example.weatherapp.ui.theme.PoppinsSemiBold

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
