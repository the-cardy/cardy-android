package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.preview.previewCards

@Preview(name = "카드 상세 · 헤더와 카드 정보", showBackground = true, widthDp = 375)
@Composable
private fun CardDetailSummaryPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            CardDetailHeader(onBackClick = {})
            CardDetailSummary(card = previewCards.first())
        }
    }
}
