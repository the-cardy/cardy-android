package com.cardy.android.presentation.carddetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.data.model.Card
import com.cardy.android.presentation.carddetail.component.CardDeleteDialog
import com.cardy.android.presentation.carddetail.component.CardDetailHeader
import com.cardy.android.presentation.carddetail.component.CardDetailSummary
import com.cardy.android.presentation.home.component.HomeColors

@Composable
fun CardDetailScreen(
    uiState: CardDetailUiState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HomeColors.Background)
            .padding(start = 20.dp, top = 56.dp, end = 20.dp, bottom = 42.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CardDetailHeader(onBackClick = onBackClick)
        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            when {
                uiState.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                uiState.isError || uiState.card == null -> Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(text = "카드를 불러오지 못했어요")
                    Button(onClick = onRetryClick) { Text(text = "다시 시도") }
                }
                else -> CardDetailBody(card = uiState.card)
            }
        }
        if (uiState.card != null && !uiState.isLoading && !uiState.isError) {
            if (uiState.deleteError) {
                Text(text = "카드를 삭제하지 못했어요. 다시 시도해 주세요.", color = HomeColors.Text)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "이 카드 삭제하기",
                    modifier = Modifier.clickable(enabled = !uiState.isDeleting) { showDeleteDialog = true }
                        .padding(vertical = 12.dp),
                    style = TextStyle(fontSize = 12.sp, lineHeight = 16.sp, textDecoration = TextDecoration.Underline),
                    color = HomeColors.SecondaryText,
                )
            }
        }
    }

    if (showDeleteDialog) {
        CardDeleteDialog(
            onDismiss = { showDeleteDialog = false },
            onConfirm = {
                showDeleteDialog = false
                onDeleteClick()
            },
        )
    }
}

@Composable
private fun CardDetailBody(card: Card) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CardDetailSummary(card = card)
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "이 카드의 혜택",
                style = TextStyle(fontSize = 17.sp, lineHeight = 23.sp, fontWeight = FontWeight.Bold),
                color = HomeColors.Text,
            )
            if (card.limitBasis.isNotBlank()) {
                Text(
                    text = card.limitBasis,
                    style = TextStyle(fontSize = 12.sp, lineHeight = 18.sp),
                    color = HomeColors.SecondaryText,
                )
            }
        }
        card.benefits.forEach { benefit ->
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = benefit.title,
                    style = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold),
                    color = HomeColors.Text,
                )
                if (benefit.limit.isNotBlank()) {
                    Text(
                        text = benefit.limit,
                        style = TextStyle(fontSize = 12.sp, lineHeight = 18.sp),
                        color = HomeColors.SecondaryText,
                    )
                }
            }
        }
        if (card.notice.isNotBlank()) {
            Text(
                text = card.notice,
                style = TextStyle(fontSize = 12.sp, lineHeight = 19.sp),
                color = HomeColors.SecondaryText,
            )
        }
    }
}
