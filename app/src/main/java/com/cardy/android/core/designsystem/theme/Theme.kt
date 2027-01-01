package com.cardy.android.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalCardyColors = staticCompositionLocalOf { defaultCardyColors }
val LocalCardyTypography = staticCompositionLocalOf<CardyTypography>{ error("No Typography Provide")}

@Composable
fun CardyTheme(
    color: CardyColors = defaultCardyColors,
    typography: CardyTypography = defaultCardyTypography,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalCardyColors provides color,
        LocalCardyTypography provides typography,
    ) {
        content()
    }
}

object CardyTheme {
    val colors: CardyColors
        @Composable
        get() = LocalCardyColors.current
    val typography: CardyTypography
        @Composable
        get() = LocalCardyTypography.current
}
