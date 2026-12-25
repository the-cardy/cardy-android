package com.cardy.android.presentation.carddetail.model

import com.cardy.android.data.model.Card
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

data class CardDetailBenefitUiModel(val title: String, val limit: String)

data class CardDetailUiModel(
    val id: String,
    val issuer: String,
    val name: String,
    val type: String,
    val baseline: String,
    val limitBasis: String,
    val benefits: ImmutableList<CardDetailBenefitUiModel>,
    val notice: String,
)

fun Card.toDetailUiModel() = CardDetailUiModel(
    id = id,
    issuer = issuer,
    name = name,
    type = type,
    baseline = baseline,
    limitBasis = limitBasis,
    benefits = benefits.map { CardDetailBenefitUiModel(it.title, it.limit) }.toImmutableList(),
    notice = notice,
)

val dummyCardDetail = CardDetailUiModel(
    id = "SH-001",
    issuer = "신한",
    name = "신한카드 Mr.Life",
    type = "신용카드",
    baseline = "지난달 실적이 30만원 이상이면 받을 수 있어요",
    limitBasis = "월 한도는 실적 30만원 기준이에요",
    benefits = persistentListOf(
        CardDetailBenefitUiModel("공과금·통신 10% 할인", "월 최대 3,000원"),
        CardDetailBenefitUiModel("편의점·병원·약국·세탁 10% 할인", "밤 할인과 합쳐 월 최대 10,000원"),
        CardDetailBenefitUiModel("밤 온라인쇼핑·택시·음식점·카페 10% 할인", "밤 9시~오전 9시, 편의점 등과 합쳐 월 최대 10,000원"),
        CardDetailBenefitUiModel("토·일 대형마트 10% 할인", "주유와 합쳐 월 최대 3,000원"),
        CardDetailBenefitUiModel("토·일 주유 리터당 60원 할인", "대형마트와 합쳐 월 최대 3,000원"),
    ),
    notice = "2026.12.23 카드사 공식 안내 기준이에요. 1회 한도, 횟수 제한, 대상 가맹점은 카드사에서 확인해 주세요.",
)
