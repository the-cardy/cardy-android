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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray550
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.core.designsystem.theme.remainingBottomPadding
import com.cardy.android.core.designsystem.theme.remainingTopPadding
import com.cardy.android.presentation.home.component.HomeHeader
import com.cardy.android.presentation.home.component.HomeLegalLinks
import com.cardy.android.presentation.home.component.MyCardListItem
import com.cardy.android.presentation.home.model.dummyHomeCards

@Composable
fun HomeScreen(
    onAddClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onNoCards: () -> Unit,
    onPrivacyClick: () -> Unit,
    onTermsClick: () -> Unit,
    onSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isLoading, uiState.isError, uiState.cards.isEmpty()) {
        if (!uiState.isLoading && !uiState.isError && uiState.cards.isEmpty()) onNoCards()
    }

    HomeContent(
        uiState = uiState,
        onAddClick = onAddClick,
        onCardClick = onCardClick,
        onRetryClick = viewModel::observeCards,
        onPrivacyClick = onPrivacyClick,
        onTermsClick = onTermsClick,
        onSupportClick = onSupportClick,
        modifier = modifier,
    )
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onAddClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onRetryClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    onTermsClick: () -> Unit,
    onSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .padding(
                start = 20.dp,
                top = remainingTopPadding(64.dp),
                end = 20.dp,
                bottom = remainingBottomPadding(40.dp),
            ),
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
                    color = Gray550,
                )

                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(items = uiState.cards, key = { it.id }) { card ->
                        MyCardListItem(card = card, onClick = { onCardClick(card.id) })
                    }
                }
            }
        }
        HomeLegalLinks(
            onPrivacyClick = onPrivacyClick,
            onTermsClick = onTermsClick,
            onSupportClick = onSupportClick,
        )
    }
}

@Composable
private fun HomePreview(uiState: HomeUiState) {
    CardyTheme {
        HomeContent(
            uiState = uiState,
            onAddClick = {},
            onCardClick = {},
            onRetryClick = {},
            onPrivacyClick = {},
            onTermsClick = {},
            onSupportClick = {},
        )
    }
}

@Preview(name = "내 카드 목록", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun HomeCardsPreview() {
    HomePreview(uiState = HomeUiState(cards = dummyHomeCards, isLoading = false))
}
