package com.hendra.labweek8soal1.data.service

import com.hendra.labweek8soal1.ui.model.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("units") units: String = "metric"
    ): Response<WeatherResponse>
}