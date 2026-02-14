package com.example.dashboardtest.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dashboardtest.domain.model.FeedItem
import com.example.dashboardtest.domain.use_cases.GetDashboardFeedUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DashboardUiState(
    val items: List<FeedItem> = emptyList(),
    val isInitialLoading: Boolean = true
)

class DashboardViewModel(private val useCase: GetDashboardFeedUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            useCase.execute().collect { list ->
                _uiState.value = DashboardUiState(
                    items = list,
                    isInitialLoading = list.isEmpty()
                )
            }
        }
    }
}
