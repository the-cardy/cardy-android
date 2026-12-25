package com.cardy.android.presentation.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray550
import com.cardy.android.core.designsystem.theme.Gray800
import com.cardy.android.core.designsystem.theme.Gray900

@Composable
fun HomeHeader(cardCount: Int, onAddClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "내 카드",
                modifier = Modifier.weight(1f),
                color = Gray900,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 30.sp,
            )
            Text(
                text = "+",
                modifier = Modifier
                    .size(32.dp)
                    .semantics { contentDescription = "카드 추가" }
                    .noRippleClickable(onClick = onAddClick),
                color = Gray800,
                fontSize = 26.sp,
                lineHeight = 32.sp,
            )
        }
        Text(
            text = "카드 ${cardCount}장 · 누르면 혜택을 볼 수 있어요",
            color = Gray550,
            fontSize = 13.sp,
            lineHeight = 18.sp,
        )
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun HomeHeaderPreview() {
    CardyTheme {
        HomeHeader(cardCount = 3, onAddClick = {})
    }
}
