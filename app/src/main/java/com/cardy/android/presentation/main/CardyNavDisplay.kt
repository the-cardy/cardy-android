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

private const val PRIVACY_URL =
    "https://app.notion.com/p/jwnnoh/cardy-43f8ee059c3881cb98b7c0ce25626c58?source=copy_link"
private const val TERMS_URL =
    "https://app.notion.com/p/jwnnoh/cardy-43f8ee059c38811b9c1bc5d1cef54b6b?source=copy_link"

@Composable
fun CardyNavDisplay(startKey: NavKey, modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(startKey)

    fun navigateFrom(source: NavKey, destination: NavKey) {
        if (backStack.lastOrNull() == source) backStack.add(destination)
    }

    fun goBack() {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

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
                    onStartClick = { navigateFrom(OnboardingKey, CardAddKey) },
                    onTermsClick = { navigateFrom(OnboardingKey, WebViewKey(TERMS_URL)) },
                )
            }
            entry<CardAddKey> {
                CardAddScreen(
                    showBack = false,
                    onBackClick = ::goBack,
                    onAddComplete = {
                        if (backStack.lastOrNull() == CardAddKey) {
                            backStack.clear()
                            backStack.add(HomeKey)
                        }
                    },
                )
            }
            entry<HomeKey> {
                HomeScreen(
                    onAddClick = { navigateFrom(HomeKey, CardAddKey) },
                    onPrivacyClick = { navigateFrom(HomeKey, WebViewKey(PRIVACY_URL)) },
                    onTermsClick = { navigateFrom(HomeKey, WebViewKey(TERMS_URL)) },
                    onCardClick = { cardId -> navigateFrom(HomeKey, CardDetailKey(cardId)) },
                    onNoCards = {
                        if (backStack.lastOrNull() == HomeKey) {
                            backStack.removeLastOrNull()
                            backStack.add(CardAddKey)
                        }
                    },
                )
            }
            entry<CardDetailKey> { key ->
                CardDetailScreen(
                    cardId = key.cardId,
                    onBackClick = ::goBack,
                    onDeleted = { hasRemainingCards ->
                        if (backStack.lastOrNull() == key) {
                            if (hasRemainingCards) {
                                goBack()
                            } else {
                                backStack.clear()
                                backStack.add(CardAddKey)
                            }
                        }
                    },
                )
            }
            entry<WebViewKey> { key ->
                WebViewScreen(url = key.url, onBackClick = ::goBack)
            }
        },
    )
}
