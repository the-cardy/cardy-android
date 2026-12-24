package com.cardy.android.presentation.carddetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cardy.android.data.repository.CardRepository
import com.cardy.android.presentation.carddetail.model.CardDetailUiModel
import com.cardy.android.presentation.carddetail.model.toDetailUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class CardDetailUiState(
    val card: CardDetailUiModel? = null,
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val isDeleting: Boolean = false,
    val deleteError: Boolean = false,
)

@HiltViewModel
class CardDetailViewModel @Inject constructor(private val cardRepository: CardRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(CardDetailUiState())
    val uiState = _uiState.asStateFlow()

    private val _event = Channel<CardDetailEvent>(Channel.BUFFERED)
    val event = _event.receiveAsFlow()

    private var loadJob: Job? = null
    private var deleteJob: Job? = null

    fun load(cardId: String) {
        loadJob?.cancel()
        _uiState.value = CardDetailUiState()
        loadJob = viewModelScope.launch {
            try {
                val card = cardRepository.getCard(cardId)?.toDetailUiModel()
                _uiState.value = CardDetailUiState(card = card, isLoading = false, isError = card == null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Timber.e(e)
                _uiState.value = CardDetailUiState(isLoading = false, isError = true)
            }
        }
    }

    fun delete(cardId: String) {
        if (deleteJob?.isActive == true) return
        _uiState.value = _uiState.value.copy(isDeleting = true, deleteError = false)
        deleteJob = viewModelScope.launch {
            try {
                cardRepository.deleteMyCard(cardId)
                val hasRemainingCards = try {
                    cardRepository.observeMyCards().first().isNotEmpty()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Timber.e(e)
                    true
                }
                _event.send(CardDetailEvent.Deleted(hasRemainingCards))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Timber.e(e)
                _uiState.value = _uiState.value.copy(deleteError = true)
            } finally {
                _uiState.value = _uiState.value.copy(isDeleting = false)
            }
        }
    }
}
