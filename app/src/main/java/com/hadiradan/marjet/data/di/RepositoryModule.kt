package com.hadiradan.marjet.data.di

import com.hadiradan.marjet.data.repository.DateRepositoryImpl
import com.hadiradan.marjet.data.repository.FormRepositoryImpl
import com.hadiradan.marjet.data.repository.HomeOrderRepositoryImpl
import com.hadiradan.marjet.data.repository.InvoiceRepositoryImpl
import com.hadiradan.marjet.data.repository.PersonRepositoryImpl
import com.hadiradan.marjet.data.repository.ProductRepositoryImpl
import com.hadiradan.marjet.domain.repository.DateRepository
import com.hadiradan.marjet.domain.repository.FormRepository
import com.hadiradan.marjet.domain.repository.HomeOrderRepository
import com.hadiradan.marjet.domain.repository.InvoiceRepository
import com.hadiradan.marjet.domain.repository.PersonRepository
import com.hadiradan.marjet.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn
    (SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindInvoiceRepository(
        impl: InvoiceRepositoryImpl
    ): InvoiceRepository

    @Binds
    @Singleton
    abstract fun bindDateRepository(
        dateRepositoryImpl: DateRepositoryImpl
    ): DateRepository

    @Binds
    @Singleton
    abstract fun bindPersonRepository(
        personRepositoryImpl: PersonRepositoryImpl
    ): PersonRepository

    @Binds
    @Singleton
    abstract fun bindFormRepository(
        impl: FormRepositoryImpl
    ): FormRepository

    @Binds
    @Singleton
    abstract fun bindHomeOrderRepository(
        impl: HomeOrderRepositoryImpl
    ): HomeOrderRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository


}
