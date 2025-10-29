package com.hendra.labweek8soal1.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.hendra.labweek8soal1.ui.model.Clouds
import com.hendra.labweek8soal1.ui.model.Main
import com.hendra.labweek8soal1.ui.model.Sys
import com.hendra.labweek8soal1.ui.model.Weather
import com.hendra.labweek8soal1.ui.model.WeatherResponse
import com.hendra.labweek8soal1.ui.model.Wind
import com.hendra.labweek8soal1.ui.model.Rain
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WeatherContent(data: WeatherResponse) {
    val weather = data.weather?.firstOrNull()
    val main = data.main
    val sys = data.sys
    val wind = data.wind
    val clouds = data.clouds
    val rain = data.rain
    if (weather == null || main == null || sys == null || wind == null || clouds == null) {
        Text(
            text = "Data tidak lengkap dari server.",
            color = Color.White,
            fontSize = 18.sp
        )
        return
    }
    val sdfDate = remember { SimpleDateFormat("MMMM dd", Locale.ENGLISH) }
    val sdfTime = remember { SimpleDateFormat("h:mm a", Locale.ENGLISH) }
    val currentDate = sdfDate.format(Date(System.currentTimeMillis()))
    val updatedTime = sdfTime.format(Date(System.currentTimeMillis()))

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Rating",
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(7.dp))
            Text(
                text = data.name ?: "Unknown City",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(4.dp))

        // Tanggal & Waktu
        Text(
            text = currentDate,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Updated as of $updatedTime",
            fontSize = 14.sp,
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Info Cuaca
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AsyncImage(
                    model = "https://openweathermap.org/img/wn/${weather.icon}@4x.png",
                    contentDescription = weather.description,
                    modifier = Modifier.size(100.dp)
                )
                Text(
                    text = weather.main,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
                Text(
                    text = "${main.temp.toInt()}°C",
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Gambar Panda
            Image(
                painter = painterResource(id = getPandaImage(weather.main)),
                contentDescription = "Panda",
                modifier = Modifier.size(150.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Detail Cuaca
        WeatherDetails(main, wind, clouds, rain)

        Spacer(modifier = Modifier.height(24.dp))

        // Sunrise & Sunset
        SunriseSunset(
            sunriseTime = sys.sunrise,
            sunsetTime = sys.sunset
        )

        Spacer(modifier = Modifier.height(32.dp)) // Padding di bawah
    }
}

// dummy biut preview
private object DummyWeatherData {
    val clear = WeatherResponse(
        cod = 200, message = null, name = "Cepu",
        sys = Sys(sunrise = 1695507720, sunset = 1695551340),
        clouds = Clouds(all = 8),
        wind = Wind(speed = 2.0),
        main = Main(temp = 31.0, pressure = 1011, humidity = 49, feels_like = 32.0),
        weather = listOf(Weather(main = "Clear", icon = "01d", description = "clear sky")),
        rain = Rain(oneHour = 0.0)
    )

    val rain = WeatherResponse(
        cod = 200, message = null, name = "Medan",
        sys = Sys(sunrise = 1695507720, sunset = 1695551340),
        clouds = Clouds(all = 75),
        wind = Wind(speed = 1.0),
        main = Main(temp = 28.0, pressure = 1010, humidity = 73, feels_like = 33.0),
        weather = listOf(Weather(main = "Rain", icon = "10d", description = "light rain")),
        rain = Rain(oneHour = 1.2)
    )
}

// kalo kering
@Composable
@Preview(showBackground = true, widthDp = 360, heightDp = 800)
fun WeatherContentClearPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF1E2129) // kasi background biar keliatan
    ) {
        WeatherContent(data = DummyWeatherData.clear)
    }
}

//kalo hujan
@Composable
@Preview(showBackground = true, widthDp = 360, heightDp = 800)
fun WeatherContentRainPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF1E2129) // kasi background biar keliatan
    ) {
        WeatherContent(data = DummyWeatherData.rain)
    }
}