package com.cardy.android.data.local.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CardDto(
    @SerialName("id") val id: String,
    @SerialName("issuer") val issuer: String,
    @SerialName("issuerSearchNames") val issuerSearchNames: List<String>,
    @SerialName("name") val name: String,
    @SerialName("type") val type: String,
    @SerialName("baseline") val baseline: String,
    @SerialName("limitBasis") val limitBasis: String,
    @SerialName("summary") val summary: String,
    @SerialName("benefits") val benefits: List<BenefitDto>,
    @SerialName("notice") val notice: String,
    @SerialName("source") val source: String,
    @SerialName("checkedAt") val checkedAt: String,
)
