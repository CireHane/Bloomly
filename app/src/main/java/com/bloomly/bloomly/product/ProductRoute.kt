package com.bloomly.bloomly.product

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProductRoute(
    onBack: () -> Unit,
    onNavBuy : (String) -> Unit
) {

    val viewModel : ProductViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ProductScreen(
        uiState = uiState,
        onBack = onBack,
        onNavBuy = onNavBuy
    )
}