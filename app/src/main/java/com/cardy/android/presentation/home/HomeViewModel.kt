package com.cardy.android.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cardy.android.data.repository.CardRepository
import com.cardy.android.presentation.home.model.HomeCardUiModel
import com.cardy.android.presentation.home.model.toHomeUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class HomeUiState(
    val cards: ImmutableList<HomeCardUiModel> = persistentListOf(),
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
        if (observeJob?.isActive == true) return
        _uiState.update { it.copy(isLoading = true, isError = false) }
        observeJob = viewModelScope.launch {
            cardRepository.observeMyCards()
                .catch { error ->
                    Timber.e(error)
                    _uiState.update { it.copy(isLoading = false, isError = true) }
                }
                .collect { cards ->
                    _uiState.update {
                        it.copy(
                            cards = cards.map { card -> card.toHomeUiModel() }.toImmutableList(),
                            isLoading = false,
                            isError = false,
                        )
                    }
                }
        }
    }
}
