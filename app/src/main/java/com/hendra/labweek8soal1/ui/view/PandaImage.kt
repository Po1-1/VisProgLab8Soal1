package com.hendra.labweek8soal1.ui.view


import androidx.compose.runtime.Composable
import com.hendra.labweek8soal1.R

@Composable
fun getPandaImage(weatherMain: String): Int {
    return when (weatherMain) {
        "Clear" -> R.drawable.panda_clear
        "Rain" -> R.drawable.panda_rain
        "Clouds" -> R.drawable.panda_cloud
        "Drizzle" -> R.drawable.panda_rain
        "Thunderstorm" -> R.drawable.panda_rain
        else -> R.drawable.panda_clear
    }
}