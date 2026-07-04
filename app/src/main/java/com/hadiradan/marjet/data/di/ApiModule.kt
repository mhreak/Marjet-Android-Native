package com.hadiradan.marjet.data.di

import com.hadiradan.marjet.data.remote.api.FormApiService
import com.hadiradan.marjet.data.remote.api.InvoiceApiService
import com.hadiradan.marjet.data.remote.api.PersonApi
import com.hadiradan.marjet.data.remote.api.ProductApiService
import com.hadiradan.marjet.data.remote.api.ProductVariationApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    @Singleton
    fun provideInvoiceApi(
        retrofit: Retrofit
    ): InvoiceApiService =
        retrofit.create(InvoiceApiService::class.java)

    @Provides
    @Singleton
    fun providePersonApi(
        retrofit: Retrofit
    ): PersonApi =
        retrofit.create(PersonApi::class.java)

    @Provides
    @Singleton
    fun provideFormApi(
        retrofit: Retrofit
    ): FormApiService =
        retrofit.create(FormApiService::class.java)

    @Provides
    @Singleton
    fun provideProductApi(
        retrofit: Retrofit
    ): ProductApiService =
        retrofit.create(ProductApiService::class.java)

    @Provides
    @Singleton
    fun provideProductVariationApi(
        retrofit: Retrofit
    ): ProductVariationApiService =
        retrofit.create(ProductVariationApiService::class.java)
}