package com.bloomly.bloomly.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CartRoute(
    onNavSearch: () -> Unit,
    onNavBuket : () -> Unit,
    onNavHamper : () -> Unit,
    onNavUang : () -> Unit,
    onNavPromo: () -> Unit,
    onNavPopular: () -> Unit,
    onSearch : (String) -> Unit
) {

    val viewModel : CartViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CartScreen(
        uiState = uiState,
        onSearch = onSearch,
        onNavSearch = onNavSearch,
        onNavBuket = onNavBuket,
        onNavHamper = onNavHamper,
        onNavUang = onNavUang,
        onNavPromo = onNavPromo,
        onNavPopular = onNavPopular
    )
}