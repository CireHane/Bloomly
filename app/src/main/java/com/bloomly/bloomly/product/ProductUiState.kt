package com.bloomly.bloomly.product

import com.bloomly.bloomly.data.Item

data class ProductUiState (
    val isLoading : Boolean = false,
    val id : String,
    val item : Item? = null,
    val errorMessage : String? = null
) {
}