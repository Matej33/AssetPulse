package com.example.assetpulse.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.assetpulse.model.Asset
import com.example.assetpulse.ui.theme.Green
import com.example.assetpulse.ui.theme.Red

@Composable
fun AssetRow(asset: Asset, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null//rememberRipple()
            ) { navController.navigate("detail/${asset.id}") },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = asset.image,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .clip(
                        CircleShape
                    )
                    .padding(end = 4.dp),
            )
            Column(modifier = Modifier, horizontalAlignment = Alignment.Start) {
                Text(text = asset.symbol)
                Text(text = asset.name)
            }
            Spacer(Modifier.weight(1f))
            val color = if (asset.price_change_percentage_24h >= 0) Green else Red
            Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${if (asset.price_change_percentage_24h >= 0) "+" else ""}${asset.price_change_percentage_24h}%",
                    color = color
                )
                Text(text = "${asset.current_price}€")
            }
        }
    }
}