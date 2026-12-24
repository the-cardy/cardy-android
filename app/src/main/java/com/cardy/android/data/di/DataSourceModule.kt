package com.cardy.android.data.di

import com.cardy.android.data.local.datasource.CardLocalDataSource
import com.cardy.android.data.local.datasourceimpl.CardLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {
    @Binds
    @Singleton
    abstract fun bindCardLocalDataSource(
        cardLocalDataSourceImpl: CardLocalDataSourceImpl,
    ): CardLocalDataSource
}
