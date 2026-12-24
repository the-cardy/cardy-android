package com.cardy.android.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.cardy.android.core.common.navigation.CardAddKey
import com.cardy.android.core.common.navigation.CardDetailKey
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.common.navigation.OnboardingKey
import com.cardy.android.presentation.cardadd.CardAddScreen
import com.cardy.android.presentation.carddetail.CardDetailScreen
import com.cardy.android.presentation.home.HomeScreen
import com.cardy.android.presentation.onboarding.OnboardingScreen

@Composable
fun CardyNavDisplay(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(OnboardingKey)

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider {
            entry<OnboardingKey> { OnboardingScreen() }
            entry<CardAddKey> { CardAddScreen() }
            entry<HomeKey> { HomeScreen() }
            entry<CardDetailKey> { CardDetailScreen() }
        },
    )
}
