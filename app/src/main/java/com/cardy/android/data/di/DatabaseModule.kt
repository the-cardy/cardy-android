package com.cardy.android.data.di

import android.content.Context
import androidx.room3.Room
import com.cardy.android.data.local.dao.MyCardDao
import com.cardy.android.data.local.database.CardyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    @Provides
    @Singleton
    fun provideCardyDatabase(
        @ApplicationContext context: Context,
    ): CardyDatabase {
        return Room.databaseBuilder(
            context,
            CardyDatabase::class.java,
            "cardy.db",
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideMyCardDao(database: CardyDatabase): MyCardDao {
        return database.myCardDao()
    }
}
