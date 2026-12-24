package com.cardy.android.presentation.carddetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cardy.android.data.model.Card
import com.cardy.android.data.repository.CardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CardDetailUiState(
    val card: Card? = null,
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val isDeleting: Boolean = false,
    val deleteError: Boolean = false,
    val isDeleted: Boolean = false,
)

@HiltViewModel
class CardDetailViewModel @Inject constructor(private val repository: CardRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(CardDetailUiState())
    val uiState = _uiState.asStateFlow()

    fun load(cardId: String) {
        _uiState.value = CardDetailUiState()
        viewModelScope.launch {
            try {
                val card = repository.getCard(cardId)
                _uiState.value = CardDetailUiState(card = card, isLoading = false, isError = card == null)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                _uiState.value = CardDetailUiState(isLoading = false, isError = true)
            }
        }
    }

    fun delete(cardId: String) {
        if (_uiState.value.isDeleting) return
        _uiState.value = _uiState.value.copy(isDeleting = true, deleteError = false)
        viewModelScope.launch {
            try {
                repository.deleteMyCard(cardId)
                _uiState.value = _uiState.value.copy(isDeleting = false, isDeleted = true)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                _uiState.value = _uiState.value.copy(isDeleting = false, deleteError = true)
            }
        }
    }
}
