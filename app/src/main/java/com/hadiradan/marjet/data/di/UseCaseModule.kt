package com.hadiradan.marjet.data.di

import com.hadiradan.marjet.domain.repository.FormRepository
import com.hadiradan.marjet.domain.repository.HomeOrderRepository
import com.hadiradan.marjet.domain.repository.ProductRepository
import com.hadiradan.marjet.domain.usecase.forms.GetActiveFormsUseCase
import com.hadiradan.marjet.domain.usecase.forms.GetFormDetailUseCase
import com.hadiradan.marjet.domain.usecase.forms.SubmitFormUseCase
import com.hadiradan.marjet.domain.usecase.home.GetHomeOrderUseCase
import com.hadiradan.marjet.domain.usecase.home.SaveHomeOrderUseCase
import com.hadiradan.marjet.domain.usecase.products.GetProductVariationsUseCase
import com.hadiradan.marjet.domain.usecase.products.SearchProductsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetActiveFormsUseCase(
        repository: FormRepository
    ) = GetActiveFormsUseCase(repository)

    @Provides
    fun provideGetFormDetailUseCase(
        repository: FormRepository
    ) = GetFormDetailUseCase(repository)

    @Provides
    fun provideSubmitFormUseCase(
        repository: FormRepository
    ) = SubmitFormUseCase(repository)

    @Provides
    fun provideSearchProductsUseCase(
        repository: ProductRepository
    ) = SearchProductsUseCase(repository)

    @Provides
    fun provideGetProductVariationsUseCase(
        repository: ProductRepository
    ) = GetProductVariationsUseCase(repository)

    @Provides
    fun provideGetHomeOrderUseCase(
        repository: HomeOrderRepository
    ): GetHomeOrderUseCase = GetHomeOrderUseCase(repository)

    @Provides
    fun provideSaveHomeOrderUseCase(
        repository: HomeOrderRepository
    ): SaveHomeOrderUseCase = SaveHomeOrderUseCase(repository)

}