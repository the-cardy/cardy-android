package com.cardy.android.presentation.carddetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun CardDetailRoute(
    cardId: String,
    onBackClick: () -> Unit,
    onDeleted: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CardDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(cardId) { viewModel.load(cardId) }
    LaunchedEffect(uiState.isDeleted) {
        if (uiState.isDeleted) onDeleted()
    }

    CardDetailScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onRetryClick = { viewModel.load(cardId) },
        onDeleteClick = { viewModel.delete(cardId) },
        modifier = modifier,
    )
}
