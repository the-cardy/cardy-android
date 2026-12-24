package com.cardy.android.presentation.cardadd

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.cardy.android.R
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray100
import com.cardy.android.core.designsystem.theme.Gray300
import com.cardy.android.core.designsystem.theme.Gray500
import com.cardy.android.core.designsystem.theme.Gray600
import com.cardy.android.core.designsystem.theme.Gray800
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.core.designsystem.theme.remainingBottomPadding
import com.cardy.android.core.designsystem.theme.remainingTopPadding
import com.cardy.android.presentation.cardadd.component.CardAddItem
import com.cardy.android.presentation.cardadd.component.CardAddSearchField
import com.cardy.android.presentation.cardadd.model.CardAddUiModel
import com.cardy.android.presentation.cardadd.model.dummyCards
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableSet
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableSet

@Composable
fun CardAddScreen(
    onBackClick: () -> Unit,
    onAddComplete: () -> Unit,
    modifier: Modifier = Modifier,
    showBack: Boolean = true,
    viewModel: CardAddViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val cards by viewModel.cards.collectAsStateWithLifecycle()
    val isLoadFailed by viewModel.isLoadFailed.collectAsStateWithLifecycle()
    val currentOnAddComplete by rememberUpdatedState(onAddComplete)
    var query by rememberSaveable { mutableStateOf("") }
    var selectedIds by rememberSaveable { mutableStateOf(emptyList<String>()) }
    val newSelectedIds = remember(cards, selectedIds) {
        val addedIds = cards.filter { it.isAdded }.map { it.id }.toSet()
        (selectedIds - addedIds).toImmutableSet()
    }
    val searchedCards = remember(cards, query) {
        val keyword = query.toSearchText()
        cards
            .filter { card ->
                (card.issuerSearchNames + "").any { (it + card.name).toSearchText().contains(keyword) }
            }
            .sortedBy { it.isAdded }
            .toImmutableList()
    }

    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.event.collect { event ->
                when (event) {
                    CardAddEvent.AddCompleted -> currentOnAddComplete()
                    CardAddEvent.Failed -> Toast.makeText(context, "다시 시도해 주세요", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    CardAddContent(
        query = query,
        cards = searchedCards,
        selectedIds = newSelectedIds,
        isAllAdded = cards.isNotEmpty() && cards.all { it.isAdded },
        isLoadFailed = isLoadFailed,
        showBack = showBack,
        onBackClick = onBackClick,
        onRetryClick = viewModel::loadCards,
        onQueryChange = { query = it },
        onCardClick = { id ->
            selectedIds = if (id in selectedIds) selectedIds - id else selectedIds + id
        },
        onAddClick = { viewModel.addCards(newSelectedIds) },
        modifier = modifier,
    )
}

private fun String.toSearchText() = filter { it.isLetterOrDigit() }.lowercase()

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CardAddContent(
    query: String,
    cards: ImmutableList<CardAddUiModel>,
    selectedIds: ImmutableSet<String>,
    isAllAdded: Boolean,
    isLoadFailed: Boolean,
    showBack: Boolean,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onQueryChange: (String) -> Unit,
    onCardClick: (String) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 20.dp),
    ) {
        Spacer(modifier = Modifier.height(remainingTopPadding(64.dp)))

        if (showBack) {
            Icon(
                painter = painterResource(R.drawable.ic_back),
                contentDescription = "뒤로가기",
                modifier = Modifier
                    .size(20.dp)
                    .noRippleClickable(onClick = onBackClick),
                tint = Gray900,
            )

            Spacer(modifier = Modifier.height(14.dp))
        }

        Text(
            text = if (isAllAdded) "카드를 모두 추가했어요" else "추가할 카드를 골라 주세요",
            color = Gray900,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 30.sp,
        )

        Spacer(modifier = Modifier.height(14.dp))

        CardAddSearchField(query = query, onQueryChange = onQueryChange)

        if (isLoadFailed) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 114.dp),
                contentAlignment = Alignment.TopCenter,
            ) {
                Button(
                    onClick = onRetryClick,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gray100,
                        contentColor = Gray800,
                    ),
                ) {
                    Text(
                        text = "다시 시도",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        } else if (cards.isEmpty() && query.isNotEmpty()) {
            Text(
                text = "검색 결과가 없어요",
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 114.dp)
                    .align(Alignment.CenterHorizontally),
                color = Gray600,
                fontSize = 14.sp,
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (!isAllAdded) {
                    item {
                        Text(
                            text = "여러 장 고를 수 있어요",
                            color = Gray600,
                            fontSize = 13.sp,
                        )
                    }
                }

                items(items = cards, key = { it.id }) { card ->
                    CardAddItem(
                        card = card,
                        isSelected = card.id in selectedIds,
                        onClick = { onCardClick(card.id) },
                    )
                }
            }
        }

        if (!isAllAdded && !WindowInsets.isImeVisible) {
            Button(
                onClick = onAddClick,
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedIds.isNotEmpty(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gray800,
                    contentColor = White,
                    disabledContainerColor = Gray300,
                    disabledContentColor = Gray500,
                ),
                contentPadding = PaddingValues(vertical = 16.dp),
            ) {
                Text(
                    text = if (selectedIds.isEmpty()) "추가하기" else "${selectedIds.size}장 추가하기",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            Spacer(modifier = Modifier.height(remainingBottomPadding(40.dp)))
        }
    }
}

@Composable
private fun CardAddPreview(
    query: String = "",
    cards: ImmutableList<CardAddUiModel> = dummyCards,
    selectedIds: ImmutableSet<String> = persistentSetOf(),
    isLoadFailed: Boolean = false,
) {
    CardyTheme {
        CardAddContent(
            query = query,
            cards = cards,
            selectedIds = selectedIds,
            isAllAdded = cards.isNotEmpty() && cards.all { it.isAdded },
            isLoadFailed = isLoadFailed,
            showBack = true,
            onBackClick = {},
            onRetryClick = {},
            onQueryChange = {},
            onCardClick = {},
            onAddClick = {},
        )
    }
}

@Preview(name = "카드를 고름", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardAddSelectedPreview() {
    CardAddPreview(selectedIds = persistentSetOf("SH-001", "WR-001", "KB-001"))
}

@Preview(name = "검색 결과 없음", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardAddNoResultPreview() {
    CardAddPreview(query = "현대카드", cards = persistentListOf())
}

@Preview(name = "불러오기 실패", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardAddLoadFailedPreview() {
    CardAddPreview(cards = persistentListOf(), isLoadFailed = true)
}

@Preview(name = "모두 추가함", showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun CardAddAllAddedPreview() {
    CardAddPreview(cards = dummyCards.map { it.copy(isAdded = true) }.toImmutableList())
}
