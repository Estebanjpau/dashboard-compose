package com.example.dashboardtest.data.remote

import kotlinx.coroutines.delay
import kotlin.random.Random

data class BankingResponse(val accountId: String, val amount: Double, val status: String)
data class MarketingResponse(val promoId: Int, val imageUrl: String, val action: String)
data class TransactionResponse(val data: List<Pair<String, Double>>)

class BankingService {
    suspend fun fetchBankingItems(): BankingResponse {
        delay(Random.nextLong(150, 500))
        return BankingResponse("123", 5000.0, "active")
    }
}

class MarketingService {
    suspend fun fetchMarketingItems(): List<MarketingResponse> {
        delay(Random.nextLong(300, 700))
        if (Random.nextInt(100) < 20) throw RuntimeException("Marketing service failure")

        val count = Random.nextInt(2, 4)
        return (1..count).map {
            val id = Random.nextInt(1000)
            MarketingResponse(id, "https://picsum.photos/200/300?random=$id", "deeplink")
        }
    }
}

class TransactionService {
    suspend fun fetchTransactions(): TransactionResponse {
        delay(Random.nextLong(100, 400))
        return TransactionResponse(listOf("Uber" to -15.0, "Salary" to 2000.0))
    }
}