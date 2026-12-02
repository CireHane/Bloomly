package com.bloomly.bloomly.data

import android.util.Log
import androidx.compose.runtime.remember
import com.bloomly.bloomly.R
import com.bloomly.bloomly.data.Profile
import com.bloomly.bloomly.remote.ApiService
import com.bloomly.bloomly.remote.ProductsDto
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

interface CategoryRepository{
    suspend fun getPopular(): List<Item>
    suspend fun getBuket(): List<Item>
    suspend fun getUang(): List<Item>
    suspend fun getHamper(): List<Item>
    suspend fun getPromo(): List<Item>
}

class FakeCategoryRepository @Inject constructor()
    : CategoryRepository
{
    private val data = listOf<Item>(
        Item(
            id = "1",
            image = R.drawable.placehoder_1,
            desc = "adalah tumbuhan perdu yang pohon dan batangnya berduri, daunnya cenderung majemuk dengan tepi bergerigi, bunganya beraroma harum serta beraneka warna, mulai dari merah, putih",
            name = "Item 1",
            price = 200000
        ),
        Item(
            id = "2",
            image = R.drawable.placehoder_2,
            desc = "There are over three hundred species and tens of thousands of cultivars. The plants range in size and form, from trailing and erect shrubs to climbers up to 7 metres ",
            name = "Item 2",
            price = 50000
        ),
        Item(
            id = "3",
            image = R.drawable.placehoder_3,
            desc = "The name rose comes from Latin rosa, which was perhaps borrowed from Oscan, from Greek ῥόδον rhódon ",
            name = "Item 3",
            price = 1000000
        ),
        Item(
            id = "4",
            image = R.drawable.placehoder_4,
            desc = "The leaves are borne alternately on the stem. In most species, they are 5 to 15 centimetres (2 to 6 in) long",
            name = "Item 4",
            price = 10000
        ),
        Item(
            id = "5",
            image = R.drawable.placeholder_5,
            desc = "The sharp growths along a rose stem, though commonly called \"thorns\", are technically prickles, outgrowths of the epidermis ",
            name = "Item 5",
            price = 175427,
            category = 1
        ),
        Item(
            id = "6",
            image = R.drawable.placehoilder_6,
            desc = "The flowers of most species have five petals, with the exception of Rosa omeiensis and Rosa sericea, which usually have only four",
            name = "Item 6",
            price = 90000,
            promo = true,
            category = 2

        ),
    )

    override suspend fun getPopular(): List<Item> {
        delay(5_000)
        return data
    }

    override suspend fun getBuket(): List<Item> {
        return data.filter { it -> it.category==0 }
    }

    override suspend fun getUang(): List<Item> {
        return data.filter { it -> it.category==1 }
    }

    override suspend fun getHamper(): List<Item> {
        return data.filter { it -> it.category==2 }
    }

    override suspend fun getPromo(): List<Item> {
        return data.filter { it -> it.promo }
    }

}

//class HomeRepositoryImpl @Inject constructor(
//    private val api: ApiService
//): HomeRepository{
//    override suspend fun getPopular(): Result<List<Item>> =
//        fetch { api.getPopular(4) }
//    private suspend fun fetch(
//        remote: suspend () -> ProductsDto
//    ) : Result<List<Item>>
//    {
//        val result = runCatching { remote() }
//
//        var items = mutableListOf<Item>()
//        var i: Int = 0
//
//        result
//            .onSuccess { res ->
//                Log.println(Log.WARN,"SUCCESS","${res}")
//            res.items.forEach { item ->
//                i++
//                items.add(
//                    Item(
//                        id = "$i",
//                        image = item.product_image ?: "temp",
//                        name = item.product_name ?: "placeholder",
//                        price = item.price ?: 999
//                    )
//                )
//            }
//            return Result.success(items.toList())
//        }
//            .onFailure { error ->
//                Log.println(Log.WARN,"ERROR","${error}")
//                listOf(Item("1","asd","${error.message}",919191912))
//            }
////        delay(5000)
//
//        return Result.success(emptyList())
//    }
//
//}