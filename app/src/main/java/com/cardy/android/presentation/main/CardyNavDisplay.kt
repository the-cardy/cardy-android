package com.cardy.android.presentation.main

import androidx.activity.compose.BackHandler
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
    "https://jwnnoh.notion.site/cardy-e72d26d728d748519653eab338531923"
private const val TERMS_URL =
    "https://jwnnoh.notion.site/cardy-bcf59f58ad754be6a140f35767c9d678"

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
                    onPrivacyClick = { navigateFrom(OnboardingKey, WebViewKey(PRIVACY_URL)) },
                )
            }
            entry<CardAddKey> {
                fun exitCardAdd() {
                    if (backStack.lastOrNull() != CardAddKey) return
                    if (backStack.size > 1) {
                        goBack()
                    } else {
                        backStack[0] = OnboardingKey
                    }
                }

                BackHandler(enabled = backStack.size == 1, onBack = ::exitCardAdd)
                CardAddScreen(
                    onBackClick = ::exitCardAdd,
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
