package com.cardy.android.presentation.home.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeHeader(cardCount: Int, onAddClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "내 카드",
                modifier = Modifier.weight(1f),
                style = TextStyle(fontSize = 22.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold),
                color = HomeColors.Text,
            )
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .semantics { contentDescription = "카드 추가" }
                    .clickable(role = Role.Button, onClick = onAddClick),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "+",
                    style = TextStyle(fontSize = 26.sp, lineHeight = 32.sp),
                    color = HomeColors.Add,
                )
            }
        }
        Text(
            text = "카드 ${cardCount}장 · 누르면 혜택을 볼 수 있어요",
            style = TextStyle(fontSize = 13.sp, lineHeight = 18.sp),
            color = HomeColors.SecondaryText,
        )
    }
}
