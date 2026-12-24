package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray400
import com.cardy.android.core.designsystem.theme.Gray550
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.presentation.carddetail.model.CardDetailUiModel
import com.cardy.android.presentation.carddetail.model.dummyCardDetail

@Composable
fun CardDetailSummary(card: CardDetailUiModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 150.dp, height = 94.dp)
                .background(Gray400, RoundedCornerShape(8.dp))
                .padding(start = 6.dp, bottom = 4.dp),
            contentAlignment = Alignment.BottomStart,
        ) {
            Text(text = card.issuer, color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp)
        }
        Text(
            text = card.name,
            color = Gray900,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 20.sp,
            textAlign = TextAlign.Center,
        )
        if (card.type.isNotBlank()) {
            Text(text = card.type, color = Gray550, fontSize = 12.sp, lineHeight = 14.sp)
        }
        if (card.baseline.isNotBlank()) {
            Text(
                text = card.baseline,
                color = Gray550,
                fontSize = 12.sp,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CardDetailSummaryPreview() {
    CardyTheme {
        CardDetailSummary(card = dummyCardDetail)
    }
}
