package com.example.dashboardtest.domain.model

data class BankingCoreItem(
    override val id: String,
    val accountId: String,
    val amount: Double
) : FeedItem()