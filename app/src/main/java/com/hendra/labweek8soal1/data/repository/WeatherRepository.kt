package com.hendra.labweek8soal1.data.repository

import com.hendra.labweek8soal1.ui.model.WeatherResponse
import com.hendra.labweek8soal1.data.service.WeatherApiService

class WeatherRepository(
    private val apiService: WeatherApiService
) {

    suspend fun getCurrentWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getCurrentWeather(city)

            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                val errorMsg = response.body()?.message ?: "HTTP ${response.code()} Error"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}