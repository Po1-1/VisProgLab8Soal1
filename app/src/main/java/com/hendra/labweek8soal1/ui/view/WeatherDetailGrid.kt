package com.hendra.labweek8soal1.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hendra.labweek8soal1.R
import com.hendra.labweek8soal1.ui.model.Clouds
import com.hendra.labweek8soal1.ui.model.Main
import com.hendra.labweek8soal1.ui.model.Wind
import com.hendra.labweek8soal1.ui.model.Rain

data class DetailItem(val label: String, val iconRes: Int, val value: String)

@Composable
fun WeatherDetails(
    main: Main,
    wind: Wind,
    clouds: Clouds,
    rain: Rain?
) {
    val rainFall = rain?.oneHour ?: 0.0

    val details = listOf(
        DetailItem("HUMIDITY", R.drawable.ic_humidity, "${main.humidity}%"),
        DetailItem("WIND", R.drawable.ic_wind, "${wind.speed} km/h"),
        DetailItem("FEELS LIKE", R.drawable.ic_feels_like, "${main.feels_like.toInt()}°"),
        DetailItem("RAINFALL", R.drawable.ic_rainfall, "${rainFall} mm"),
        DetailItem("PRESSURE", R.drawable.ic_pressure, "${main.pressure} hPa"),
        DetailItem("CLOUDS", R.drawable.ic_cloud, "${clouds.all}%")
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(details) { item ->
            DetailCard(item)
        }
    }
}

@Composable
fun DetailCard(item: DetailItem) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .padding(vertical = 16.dp, horizontal = 8.dp)
            .height(100.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = item.iconRes),
            contentDescription = item.label,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.label,
            fontSize = 12.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

    }
}

@Composable
@Preview(showBackground = true)
fun WeatherDetailsGridPreview() {
    // Data palsu
    val mockMain = Main(temp = 31.0, pressure = 1011, humidity = 49, feels_like = 32.0)
    val mockWind = Wind(speed = 2.0)
    val mockClouds = Clouds(all = 8)
    val mockRain = Rain(oneHour = 0.0)

    Surface(color = Color(0xFF1E2129)) {
        WeatherDetails(
            main = mockMain,
            wind = mockWind,
            clouds = mockClouds,
            rain = mockRain
        )
    }
}