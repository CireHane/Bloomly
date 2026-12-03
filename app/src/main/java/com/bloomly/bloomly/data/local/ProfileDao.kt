package com.bloomly.bloomly.data.local

import androidx.room3.Dao
import androidx.room3.Query

@Dao
abstract class ProfileDao {
    @Query("SELECT * FROM profile WHERE id = 1")
    abstract suspend fun getProfile(): List<ProfileEntity>

    @Query("DELETE FROM profile WHERE id = 1")
    abstract suspend fun logout()

    @Query("INSERT INTO profile (id, username, email, phone, address) VALUES (1, :username, 'email@example.com', '08561237564', 'Jl. Cendana Raya Blok D No.207, RT.15/RW.007, Cipondoh Makmur, Kec. Cipondoh, Kota Tangerang, Banten 15148') ON CONFLICT (id) DO NOTHING")
    abstract suspend fun login(username : String)
}