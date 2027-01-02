package com.cardy.android.core.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val White = Color(0xFFFFFFFF)
val Gray100 = Color(0xFFF0F0F0)
val Gray200 = Color(0xFFEBEBEB)
val Gray300 = Color(0xFFE0E0E0)
val Gray350 = Color(0xFFCCCCCC)
val Gray400 = Color(0xFFB3B3B3)
val Gray500 = Color(0xFF999999)
val Gray550 = Color(0xFF808080)
val Gray600 = Color(0xFF777777)
val Gray700 = Color(0xFF555555)
val Gray800 = Color(0xFF333333)
val Gray900 = Color(0xFF212121)
val Black = Color(0xFF000000)

// Base Color
private val white = Color(0xFFFFFFFF)
private val black = Color(0xFF000000)
private val background = Color(0xFFF4F5F9)

// Primary Color
private val blue300 = Color(0xFF7C92FF)
private val blue500 = Color(0xFF3B5BFF)
private val blue600 = Color(0xFF2A4AED)
private val blue900 = Color(0xFF141E55)

// Neutral Color
private val gray10 = Color(0xFFF4F5F8)
private val gray30 = Color(0xFFEEF0F6)
private val gray50 = Color(0xFFE3E5EC)
private val gray70 = Color(0xFFD8DAE0)
private val gray100 = Color(0xFFC5C7CD)
private val gray200 = Color(0xFFA9ABB5)
private val gray300 = Color(0xFF8C8F9C)
private val gray400 = Color(0xFF6F7383)
private val gray500 = Color(0xFF52576A)
private val gray600 = Color(0xFF444958)
private val gray700 = Color(0xFF373A47)
private val gray800 = Color(0xFF292C35)
private val gray900 = Color(0xFF1B1D23)

// gra
private val gra50 = SolidColor(Color.White.copy(alpha = 0.8f))
private val gra100 = Brush.verticalGradient(colors = listOf(Color(0xFFE4E5EE), Color(0xFFD5D7E7)))
private val gra200 = Brush.verticalGradient(colors = listOf(Color(0xFFE3E4ED), Color(0xFFD7D9E8)))
private val gra300 = Brush.verticalGradient(colors = listOf(Color(0xFFA3B2FF), Color(0xFF5D78FF)))
private val gra400 = Brush.verticalGradient(colors = listOf(Color(0xFF899CFE), Color(0xFF3B5BFE)))

@Immutable
data class CardyColors(

    // Base Color
    val white: Color,
    val black: Color,
    val background: Color,

    // Primary Color
    val blue300: Color,
    val blue500: Color,
    val blue600: Color,
    val blue900: Color,

    // Neutral Color
    val gray10: Color,
    val gray30: Color,
    val gray50: Color,
    val gray70: Color,
    val gray100: Color,
    val gray200: Color,
    val gray300: Color,
    val gray400: Color,
    val gray500: Color,
    val gray600: Color,
    val gray700: Color,
    val gray800: Color,
    val gray900: Color,

    // Action
    val actionPrimary: Color,
    val actionPressed: Color,
    val actionDisabled: Color,
    val actionAccent: Color,

    // Text
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val textDisabled: Color,
    val textBrand: Color,
    val textInverse: Color,

    // Background
    val bgPage: Color,
    val bgDefault: Color,
    val bgSubtle: Color,
    val bgMuted: Color,
    val bgBrand: Color,
    val bgSelected: Color,

    // Border
    val borderSubtle: Color,
    val borderDefault: Color,
    val borderStrong: Color,
    val borderFocus: Color,

    // Icon
    val iconDefault: Color,
    val iconSubtle: Color,
    val iconBrand: Color,
    val iconInverse: Color,

    // gra
    val gra50: Brush,
    val gra100: Brush,
    val gra200: Brush,
    val gra300: Brush,
    val gra400: Brush,

)

val defaultCardyColors = CardyColors(

    // Base Color
    white = white,
    black = black,
    background = background,

    // Primary Color
    blue300 = blue300,
    blue500 = blue500,
    blue600 = blue600,
    blue900 = blue900,

    // Neutral Color
    gray10 = gray10,
    gray30 = gray30,
    gray50 = gray50,
    gray70 = gray70,
    gray100 = gray100,
    gray200 = gray200,
    gray300 = gray300,
    gray400 = gray400,
    gray500 = gray500,
    gray600 = gray600,
    gray700 = gray700,
    gray800 = gray800,
    gray900 = gray900,

    // Action
    actionPrimary = blue500,
    actionPressed = blue600,
    actionDisabled = gray50,
    actionAccent = blue300,

    // Text
    textPrimary = gray900,
    textSecondary = gray500,
    textTertiary = gray400,
    textDisabled = gray200,
    textBrand = blue500,
    textInverse = white,

    // Background
    bgPage = background,
    bgDefault = white,
    bgSubtle = gray10,
    bgMuted = gray30,
    bgBrand = blue900,
    bgSelected = blue300.copy(alpha = 0.15f),

    // Border
    borderSubtle = gray50,
    borderDefault = gray70,
    borderStrong = gray300,
    borderFocus = blue500,

    // Icon
    iconDefault = gray600,
    iconSubtle = gray300,
    iconBrand = blue500,
    iconInverse = white,

    // gra
    gra50 = gra50,
    gra100 = gra100,
    gra200 = gra200,
    gra300 = gra300,
    gra400 = gra400,

)

@Preview(showBackground = true, heightDp = 1000)
@Composable
private fun CardyColorPreview() {
    CardyTheme {
        val colorGroups = with(CardyTheme.colors) {
            listOf(
                "Base" to listOf(
                    "white" to white,
                    "black" to black,
                    "background" to background,
                ),
                "Primary" to listOf(
                    "blue300" to blue300,
                    "blue500" to blue500,
                    "blue600" to blue600,
                    "blue900" to blue900,
                ),
                "Neutral" to listOf(
                    "gray10" to gray10,
                    "gray30" to gray30,
                    "gray50" to gray50,
                    "gray70" to gray70,
                    "gray100" to gray100,
                    "gray200" to gray200,
                    "gray300" to gray300,
                    "gray400" to gray400,
                    "gray500" to gray500,
                    "gray600" to gray600,
                    "gray700" to gray700,
                    "gray800" to gray800,
                    "gray900" to gray900,
                ),
                "Action" to listOf(
                    "actionPrimary" to actionPrimary,
                    "actionPressed" to actionPressed,
                    "actionDisabled" to actionDisabled,
                    "actionAccent" to actionAccent,
                ),
                "Text" to listOf(
                    "textPrimary" to textPrimary,
                    "textSecondary" to textSecondary,
                    "textTertiary" to textTertiary,
                    "textDisabled" to textDisabled,
                    "textBrand" to textBrand,
                    "textInverse" to textInverse,
                ),
                "Background" to listOf(
                    "bgPage" to bgPage,
                    "bgDefault" to bgDefault,
                    "bgSubtle" to bgSubtle,
                    "bgMuted" to bgMuted,
                    "bgBrand" to bgBrand,
                    "bgSelected" to bgSelected,
                ),
                "Border" to listOf(
                    "borderSubtle" to borderSubtle,
                    "borderDefault" to borderDefault,
                    "borderStrong" to borderStrong,
                    "borderFocus" to borderFocus,
                ),
                "Icon" to listOf(
                    "iconDefault" to iconDefault,
                    "iconSubtle" to iconSubtle,
                    "iconBrand" to iconBrand,
                    "iconInverse" to iconInverse,
                ),
            )
        }

        val allGradients = with(CardyTheme.colors) {
            listOf(
                "gra50" to gra50,
                "gra100" to gra100,
                "gra200" to gra200,
                "gra300" to gra300,
                "gra400" to gra400,
            )
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            colorGroups.forEach { (category, colorList) ->
                Text(
                    text = category,
                    style = CardyTheme.typography.title4,
                )

                FlowRow(
                    maxItemsInEachRow = 6,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    colorList.forEach { (_, color) ->
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(color),
                        )
                    }
                }
            }

            Text(
                text = "gra",
                style = CardyTheme.typography.title4,
            )

            FlowRow(
                maxItemsInEachRow = 6,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                allGradients.forEach { (_, brush) ->
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(brush),
                    )
                }
            }
        }
    }
}
