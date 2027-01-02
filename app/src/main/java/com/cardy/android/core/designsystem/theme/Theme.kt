package com.cardy.android.core.designsystem.theme

import androidx.activity.compose.LocalActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LocalCardyColorProvider = staticCompositionLocalOf {
    defaultCardyColors
}

val LocalCardyTypographyProvider = staticCompositionLocalOf {
    defaultCardyTypography
}

@Composable
fun CardyTheme(
    colors: CardyColors = defaultCardyColors,
    typography: CardyTypography = defaultCardyTypography,
    content: @Composable () -> Unit,
) {
    val view = LocalView.current
    val activity = LocalActivity.current
    if (!view.isInEditMode) {
        SideEffect {
            activity?.window?.let { window ->
                WindowCompat.getInsetsController(window, view)
                    .isAppearanceLightStatusBars = true
            }
        }
    }

    CompositionLocalProvider(
        LocalCardyColorProvider provides colors,
        LocalCardyTypographyProvider provides typography,
    ) {
        MaterialTheme(
            content = content,
        )
    }
}

object CardyTheme {
    val colors: CardyColors
        @Composable
        @ReadOnlyComposable
        get() = LocalCardyColorProvider.current
    val typography: CardyTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalCardyTypographyProvider.current
}
