package com.cardy.android.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cardy.android.data.model.Card
import com.cardy.android.data.repository.CardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val cards: List<Card> = emptyList(),
    val isLoading: Boolean = true,
    val isError: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(private val cardRepository: CardRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()
    private var observeJob: Job? = null

    init {
        observeCards()
    }

    fun observeCards() {
        observeJob?.cancel()
        _uiState.value = HomeUiState()
        observeJob = viewModelScope.launch {
            cardRepository.observeMyCards()
                .catch { _uiState.value = HomeUiState(isLoading = false, isError = true) }
                .collect { cards -> _uiState.value = HomeUiState(cards = cards, isLoading = false) }
        }
    }
}
