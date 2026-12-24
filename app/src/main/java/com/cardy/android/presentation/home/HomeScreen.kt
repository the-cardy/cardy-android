package com.cardy.android.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.home.component.HomeColors
import com.cardy.android.presentation.home.component.HomeHeader
import com.cardy.android.presentation.home.component.HomeLegalLinks
import com.cardy.android.presentation.home.component.MyCardListItem
import com.cardy.android.presentation.preview.previewCards

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onAddClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var legalTitle by rememberSaveable { mutableStateOf<String?>(null) }

    HomeContent(
        uiState = uiState,
        onAddClick = onAddClick,
        onCardClick = onCardClick,
        onRetryClick = onRetryClick,
        onPrivacyClick = { legalTitle = "개인정보처리방침" },
        onTermsClick = { legalTitle = "이용약관" },
        modifier = modifier,
    )

    legalTitle?.let { title ->
        AlertDialog(
            onDismissRequest = { legalTitle = null },
            title = { Text(text = title) },
            text = { Text(text = "문서를 준비하고 있어요.") },
            confirmButton = {
                TextButton(onClick = { legalTitle = null }) { Text(text = "확인") }
            },
        )
    }
}


@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onAddClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onRetryClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    onTermsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HomeColors.Background)
            .padding(start = 20.dp, top = 64.dp, end = 20.dp, bottom = 40.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        HomeHeader(cardCount = uiState.cards.size, onAddClick = onAddClick)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                uiState.isError -> Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(text = "카드를 불러오지 못했어요")
                    Button(onClick = onRetryClick) { Text(text = "다시 시도") }
                }

                uiState.cards.isEmpty() -> Text(
                    text = "아직 등록한 카드가 없어요",
                    modifier = Modifier.align(Alignment.Center),
                    color = HomeColors.SecondaryText,
                )

                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(items = uiState.cards, key = { it.id }) { card ->
                        MyCardListItem(card = card, onClick = { onCardClick(card.id) })
                    }
                }
            }
        }
        HomeLegalLinks(onPrivacyClick = onPrivacyClick, onTermsClick = onTermsClick)
    }
}

@Preview(name = "내 카드 목록", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun HomeContentPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        HomeContent(
            uiState = HomeUiState(
                cards = previewCards,
                isLoading = false,
            ),
            onAddClick = {},
            onCardClick = {},
            onRetryClick = {},
            onPrivacyClick = {},
            onTermsClick = {},
        )
    }
}


@Preview(name = "홈 · 카드 없음", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun HomeEmptyPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        HomeScreen(
            uiState = HomeUiState(isLoading = false),
            onAddClick = {},
            onCardClick = {},
            onRetryClick = {},
        )
    }
}

@Preview(name = "홈 · 불러오는 중", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun HomeLoadingPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        HomeScreen(
            uiState = HomeUiState(),
            onAddClick = {},
            onCardClick = {},
            onRetryClick = {},
        )
    }
}

@Preview(name = "홈 · 불러오기 실패", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun HomeErrorPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        HomeScreen(
            uiState = HomeUiState(isLoading = false, isError = true),
            onAddClick = {},
            onCardClick = {},
            onRetryClick = {},
        )
    }
}
