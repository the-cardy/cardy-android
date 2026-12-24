package com.cardy.android.data.local.datasourceimpl

import android.content.Context
import com.cardy.android.data.di.IoDispatcher
import com.cardy.android.data.local.dao.MyCardDao
import com.cardy.android.data.local.datasource.CardLocalDataSource
import com.cardy.android.data.local.dto.response.CardsDto
import com.cardy.android.data.local.entity.MyCardEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject

class CardLocalDataSourceImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val json: Json,
    private val myCardDao: MyCardDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : CardLocalDataSource {

    override suspend fun getCards(): CardsDto = withContext(ioDispatcher) {
        val jsonString = context.assets.open("cards.json").bufferedReader().use { it.readText() }
        json.decodeFromString(CardsDto.serializer(), jsonString)
    }

    override fun observeMyCardIds(): Flow<List<String>> = myCardDao.observeMyCards().map { entities ->
        entities.map { it.cardId }
    }

    override suspend fun getMyCardIds(): List<String> = myCardDao.getMyCards().map { it.cardId }

    override suspend fun addMyCardId(cardId: String): Boolean =
        myCardDao.insertMyCard(MyCardEntity(cardId = cardId)) != -1L

    override suspend fun deleteMyCardId(cardId: String) {
        myCardDao.deleteMyCard(cardId)
    }
}
