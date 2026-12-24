package com.cardy.android.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.cardy.android.data.local.dao.MyCardDao
import com.cardy.android.data.local.entity.MyCardEntity

@Database(entities = [MyCardEntity::class], version = 1, exportSchema = false)
abstract class CardyDatabase : RoomDatabase() {
    abstract fun myCardDao(): MyCardDao
}
