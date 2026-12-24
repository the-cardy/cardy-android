package com.cardy.android.presentation.cardadd.model

import com.cardy.android.data.model.Card
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

data class CardAddUiModel(
    val id: String,
    val issuer: String,
    val name: String,
    val type: String,
    val issuerSearchNames: ImmutableList<String> = persistentListOf(),
    val imageUrl: String? = null,
    val isAdded: Boolean = false,
)

fun Card.toUiModel(isAdded: Boolean) = CardAddUiModel(
    id = id,
    issuer = issuer,
    name = name,
    type = type,
    issuerSearchNames = issuerSearchNames.toImmutableList(),
    isAdded = isAdded,
)

val dummyCards = persistentListOf(
    CardAddUiModel(id = "SH-001", issuer = "신한", name = "신한카드 Mr.Life", type = "신용카드"),
    CardAddUiModel(id = "WR-001", issuer = "우리", name = "카드의정석2 SHOPPING+", type = "신용카드"),
    CardAddUiModel(id = "KB-001", issuer = "KB국민", name = "노리2 체크카드(KB Pay)", type = "체크카드"),
    CardAddUiModel(id = "SH-002", issuer = "신한", name = "신한카드 SOL트래블 체크", type = "체크카드"),
)
