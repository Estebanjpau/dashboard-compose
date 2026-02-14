package com.example.dashboardtest.domain.model

data class TransactionItem(
    override val id: String, val transactions: List<Transaction>
) : FeedItem() {
    data class Transaction(
        val desc: String, val value: Double
    )
}