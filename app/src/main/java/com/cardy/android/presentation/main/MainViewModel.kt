package com.cardy.android.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavKey
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.common.navigation.OnboardingKey
import com.cardy.android.data.repository.CardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

private const val RETRY_DELAY_MILLIS = 500L

@HiltViewModel
class MainViewModel @Inject constructor(cardRepository: CardRepository) : ViewModel() {
    private val _startKey = MutableStateFlow<NavKey?>(null)
    val startKey: StateFlow<NavKey?> = _startKey.asStateFlow()

    init {
        viewModelScope.launch {
            val myCards = cardRepository.observeMyCards()
                .retry { e ->
                    Timber.e(e)
                    delay(RETRY_DELAY_MILLIS)
                    true
                }
                .first()
            _startKey.value = if (myCards.isEmpty()) OnboardingKey else HomeKey
        }
    }
}
