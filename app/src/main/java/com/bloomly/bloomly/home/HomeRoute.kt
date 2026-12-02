package com.bloomly.bloomly.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    onNavSearch: () -> Unit,
    onNavBuket : () -> Unit,
    onNavHamper : () -> Unit,
    onNavUang : () -> Unit,
    onNavPromo: () -> Unit,
    onNavPopular: () -> Unit,
    onNavItems : (String) -> Unit,
    onSearch : (String) -> Unit
) {

    val viewModel : HomeViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onSearch = onSearch,
        onNavSearch = onNavSearch,
        onNavBuket = onNavBuket,
        onNavHamper = onNavHamper,
        onNavUang = onNavUang,
        onNavPromo = onNavPromo,
        onNavPopular = onNavPopular,
        onNavItems = onNavItems
    )
}