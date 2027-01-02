package com.cardy.android.core.common.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object HomeKey : NavKey

@Serializable
data object MyCardKey : NavKey

@Serializable
data object PaymentHistoryKey : NavKey

@Serializable
data object MyPageKey : NavKey
