package com.example.dashboardtest.domain.use_cases

import com.example.dashboardtest.domain.model.FeedItem
import com.example.dashboardtest.domain.repository.DashboardRepository
import kotlinx.coroutines.flow.Flow

class GetDashboardFeedUseCase(private val repo: DashboardRepository) {
    fun execute(): Flow<List<FeedItem>> = repo.getFeedStream()
}