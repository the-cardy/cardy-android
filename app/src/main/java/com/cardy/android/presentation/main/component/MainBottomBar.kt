package com.cardy.android.presentation.main.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.cardy.android.core.designsystem.theme.ScreenMaxWidth
import com.cardy.android.presentation.main.MainTab

@Composable
fun MainBottomBar(currentKey: NavKey?, onTabClick: (MainTab) -> Unit, modifier: Modifier = Modifier) {
    NavigationBar(modifier = modifier) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = ScreenMaxWidth)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                MainTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = tab.key == currentKey,
                        onClick = { onTabClick(tab) },
                        icon = { Text(text = tab.label) },
                    )
                }
            }
        }
    }
}
