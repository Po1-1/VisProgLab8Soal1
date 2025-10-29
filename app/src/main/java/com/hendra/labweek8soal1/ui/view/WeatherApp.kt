package com.hendra.labweek8soal1.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hendra.labweek8soal1.ui.viewmodel.WeatherViewModel
import com.hendra.labweek8soal1.R

@Composable
fun WeatherApp(vm: WeatherViewModel = viewModel()) {
    val uiState = vm.uiState
    val searchQuery = vm.searchQuery

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.home),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Scaffold(
            containerColor = Color.Transparent,
            contentColor = Color.White
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 1. SearchBar
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { vm.updateSearchQuery(it) },
                    onSearch = { vm.fetchWeather() }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 2. Konten
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        // isi
                        when {
                            uiState.isStillLoading -> {
                                CircularProgressIndicator(modifier = Modifier.padding(top = 64.dp))
                            }

                            uiState.errorMessage != null -> {
                                ErrorScreen(message = uiState.errorMessage)
                            }

                            uiState.weatherData?.main != null -> {
                                WeatherContent(data = uiState.weatherData)
                            }

                            else -> {
                                InitialScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}

