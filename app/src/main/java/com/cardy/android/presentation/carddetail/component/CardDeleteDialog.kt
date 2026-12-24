package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.home.component.HomeColors

@Composable
fun CardDeleteDialog(onDismiss: () -> Unit, onConfirm: () -> Unit, modifier: Modifier = Modifier) {
    Dialog(onDismissRequest = onDismiss) {
        CardDeleteDialogContent(
            onDismiss = onDismiss,
            onConfirm = onConfirm,
            modifier = modifier,
        )
    }
}

@Composable
private fun CardDeleteDialogContent(onDismiss: () -> Unit, onConfirm: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth()
            .background(HomeColors.Background, RoundedCornerShape(16.dp))
            .padding(start = 16.dp, top = 24.dp, end = 16.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "내 카드에서 삭제할까요?",
            style = TextStyle(fontSize = 17.sp, lineHeight = 23.sp, fontWeight = FontWeight.Bold),
            color = HomeColors.Text,
            textAlign = TextAlign.Center,
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            DeleteDialogButton(
                text = "취소",
                background = Color(0xFFEDEDED),
                textColor = Color(0xFF4D4D4D),
                onClick = onDismiss,
                modifier = Modifier.weight(1f),
            )
            DeleteDialogButton(
                text = "삭제",
                background = HomeColors.Add,
                textColor = Color.White,
                onClick = onConfirm,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun DeleteDialogButton(
    text: String,
    background: Color,
    textColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier
            .background(background, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        style = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
        color = textColor,
        textAlign = TextAlign.Center,
    )
}

@Preview(name = "카드 삭제 확인", showBackground = true, widthDp = 335)
@Composable
private fun CardDeleteDialogPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardDeleteDialogContent(onDismiss = {}, onConfirm = {}, modifier = Modifier.width(295.dp))
    }
}
