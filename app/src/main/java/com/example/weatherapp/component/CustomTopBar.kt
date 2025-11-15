package com.example.weatherapp.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.PoppinsBold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(

) {
    Column (verticalArrangement = Arrangement.Center,
        modifier = Modifier
        .fillMaxWidth()
        .height(50.dp))
    {
        TopAppBar(
            navigationIcon = { },
            title = {
                Box(modifier = Modifier.fillMaxSize()){
                    Text(
                        text = "5 Days Forcast",
                        style = MaterialTheme.typography.PoppinsBold.copy(color = Color.White, fontSize = 18.sp, lineHeight = 28.sp),
                        modifier = Modifier.align(Alignment.CenterStart).wrapContentWidth(),
                        textAlign = TextAlign.Left
                    )
                }

            },
            actions = { },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                scrolledContainerColor = Color.Transparent,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )

        HorizontalDivider(
            color = Color.Gray.copy(alpha = 0.6f),
            thickness = 1.dp
        )
    }

}
