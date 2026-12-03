package com.bloomly.bloomly.di

import androidx.compose.ui.tooling.preview.Preview
import com.bloomly.bloomly.data.CartRepository
import com.bloomly.bloomly.data.CategoryRepository
import com.bloomly.bloomly.data.FakeCartRepository
import com.bloomly.bloomly.data.FakeCategoryRepository
import com.bloomly.bloomly.data.FakeHomeRepository
import com.bloomly.bloomly.data.FakeProductsRepository
import com.bloomly.bloomly.data.FakeProfileRepository
import com.bloomly.bloomly.data.HomeRepository
import com.bloomly.bloomly.data.ProductsRepository
import com.bloomly.bloomly.data.ProfileRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProfileRepository(
        repo : FakeProfileRepository
    ) : ProfileRepository

    @Binds
    @Singleton
    abstract fun bindHomeRepository(
        repo : FakeHomeRepository
    ) : HomeRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        repo : FakeCategoryRepository
    ) : CategoryRepository

    @Binds
    @Singleton
    abstract fun bindProductsRepository(
        repo : FakeProductsRepository
    ) : ProductsRepository

    @Binds
    @Singleton
    abstract fun bindCartRepository(
        repo : FakeCartRepository
    ) : CartRepository

}