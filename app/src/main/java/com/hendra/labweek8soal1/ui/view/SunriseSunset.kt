package com.hendra.labweek8soal1.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.hendra.labweek8soal1.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun SunriseSunset(sunriseTime: Long, sunsetTime: Long) {
    // waktu
    val sdf = remember {
        SimpleDateFormat("h:mm a", Locale.ENGLISH).apply {
            timeZone = TimeZone.getDefault()
        }
    }
    val sunrise = sdf.format(Date(sunriseTime * 1000))
    val sunset = sdf.format(Date(sunsetTime * 1000))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_sunrise),
                contentDescription = "Sunrise",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text("Sunrise", fontSize = 14.sp, color = Color.LightGray)
                Text(sunrise, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_sunset),
                contentDescription = "Sunset",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text("Sunset", fontSize = 14.sp, color = Color.LightGray)
                Text(sunset, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SunriseSunsetPreview() {
    Surface(color = Color(0xFF1E2129)) {
        SunriseSunset(sunriseTime = 1695507720, sunsetTime = 1695551340)
    }
}