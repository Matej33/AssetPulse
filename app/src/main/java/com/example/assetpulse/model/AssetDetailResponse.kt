package com.example.assetpulse.model

data class AssetDetailResponse(
    val id: String,
    val symbol: String,
    val name: String,
    val description: Localization,
    val links: HomepageLink,
    val image: ImageResponse,
    val market_data: MarketDataResponse

)

data class MarketDataResponse(
    val current_price: Map<String, Double>,
    val price_change_percentage_24h: Double,
    val high_24h: Map<String, Double>,
    val low_24h: Map<String, Double>
)

data class Localization(
    val en: String,
)

data class HomepageLink (
    val homepage: List<String>,
)

data class ImageResponse(
    val large: String,
)
