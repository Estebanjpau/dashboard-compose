package com.example.dashboardtest.domain.model

data class MarketingItem(
    override val id: String,
    val promotions: List<Promotions>
) : FeedItem() {
    data class Promotions(
        val id: Int,
        val imageUrl: String,
        val action: String
    )
}

