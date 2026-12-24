package com.cardy.android.data.local.datasourceimpl

import android.content.Context
import com.cardy.android.data.local.dao.MyCardDao
import com.cardy.android.data.local.datasource.CardLocalDataSource
import com.cardy.android.data.local.entity.MyCardEntity
import com.cardy.android.data.local.dto.response.CardsDto
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class CardLocalDataSourceImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val json: Json,
    private val myCardDao: MyCardDao,
) : CardLocalDataSource {

    override suspend fun getCards(): CardsDto {
        val jsonString = context.assets.open("cards.json").bufferedReader().use { it.readText() }
        return json.decodeFromString(CardsDto.serializer(), jsonString)
    }

    override fun observeMyCardIds(): Flow<List<String>> {
        return myCardDao.observeMyCards().map { entities ->
            entities.map { it.cardId }
        }
    }

    override suspend fun getMyCardIds(): List<String> {
        return myCardDao.getMyCards().map { it.cardId }
    }

    override suspend fun addMyCardId(cardId: String): Boolean {
        return myCardDao.insertMyCard(MyCardEntity(cardId = cardId)) != -1L
    }

    override suspend fun deleteMyCardId(cardId: String) {
        myCardDao.deleteMyCard(cardId)
    }
}
