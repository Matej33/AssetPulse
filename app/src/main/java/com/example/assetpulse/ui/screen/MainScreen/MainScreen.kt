package com.example.assetpulse.ui.screen.MainScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.assetpulse.ui.components.AssetRow
import com.example.assetpulse.ui.components.Header

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: AssetViewModel = viewModel()
) {
    val searchState = remember { TextFieldState("") }
    val isLoading = viewModel.isLoading
    val assets = viewModel.assets

    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (assets.isNotEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Header(searchState, { query -> println("Looking for: $query") })
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(viewModel.assets) { asset ->
                        AssetRow(navController = navController, asset = asset)
                    }
                }
            }
        } else {
            Text(text = "Failed to load data")
        }
    }
}