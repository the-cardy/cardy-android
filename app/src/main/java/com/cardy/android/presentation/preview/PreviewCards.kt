package com.cardy.android.presentation.preview

import com.cardy.android.data.model.Benefit
import com.cardy.android.data.model.Card

internal val previewCards = listOf(
    Card(
        id = "SH-001",
        issuer = "신한",
        issuerSearchNames = listOf("신한카드"),
        name = "신한카드 Mr.Life",
        type = "신용카드",
        baseline = "지난달 실적이 30만원 이상이면 받을 수 있어요",
        limitBasis = "월 한도는 실적 30만원 기준이에요",
        summary = "공과금·편의점·병원 10% 할인",
        benefits = listOf(
            Benefit("공과금·통신 10% 할인", "월 최대 3,000원"),
            Benefit("편의점·병원·약국·세탁 10% 할인", "밤 할인과 합쳐 월 최대 10,000원"),
            Benefit("밤 온라인쇼핑·택시·음식점·카페 10% 할인", "밤 9시~오전 9시, 편의점 등과 합쳐 월 최대 10,000원"),
            Benefit("토·일 대형마트 10% 할인", "주유와 합쳐 월 최대 3,000원"),
            Benefit("토·일 주유 리터당 60원 할인", "대형마트와 합쳐 월 최대 3,000원"),
        ),
        notice = "2026.12.23 카드사 공식 안내 기준이에요. 1회 한도, 횟수 제한, 대상 가맹점은 카드사에서 확인해 주세요.",
        source = "",
        checkedAt = "2026-12-23",
    ),
    Card(
        id = "WR-001",
        issuer = "우리",
        issuerSearchNames = listOf("우리카드"),
        name = "카드의정석2 SHOPPING+",
        type = "신용카드",
        baseline = "지난달 국내 실적이 30만원 이상이면 받을 수 있어요",
        limitBasis = "월 한도는 실적 30만원 기준이에요",
        summary = "온라인·오프라인 쇼핑 10% 할인",
        benefits = listOf(Benefit("온라인·오프라인 쇼핑 10% 할인", "카드사 안내 기준")),
        notice = "",
        source = "",
        checkedAt = "",
    ),
    Card(
        id = "KB-001",
        issuer = "KB국민",
        issuerSearchNames = listOf("국민카드", "KB카드"),
        name = "노리2 체크카드(KB Pay)",
        type = "체크카드",
        baseline = "",
        limitBasis = "",
        summary = "스타벅스·커피빈 10% 할인",
        benefits = listOf(Benefit("스타벅스·커피빈 10% 할인", "")),
        notice = "",
        source = "",
        checkedAt = "",
    ),
)
