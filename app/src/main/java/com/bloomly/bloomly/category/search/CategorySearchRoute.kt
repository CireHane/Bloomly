package com.bloomly.bloomly.category.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bloomly.bloomly.category.CategoryScreen
import com.bloomly.bloomly.home.HomeScreen
import com.bloomly.bloomly.home.HomeViewModel

@Composable
fun CategorySearchRoute(
    search: String ="",
    filterStart: String = "",
    sortStart: String = "",
    promoStart: Boolean = false,
    onBack: () -> Unit,
    onSearch: (String) -> Unit,
    onNavItems: (String) -> Unit,
) {

    val viewModel : CategorySearchViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CatagorySearchScreen(
        uiState = uiState,
        search = search,
        filterStart = filterStart,
        sortStart = sortStart,
        promoStart = promoStart,
        onBack = onBack,
        onSearch = onSearch,
        onNavItems = onNavItems,
        onFilterChange = viewModel::onFilterChange,
        onPromoChange = viewModel::onPromoChange,
        onSortChange = viewModel::onSortChange
    )
}