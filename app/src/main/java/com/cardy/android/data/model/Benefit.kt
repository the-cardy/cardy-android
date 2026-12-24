package com.cardy.android.data.model

import com.cardy.android.data.local.dto.response.BenefitDto

data class Benefit(
    val title: String,
    val limit: String,
)

fun BenefitDto.toModel(): Benefit = Benefit(
    title = title,
    limit = limit,
)
