package com.example.assetpulse.ui.screen.AssetDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.assetpulse.ui.theme.body3
import com.example.assetpulse.ui.theme.heading2
import com.example.assetpulse.ui.theme.label1
import com.example.assetpulse.ui.theme.title2

@Composable
fun AssetDetailScreen(
    viewModel: AssetDetailViewModel = viewModel()
) {
    val asset = viewModel.asset
    val isLoading = viewModel.isLoading

    Box(modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.systemBars)
    ) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (asset != null) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = asset.image.large,
                        contentDescription = asset.id,
                        modifier = Modifier.size(40.dp)
                    )
                    Text(text = asset.symbol, style = title2)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    Arrangement.SpaceEvenly
                ) {
                    Text(text = asset.name, style = heading2)

                    val price = asset.market_data.current_price["eur"]
                    Text(text = "${price ?: "N/A"} €", style = heading2)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "About ${asset.name}", style = label1)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = asset.description.en, style = body3)

            }

        } else {
            Text(text = "Failed to load data", modifier = Modifier.align(Alignment.Center))
        }
    }

}