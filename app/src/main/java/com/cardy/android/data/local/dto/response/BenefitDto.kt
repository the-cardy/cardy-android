package com.cardy.android.data.local.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BenefitDto(
    @SerialName("title") val title: String,
    @SerialName("limit") val limit: String,
)
