package com.cardy.android.presentation.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.rememberNavBackStack
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.main.component.MainBottomBar

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(HomeKey)

    fun selectTab(tab: MainTab) {
        if (backStack.lastOrNull() == tab.key) return
        while (backStack.size > 1) backStack.removeLastOrNull()
        if (tab != MainTab.HOME) backStack.add(tab.key)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = CardyTheme.colors.white,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            MainBottomBar(
                currentKey = backStack.lastOrNull(),
                onTabClick = ::selectTab,
            )
        },
    ) { innerPadding ->
        CardyNavDisplay(
            backStack = backStack,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
        )
    }
}
