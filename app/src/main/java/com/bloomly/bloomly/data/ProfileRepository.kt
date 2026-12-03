package com.bloomly.bloomly.data

import androidx.compose.runtime.remember
import com.bloomly.bloomly.data.Profile
import com.bloomly.bloomly.data.local.ProfileDao
import javax.inject.Inject
import kotlin.Int

interface ProfileRepository{
    suspend fun getProfile(): Profile?
    suspend fun logout () : Boolean
    suspend fun login(username: String) : Boolean
}

class FakeProfileRepository @Inject constructor(
    private val dao : ProfileDao
)
: ProfileRepository
{
    private val data = Profile(
        id = 1,
        username = "John Doe",
        email = "John0011@email.com",
        phone = "081234567890",
        address = "Jl. Boulevard Diponegoro No.1100, Klp. Dua, Kecamatan Kelapa Dua, Kabupaten Tangerang, Banten 15811"
    )

    override suspend fun getProfile(): Profile?{
        val profiles = dao.getProfile()
        if(profiles.isEmpty()){
            return null
        }
        else{
           return Profile(
               id = profiles[0].id,
               username = profiles[0].username,
               email = profiles[0].email,
               phone = profiles[0].phone,
               address = profiles[0].address
           )
        }
    }

    override suspend fun logout(): Boolean {
        val result = runCatching { dao.logout() }
        result
            .onFailure { return false }
        return true
    }

    override suspend fun login(username: String) : Boolean {
        val result = runCatching { dao.login(username) }
        result
            .onFailure { return false }
        return true
    }

}