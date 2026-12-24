package com.cardy.android.core.common.extension

import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role

fun Modifier.noRippleClickable(enabled: Boolean = true, role: Role? = Role.Button, onClick: () -> Unit): Modifier =
    clickable(
        interactionSource = null,
        indication = null,
        enabled = enabled,
        role = role,
        onClick = onClick,
    )
