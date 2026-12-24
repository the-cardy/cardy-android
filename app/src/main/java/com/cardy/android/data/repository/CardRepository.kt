package com.cardy.android.data.repository

import com.cardy.android.data.model.Card
import kotlinx.coroutines.flow.Flow

interface CardRepository {
    suspend fun getCards(): List<Card>
    suspend fun searchCards(query: String): List<Card>
    suspend fun getCard(cardId: String): Card?
    fun observeMyCards(): Flow<List<Card>>
    suspend fun addMyCard(cardId: String): Card?
    suspend fun deleteMyCard(cardId: String)
    suspend fun hasMyCards(): Boolean
}
