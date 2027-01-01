package com.cardy.android.core.designsystem.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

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
