package com.cardy.android.presentation.carddetail

sealed interface CardDetailEvent {
    data class Deleted(val hasRemainingCards: Boolean) : CardDetailEvent
}
