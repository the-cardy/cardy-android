package com.cardy.android.core.common.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object OnboardingKey : NavKey

@Serializable
data object CardAddKey : NavKey

@Serializable
data object HomeKey : NavKey

@Serializable
data class CardDetailKey(val cardId: String) : NavKey

@Serializable
data class WebViewKey(val url: String) : NavKey
