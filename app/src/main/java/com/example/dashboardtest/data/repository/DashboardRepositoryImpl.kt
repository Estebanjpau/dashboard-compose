package com.example.dashboardtest.data.repository

import com.example.dashboardtest.data.remote.BankingService
import com.example.dashboardtest.data.remote.MarketingService
import com.example.dashboardtest.data.remote.TransactionService
import com.example.dashboardtest.domain.model.BankingCoreItem
import com.example.dashboardtest.domain.model.BankingLoadingItem
import com.example.dashboardtest.domain.model.FeedItem
import com.example.dashboardtest.domain.model.MarketingItem
import com.example.dashboardtest.domain.model.MarketingLoadingItem
import com.example.dashboardtest.domain.model.TransactionItem
import com.example.dashboardtest.domain.model.TransactionLoadingItem
import com.example.dashboardtest.domain.repository.DashboardRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

class DashboardRepositoryImpl(
    private val balanceService: BankingService,
    private val promoService: MarketingService,
    private val historyService: TransactionService
) : DashboardRepository {

    override fun getFeedStream(): Flow<List<FeedItem>> = channelFlow {
        val received = ConcurrentHashMap<String, FeedItem>()

        fun sendCurrent() {
            val items = listOf(
                received["balance"] ?: BankingLoadingItem(),
                received["promotions"] ?: MarketingLoadingItem(),
                received["transactions"] ?: TransactionLoadingItem()
            )
            trySend(items)
        }

        sendCurrent()

        launch {
            try {
                val b = balanceService.fetchBankingItems()
                received["balance"] =
                    BankingCoreItem(accountId = b.accountId, amount = b.amount, id = "balance")
                sendCurrent()
            } catch (e: Exception) {
                println("Error al cargar los datos de core bancario: $e")
                received["balance"] = BankingCoreItem(accountId = "Error", amount = 0.0, id = "balance")
                sendCurrent()
            }
        }

        launch {
            try {
                val p = promoService.fetchMarketingItems()
                val promotions =
                    p.map { MarketingItem.Promotions(it.promoId, it.imageUrl, it.action) }
                received["promotions"] = MarketingItem(id = "marketing", promotions = promotions)
                sendCurrent()
            } catch (e: Exception) {
                println("Error al cargar los datos de marketing: $e")
                // Emitir lista vacía en caso de error para quitar el skeleton
                received["promotions"] = MarketingItem(id = "marketing", promotions = emptyList())
                sendCurrent()
            }
        }

        // History
        launch {
            try {
                val h = historyService.fetchTransactions()
                val txs = h.data.map { TransactionItem.Transaction(it.first, it.second) }
                received["transactions"] = TransactionItem(transactions = txs, id = "transactiones")
                sendCurrent()
            } catch (e: Exception) {
                println("Error al cargar los datos de transacciones: $e")
                received["transactions"] = TransactionItem(transactions = emptyList(), id = "transactiones")
                sendCurrent()
            }
        }

        awaitClose {}
    }
}
