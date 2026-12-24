package com.cardy.android.presentation.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.preview.previewCards

@Preview(name = "홈 · 헤더", showBackground = true, widthDp = 375)
@Composable
private fun HomeHeaderPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        Column(modifier = Modifier.padding(20.dp)) {
            HomeHeader(cardCount = previewCards.size, onAddClick = {})
        }
    }
}

@Preview(name = "홈 · 카드 항목", showBackground = true, widthDp = 375)
@Composable
private fun MyCardListItemPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            previewCards.forEach { card ->
                MyCardListItem(card = card, onClick = {})
            }
        }
    }
}

@Preview(name = "홈 · 약관 링크", showBackground = true, widthDp = 375)
@Composable
private fun HomeLegalLinksPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        Column(modifier = Modifier.padding(20.dp)) {
            HomeLegalLinks(onPrivacyClick = {}, onTermsClick = {})
        }
    }
}
