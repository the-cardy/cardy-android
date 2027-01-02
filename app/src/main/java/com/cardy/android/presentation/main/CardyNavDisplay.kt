package com.cardy.android.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.common.navigation.MyCardKey
import com.cardy.android.core.common.navigation.MyPageKey
import com.cardy.android.core.common.navigation.PaymentHistoryKey
import com.cardy.android.presentation.card.mycard.MyCardScreen
import com.cardy.android.presentation.home.HomeScreen
import com.cardy.android.presentation.mypage.MyPageScreen
import com.cardy.android.presentation.payment.history.PaymentHistoryScreen

@Composable
fun CardyNavDisplay(backStack: NavBackStack<NavKey>, modifier: Modifier = Modifier) {
    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<HomeKey> { HomeScreen() }
            entry<MyCardKey> { MyCardScreen() }
            entry<PaymentHistoryKey> { PaymentHistoryScreen() }
            entry<MyPageKey> { MyPageScreen() }
        },
    )
}
