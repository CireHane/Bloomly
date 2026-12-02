package com.bloomly.bloomly.data

data class Item (
    val id : String,
    val image : Int, // TODO-Change later
    val name : String,
    val price : Int,
    val desc : String = "",
    val promo : Boolean = false,
    val category: Int = 0
)