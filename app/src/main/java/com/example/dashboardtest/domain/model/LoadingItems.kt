package com.example.dashboardtest.domain.model

data class BankingLoadingItem(
    override val id: String = "banking_loading"
) : FeedItem()

data class MarketingLoadingItem(
    override val id: String = "marketing_loading"
) : FeedItem()

data class TransactionLoadingItem(
    override val id: String = "transaction_loading"
) : FeedItem()
