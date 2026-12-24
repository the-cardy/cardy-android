package com.cardy.android.data.local.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CardsDto(
    @SerialName("updatedAt") val updatedAt: String,
    @SerialName("cards") val cards: List<CardDto>,
)
