package com.bloomly.bloomly.category.search

import com.bloomly.bloomly.data.Item

data class CategorySearchUiState (
    val isLoading : Boolean = false,
    val items : List<Item>,
    var filter : Int = -1,
    var promo : Boolean = false,
    var sort : Int = -1,
    val errorMessage : String? = null
) {
    val isItemsEmpty: Boolean get() = !isLoading and items.isEmpty()
}