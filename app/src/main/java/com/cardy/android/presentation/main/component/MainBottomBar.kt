package com.cardy.android.presentation.main.component

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import com.cardy.android.presentation.main.MainTab

@Composable
fun MainBottomBar(currentKey: NavKey?, onTabClick: (MainTab) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(modifier = modifier) {
        MainTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab.key == currentKey,
                onClick = { onTabClick(tab) },
                icon = { Text(text = tab.label) },
            )
        }
    }
}
