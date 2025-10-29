package com.hendra.labweek8soal1.ui.model

import com.google.gson.annotations.SerializedName

data class Rain(
    @SerializedName("1h") val oneHour: Double?
)

data class WeatherResponse(
    val cod: Int,
    val message: String?,
    val name: String?,
    val sys: Sys?,
    val clouds: Clouds?,
    val wind: Wind?,
    val main: Main?,
    val weather: List<Weather>?,
    val rain: Rain?
)

data class Weather(
    val main: String,
    val icon: String,
    val description: String
)

data class Main(
    val temp: Double,
    val pressure: Int,
    val humidity: Int,
    val feels_like: Double
)

data class Wind(
    val speed: Double
)

data class Clouds(
    val all: Int
)

data class Sys(
    val sunset: Long,
    val sunrise: Long
)