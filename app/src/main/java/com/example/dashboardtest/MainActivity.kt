package com.example.dashboardtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.dashboardtest.data.remote.BankingService
import com.example.dashboardtest.data.remote.MarketingService
import com.example.dashboardtest.data.remote.TransactionService
import com.example.dashboardtest.data.repository.DashboardRepositoryImpl
import com.example.dashboardtest.domain.model.BankingCoreItem
import com.example.dashboardtest.domain.model.BankingLoadingItem
import com.example.dashboardtest.domain.model.FeedItem
import com.example.dashboardtest.domain.model.MarketingItem
import com.example.dashboardtest.domain.model.MarketingLoadingItem
import com.example.dashboardtest.domain.model.TransactionItem
import com.example.dashboardtest.domain.model.TransactionLoadingItem
import com.example.dashboardtest.domain.use_cases.GetDashboardFeedUseCase
import com.example.dashboardtest.ui.pages.BankingCard
import com.example.dashboardtest.ui.pages.BankingCardSkeleton
import com.example.dashboardtest.ui.pages.DashboardScreen
import com.example.dashboardtest.ui.pages.MarketingCarousel
import com.example.dashboardtest.ui.pages.MarketingCarouselSkeleton
import com.example.dashboardtest.ui.pages.TransactionsList
import com.example.dashboardtest.ui.pages.TransactionsListSkeleton
import com.example.dashboardtest.ui.theme.DashboardTestTheme
import com.example.dashboardtest.ui.viewmodel.DashboardViewModel
import com.example.dashboardtest.ui.pages.FeedRenderer

class MainActivity : ComponentActivity() {

    private val rendererMap: Map<Class<out FeedItem>, FeedRenderer> = mapOf(
        BankingCoreItem::class.java to { item ->
            BankingCard(item as BankingCoreItem)
        },
        MarketingItem::class.java to { item ->
            MarketingCarousel(item as MarketingItem)
        },
        TransactionItem::class.java to { item ->
            TransactionsList(item as TransactionItem)
        },
        BankingLoadingItem::class.java to { item ->
            BankingCardSkeleton(item as BankingLoadingItem)
        },
        MarketingLoadingItem::class.java to { item ->
            MarketingCarouselSkeleton(item as MarketingLoadingItem)
        },
        TransactionLoadingItem::class.java to { item ->
            TransactionsListSkeleton(item as TransactionLoadingItem)
        }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DashboardScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = DashboardViewModel(
                            GetDashboardFeedUseCase(
                                DashboardRepositoryImpl(
                                    BankingService(),
                                    MarketingService(),
                                    TransactionService()
                                )
                            )
                        ),
                        rendererMap = rendererMap
                    )
                }
            }
        }
    }
}
