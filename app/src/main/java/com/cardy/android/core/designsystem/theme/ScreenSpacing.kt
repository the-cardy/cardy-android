package com.cardy.android.core.designsystem.theme

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun remainingTopPadding(total: Dp): Dp {
    val density = LocalDensity.current
    val inset = with(density) { WindowInsets.safeDrawing.getTop(this).toDp() }
    return (total - inset).coerceAtLeast(0.dp)
}

@Composable
fun remainingBottomPadding(total: Dp): Dp {
    val density = LocalDensity.current
    val inset = with(density) { WindowInsets.safeDrawing.getBottom(this).toDp() }
    return (total - inset).coerceAtLeast(0.dp)
}
