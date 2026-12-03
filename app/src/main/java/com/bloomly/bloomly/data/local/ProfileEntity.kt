package com.bloomly.bloomly.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "profile")
class ProfileEntity (
    @PrimaryKey val id : Int,
    val username: String,
    val email: String,
    val phone: String,
    val address: String
)