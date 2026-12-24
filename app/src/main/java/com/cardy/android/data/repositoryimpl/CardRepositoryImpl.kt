package com.cardy.android.data.repositoryimpl

import com.cardy.android.data.local.datasource.CardLocalDataSource
import com.cardy.android.data.model.Card
import com.cardy.android.data.model.toModel
import com.cardy.android.data.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CardRepositoryImpl @Inject constructor(
    private val cardLocalDataSource: CardLocalDataSource,
) : CardRepository {

    override suspend fun getCards(): List<Card> {
        return cardLocalDataSource.getCards().cards.map { it.toModel() }
    }

    override suspend fun searchCards(query: String): List<Card> {
        val normalizedQuery = query.filterNot { it.isWhitespace() }
        if (normalizedQuery.isEmpty()) return getCards()

        return getCards().filter {
            (listOf(it.name, it.issuer) + it.issuerSearchNames).any { name ->
                name.filterNot { character -> character.isWhitespace() }
                    .contains(normalizedQuery, ignoreCase = true)
            }
        }
    }

    override suspend fun getCard(cardId: String): Card? {
        return getCards().find { it.id == cardId }
    }

    override suspend fun observeMyCards(): Flow<List<Card>> {
        return cardLocalDataSource.observeMyCardIds().map { myCardIds ->
            val allCards = getCards()
            val cardMap = allCards.associateBy { it.id }
            myCardIds.mapNotNull { cardMap[it] }
        }
    }

    override suspend fun addMyCard(cardId: String): Card? {
        val card = getCard(cardId) ?: return null
        return if (cardLocalDataSource.addMyCardId(cardId)) card else null
    }

    override suspend fun deleteMyCard(cardId: String): Card? {
        val card = getCard(cardId) ?: return null
        cardLocalDataSource.deleteMyCardId(cardId)
        return card
    }
}
