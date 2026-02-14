package com.example.dashboardtest.domain.repository

import com.example.dashboardtest.domain.model.FeedItem
import kotlinx.coroutines.flow.Flow

interface DashboardRepository {
    /**
     * Emite el item parcial/actualizado de tipo FeedItem cada vez que una fuente responde.
     */
    fun getFeedStream(): Flow<List<FeedItem>>
}