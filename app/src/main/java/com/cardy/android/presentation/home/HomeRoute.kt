package com.cardy.android.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun HomeRoute(
    onAddClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onNoCards: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoading, uiState.isError, uiState.cards.isEmpty()) {
        if (!uiState.isLoading && !uiState.isError && uiState.cards.isEmpty()) onNoCards()
    }

    HomeScreen(
        uiState = uiState,
        onAddClick = onAddClick,
        onCardClick = onCardClick,
        onRetryClick = viewModel::observeCards,
        modifier = modifier,
    )
}
