package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.presentation.home.component.HomeColors

@Composable
fun CardDetailHeader(onBackClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(modifier = modifier.clickable(onClick = onBackClick).padding(vertical = 4.dp)) {
        Text(
            text = "‹  카드 혜택",
            style = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
            color = HomeColors.Text,
        )
    }
}
