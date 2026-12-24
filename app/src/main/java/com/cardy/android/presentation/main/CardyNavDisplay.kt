package com.cardy.android.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.cardy.android.core.common.navigation.CardAddKey
import com.cardy.android.core.common.navigation.CardDetailKey
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.common.navigation.OnboardingKey
import com.cardy.android.core.common.navigation.WebViewKey
import com.cardy.android.presentation.cardadd.CardAddScreen
import com.cardy.android.presentation.carddetail.CardDetailScreen
import com.cardy.android.presentation.home.HomeScreen
import com.cardy.android.presentation.onboarding.OnboardingScreen
import com.cardy.android.presentation.webview.WebViewScreen

private const val TERMS_URL = "https://jwnnoh.notion.site/cardy-bcf59f58ad754be6a140f35767c9d678"

@Composable
fun CardyNavDisplay(startKey: NavKey, modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(startKey)

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<OnboardingKey> {
                OnboardingScreen(
                    onStartClick = { backStack.add(CardAddKey) },
                    onTermsClick = { backStack.add(WebViewKey(TERMS_URL)) },
                )
            }
            entry<CardAddKey> {
                CardAddScreen(
                    onBackClick = { backStack.removeLastOrNull() },
                    onAddComplete = {
                        backStack.clear()
                        backStack.add(HomeKey)
                    },
                )
            }
            entry<HomeKey> { HomeScreen() }
            entry<CardDetailKey> { CardDetailScreen() }
            entry<WebViewKey> { key -> WebViewScreen(url = key.url) }
        },
    )
}
