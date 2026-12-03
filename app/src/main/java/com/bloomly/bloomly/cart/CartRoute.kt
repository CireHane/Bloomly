package com.bloomly.bloomly.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CartRoute(
    onBack : () -> Unit,
    onNavBuy : () -> Unit
) {

    val viewModel : CartViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CartScreen(
        uiState = uiState,
        onBack = onBack,
        onNavBuy = onNavBuy,
        onPengirimanChecked = viewModel::onPengirimChange,
        onPaymentChecked = viewModel::onPaymentChange
    )
}