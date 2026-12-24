package com.cardy.android.data.model

import com.cardy.android.data.local.dto.response.CardDto

data class Card(
    val id: String,
    val issuer: String,
    val issuerSearchNames: List<String>,
    val name: String,
    val type: String,
    val baseline: String,
    val limitBasis: String,
    val summary: String,
    val benefits: List<Benefit>,
    val notice: String,
    val source: String,
    val checkedAt: String,
)

fun CardDto.toModel(): Card = Card(
    id = id,
    issuer = issuer,
    issuerSearchNames = issuerSearchNames,
    name = name,
    type = type,
    baseline = baseline,
    limitBasis = limitBasis,
    summary = summary,
    benefits = benefits.map { it.toModel() },
    notice = notice,
    source = source,
    checkedAt = checkedAt,
)
