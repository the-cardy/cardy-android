package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.data.model.Card
import com.cardy.android.presentation.home.component.HomeColors

@Composable
fun CardDetailSummary(card: Card, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier.size(width = 150.dp, height = 94.dp)
                .background(HomeColors.CardImage, RoundedCornerShape(8.dp))
                .padding(start = 6.dp, bottom = 4.dp),
            contentAlignment = Alignment.BottomStart,
        ) {
            Text(
                text = card.issuer,
                style = TextStyle(fontSize = 24.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold),
                color = Color.White,
            )
        }
        Text(
            text = card.name,
            style = TextStyle(fontSize = 17.sp, lineHeight = 23.sp, fontWeight = FontWeight.Bold),
            color = HomeColors.Text,
            textAlign = TextAlign.Center,
        )
        if (card.type.isNotBlank()) {
            Text(
                text = card.type,
                style = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
                color = HomeColors.SecondaryText,
            )
        }
        if (card.baseline.isNotBlank()) {
            Text(
                text = card.baseline,
                style = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
                color = HomeColors.SecondaryText,
                textAlign = TextAlign.Center,
            )
        }
    }
}
