package com.cardy.android.presentation.home.model

import com.cardy.android.data.model.Card
import kotlinx.collections.immutable.persistentListOf

data class HomeCardUiModel(val id: String, val issuer: String, val name: String, val type: String, val summary: String)

fun Card.toHomeUiModel() = HomeCardUiModel(
    id = id,
    issuer = issuer,
    name = name,
    type = type,
    summary = summary,
)

val dummyHomeCards = persistentListOf(
    HomeCardUiModel("SH-001", "신한", "신한카드 Mr.Life", "신용카드", "공과금·편의점·병원 10% 할인"),
    HomeCardUiModel("WR-001", "우리", "카드의정석2 SHOPPING+", "신용카드", "온라인·오프라인 쇼핑 10% 할인"),
    HomeCardUiModel("KB-001", "KB국민", "노리2 체크카드(KB Pay)", "체크카드", "스타벅스·커피빈 10% 할인"),
)
