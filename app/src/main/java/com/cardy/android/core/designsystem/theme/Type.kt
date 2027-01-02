package com.cardy.android.core.designsystem.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.cardy.android.R.font.pretendard_bold
import com.cardy.android.R.font.pretendard_medium
import com.cardy.android.R.font.pretendard_regular
import com.cardy.android.R.font.pretendard_semibold

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
    ),
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
     */
)

val Bold12 = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Bold,
    fontSize = 12.sp,
    lineHeight = 12.sp,
    letterSpacing = 0.sp,
)

val Regular15 = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Normal,
    fontSize = 15.sp,
    lineHeight = 15.sp,
    letterSpacing = 0.sp,
)

val Bold24 = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Bold,
    fontSize = 24.sp,
    lineHeight = 24.sp,
    letterSpacing = 0.sp,
)

val Pretendard = FontFamily(
    Font(pretendard_bold, FontWeight.Bold),
    Font(pretendard_semibold, FontWeight.SemiBold),
    Font(pretendard_medium, FontWeight.Medium),
    Font(pretendard_regular, FontWeight.Normal),
)

@Immutable
data class CardyTypography(

    val display: TextStyle,

    val title1: TextStyle,
    val title2: TextStyle,
    val title3: TextStyle,
    val title4: TextStyle,

    val subtitle1: TextStyle,
    val subtitle2: TextStyle,

    val body1: TextStyle,
    val body2: TextStyle,
    val body3: TextStyle,

    val caption1: TextStyle,
    val caption2: TextStyle,
    val caption3: TextStyle,

) {
    val allTypography: List<Pair<String, TextStyle>>
        get() = listOf(
            "display" to display,

            "title1" to title1,
            "title2" to title2,
            "title3" to title3,
            "title4" to title4,

            "subtitle1" to subtitle1,
            "subtitle2" to subtitle2,

            "body1" to body1,
            "body2" to body2,
            "body3" to body3,

            "caption1" to caption1,
            "caption2" to caption2,
            "caption3" to caption3,
        )
}

val defaultCardyTypography: CardyTypography
    @Composable
    get() {
        val baseStyle =
            TextStyle(fontFamily = Pretendard, color = defaultCardyColors.textPrimary, letterSpacing = (-0.02).em)

        return CardyTypography(
            display = baseStyle.copy(fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 38.sp),

            title1 = baseStyle.copy(fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 36.sp),
            title2 = baseStyle.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp, lineHeight = 30.sp),
            title3 = baseStyle.copy(fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 28.sp),
            title4 = baseStyle.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 26.sp),

            subtitle1 = baseStyle.copy(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 24.sp),
            subtitle2 = baseStyle.copy(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp),

            body1 = baseStyle.copy(fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 24.sp),
            body2 = baseStyle.copy(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
            body3 = baseStyle.copy(fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),

            caption1 = baseStyle.copy(fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 20.sp),
            caption2 = baseStyle.copy(fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 20.sp),
            caption3 = baseStyle.copy(fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
        )
    }

@Preview(showBackground = true)
@Composable
private fun CardyTypographyPreview() {
    CardyTheme {
        val typographyList = CardyTheme.typography.allTypography

        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            typographyList.forEach { (name, style) ->
                Text(
                    text = name,
                    style = style,
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }
        }
    }
}
