package com.cardy.android.data.local.datasource

import com.cardy.android.data.local.dto.response.CardsDto
import kotlinx.coroutines.flow.Flow

interface CardLocalDataSource {
    suspend fun getCards(): CardsDto
    fun observeMyCardIds(): Flow<List<String>>
    suspend fun getMyCardIds(): List<String>
    suspend fun addMyCardId(cardId: String): Boolean
    suspend fun deleteMyCardId(cardId: String)
}
