package com.cardy.android.presentation.carddetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray550
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.core.designsystem.theme.remainingBottomPadding
import com.cardy.android.core.designsystem.theme.remainingTopPadding
import com.cardy.android.presentation.carddetail.component.CardDeleteDialog
import com.cardy.android.presentation.carddetail.component.CardDetailHeader
import com.cardy.android.presentation.carddetail.component.CardDetailSummary
import com.cardy.android.presentation.carddetail.model.CardDetailUiModel
import com.cardy.android.presentation.carddetail.model.dummyCardDetail

@Composable
fun CardDetailScreen(
    cardId: String,
    onBackClick: () -> Unit,
    onDeleted: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CardDetailViewModel = hiltViewModel(),
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentOnDeleted by rememberUpdatedState(onDeleted)

    LaunchedEffect(cardId) { viewModel.load(cardId) }
    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.event.collect { event ->
                when (event) {
                    is CardDetailEvent.Deleted -> currentOnDeleted(event.hasRemainingCards)
                }
            }
        }
    }

    CardDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onRetryClick = { viewModel.load(cardId) },
        onDeleteClick = { viewModel.delete(cardId) },
        modifier = modifier,
    )
}

@Composable
private fun CardDetailContent(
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
            .background(White)
            .padding(
                start = 20.dp,
                top = remainingTopPadding(56.dp),
                end = 20.dp,
                bottom = remainingBottomPadding(30.dp),
            ),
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
                Text(text = "카드를 삭제하지 못했어요. 다시 시도해 주세요.", color = Gray900)
            }
            Text(
                text = "이 카드 삭제하기",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .noRippleClickable(enabled = !uiState.isDeleting) { showDeleteDialog = true }
                    .padding(vertical = 12.dp),
                color = Gray550,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                textDecoration = TextDecoration.Underline,
            )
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
private fun CardDetailBody(card: CardDetailUiModel) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CardDetailSummary(card = card)
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "이 카드의 혜택",
                color = Gray900,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 20.sp,
            )
            if (card.limitBasis.isNotBlank()) {
                Text(text = card.limitBasis, color = Gray550, fontSize = 12.sp, lineHeight = 14.sp)
            }
        }
        card.benefits.forEach { benefit ->
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = benefit.title,
                    color = Gray900,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 18.sp,
                )
                if (benefit.limit.isNotBlank()) {
                    Text(text = benefit.limit, color = Gray550, fontSize = 12.sp, lineHeight = 14.sp)
                }
            }
        }
        if (card.notice.isNotBlank()) {
            Text(text = card.notice, color = Gray550, fontSize = 12.sp, lineHeight = 19.sp)
        }
    }
}

@Composable
private fun CardDetailPreview(uiState: CardDetailUiState) {
    CardyTheme {
        CardDetailContent(
            uiState = uiState,
            onBackClick = {},
            onRetryClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview(name = "카드 상세", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardDetailLoadedPreview() {
    CardDetailPreview(uiState = CardDetailUiState(card = dummyCardDetail, isLoading = false))
}

@Preview(name = "카드 상세 · 로딩", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardDetailLoadingPreview() {
    CardDetailPreview(uiState = CardDetailUiState())
}

@Preview(name = "카드 상세 · 오류", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardDetailErrorPreview() {
    CardDetailPreview(uiState = CardDetailUiState(isLoading = false, isError = true))
}
