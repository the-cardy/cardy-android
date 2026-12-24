package com.cardy.android.presentation.cardadd

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cardy.android.data.repository.CardRepository
import com.cardy.android.presentation.cardadd.model.CardAddUiModel
import com.cardy.android.presentation.cardadd.model.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class CardAddViewModel @Inject constructor(private val cardRepository: CardRepository) : ViewModel() {
    private val _cards = MutableStateFlow<ImmutableList<CardAddUiModel>>(persistentListOf())
    val cards: StateFlow<ImmutableList<CardAddUiModel>> = _cards.asStateFlow()

    private val _isLoadFailed = MutableStateFlow(false)
    val isLoadFailed: StateFlow<Boolean> = _isLoadFailed.asStateFlow()

    private val _event = Channel<CardAddEvent>(Channel.BUFFERED)
    val event: Flow<CardAddEvent> = _event.receiveAsFlow()

    private var loadJob: Job? = null
    private var addJob: Job? = null

    init {
        loadCards()
    }

    fun loadCards() {
        if (loadJob?.isActive == true) return

        loadJob = launchWithFailure {
            try {
                val addedIds = cardRepository.observeMyCards().first().map { it.id }.toSet()
                _cards.value = cardRepository.getCards()
                    .map { it.toUiModel(isAdded = it.id in addedIds) }
                    .toImmutableList()
                _isLoadFailed.value = false
            } catch (e: Exception) {
                _isLoadFailed.value = true
                throw e
            }
        }
    }

    fun addCards(cardIds: Collection<String>) {
        if (addJob?.isActive == true) return

        addJob = launchWithFailure {
            val selectedCards = cards.value.filter { it.id in cardIds }
            check(selectedCards.size == cardIds.size)

            val savedIds = mutableSetOf<String>()
            try {
                selectedCards.forEach { card ->
                    cardRepository.addMyCard(card.id)
                    savedIds += card.id
                }
            } catch (e: Exception) {
                markAsAdded(savedIds)
                throw e
            }
            _event.send(CardAddEvent.AddCompleted)
        }
    }

    private fun markAsAdded(cardIds: Set<String>) {
        _cards.update { cards ->
            cards.map { if (it.id in cardIds) it.copy(isAdded = true) else it }.toImmutableList()
        }
    }

    private fun launchWithFailure(block: suspend () -> Unit): Job = viewModelScope.launch {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Timber.e(e)
            _event.send(CardAddEvent.Failed)
        }
    }
}
