package com.cardy.android.presentation.cardadd

sealed interface CardAddEvent {
    data object AddCompleted : CardAddEvent
    data object Failed : CardAddEvent
}
