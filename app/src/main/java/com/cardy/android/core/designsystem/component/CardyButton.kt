package com.cardy.android.core.designsystem.component

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cardy.android.core.designsystem.theme.CardyTheme

enum class CardyButtonSize {
    SM,
    MD,
    LG,
}

enum class CardyButtonColor {
    BLUE,
    GRAY,
}

@Composable
fun CardyButton(
    modifier: Modifier = Modifier,
    size: CardyButtonSize = CardyButtonSize.LG,
    color: CardyButtonColor = CardyButtonColor.BLUE,
    text: String,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    var verticalPadding: Dp
    var horizontalPadding: Dp // 구현 방식이 고민입니다 ㅠ SM, MD의 넓이를 어떻게 할까요? LG는 양옆에 붙이고 padding을 줄거같습니다
    var textStyle: TextStyle
    var containerColor: Color
    var contentColor: Color

    when (size) {
        CardyButtonSize.SM -> {
            verticalPadding = 12.dp
            horizontalPadding = 53.dp
            textStyle = CardyTheme.typography.subtitle1
        }
        CardyButtonSize.MD -> {
            verticalPadding = 14.dp
            horizontalPadding = 116.dp
            textStyle = CardyTheme.typography.subtitle2
        }
        CardyButtonSize.LG -> {
            verticalPadding = 16.dp
            horizontalPadding = 155.dp
            textStyle = CardyTheme.typography.subtitle1
        }
    }

    when (color) {
        CardyButtonColor.BLUE -> {
            containerColor = when {
                !enabled -> CardyTheme.colors.actionDisabled
                isPressed -> CardyTheme.colors.actionPressed
                else -> CardyTheme.colors.actionPrimary
            }
            contentColor = when {
                !enabled -> CardyTheme.colors.textDisabled
                else -> CardyTheme.colors.textInverse
            }
        }
        CardyButtonColor.GRAY -> {
            containerColor = when {
                !enabled -> CardyTheme.colors.actionDisabled
                isPressed -> CardyTheme.colors.gray50
                else -> CardyTheme.colors.bgMuted
            }
            contentColor = when {
                !enabled -> CardyTheme.colors.textDisabled
                else -> CardyTheme.colors.textSecondary
            }
        }
    }

    Button(
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor,
        ),
        shape = RoundedCornerShape(12.dp),
        enabled = enabled,
        contentPadding = PaddingValues(0.dp),
        onClick = onClick,
        interactionSource = interactionSource,
    ) {
        Box(
            modifier = Modifier.padding(vertical = verticalPadding, horizontal = horizontalPadding),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = text,
                style = textStyle,
                color = contentColor,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CardyButtonPreview() {
    CardyTheme {
        Row {
            Column {
                CardyButton(
                    size = CardyButtonSize.SM,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.SM,
                    color = CardyButtonColor.GRAY,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.SM,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    enabled = false,
                    onClick = {},
                )
            }
            Column {
                CardyButton(
                    size = CardyButtonSize.MD,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.MD,
                    color = CardyButtonColor.GRAY,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.MD,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    enabled = false,
                    onClick = {},
                )
            }
            Column {
                CardyButton(
                    size = CardyButtonSize.LG,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.LG,
                    color = CardyButtonColor.GRAY,
                    text = "btn",
                    onClick = {},
                )
                CardyButton(
                    size = CardyButtonSize.LG,
                    color = CardyButtonColor.BLUE,
                    text = "btn",
                    enabled = false,
                    onClick = {},
                )
            }
        }
    }
}
