package com.hendra.labweek8soal1.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hendra.labweek8soal1.data.container.WeatherContainer
import com.hendra.labweek8soal1.ui.model.WeatherResponse
import com.hendra.labweek8soal1.data.repository.WeatherRepository
import kotlinx.coroutines.launch


data class WeatherUiState(
    val isStillLoading: Boolean = false,
    val weatherData: WeatherResponse? = null,
    val errorMessage: String? = null
)

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherContainer.weatherRepository
) : ViewModel() {

    // text field
    var searchQuery by mutableStateOf("")
        private set

    // UI
    var uiState by mutableStateOf(WeatherUiState())
        private set

    // search
    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    // search button
    fun fetchWeather() {
        if (searchQuery.isBlank()) {
            uiState = uiState.copy(errorMessage = "City name cannot be empty")
            return
        }

        uiState = WeatherUiState(isStillLoading = true)

        viewModelScope.launch {
            val result = repository.getCurrentWeather(searchQuery)
            uiState = result.fold(
                onSuccess = { data ->
                    WeatherUiState(isStillLoading = false, weatherData = data)
                },
                onFailure = { error ->
                    WeatherUiState(
                        isStillLoading = false,
                        errorMessage = error.message ?: "Oops! Something went wrong"
                    )
                }
            )
        }
    }
}