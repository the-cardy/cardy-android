package com.cardy.android.presentation.carddetail

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.preview.previewCards

@Preview(name = "카드 상세 · 혜택", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun CardDetailScreenPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardDetailScreen(
            uiState = CardDetailUiState(card = previewCards.first(), isLoading = false),
            onBackClick = {},
            onRetryClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview(name = "카드 상세 · 체크카드", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun DebitCardDetailPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardDetailScreen(
            uiState = CardDetailUiState(card = previewCards.last(), isLoading = false),
            onBackClick = {},
            onRetryClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview(name = "카드 상세 · 로딩", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun CardDetailLoadingPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardDetailScreen(
            uiState = CardDetailUiState(),
            onBackClick = {},
            onRetryClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview(name = "카드 상세 · 오류", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun CardDetailErrorPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardDetailScreen(
            uiState = CardDetailUiState(isLoading = false, isError = true),
            onBackClick = {},
            onRetryClick = {},
            onDeleteClick = {},
        )
    }
}
