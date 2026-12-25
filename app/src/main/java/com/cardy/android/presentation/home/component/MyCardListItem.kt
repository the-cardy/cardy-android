package com.cardy.android.presentation.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray350
import com.cardy.android.core.designsystem.theme.Gray400
import com.cardy.android.core.designsystem.theme.Gray550
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.presentation.home.model.HomeCardUiModel
import com.cardy.android.presentation.home.model.dummyHomeCards

@Composable
fun MyCardListItem(card: HomeCardUiModel, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(1.dp, Gray350, shape)
            .noRippleClickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CardThumbnail(issuer = card.issuer)
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = card.name,
                color = Gray900,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 20.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            CardDescription(text = card.type)
            CardDescription(text = card.summary)
        }
        Text(text = ">", color = Gray550, fontSize = 16.sp)
    }
}

@Composable
private fun CardThumbnail(issuer: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 64.dp, height = 40.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Gray400),
        contentAlignment = Alignment.BottomStart,
    ) {
        Text(
            text = issuer,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            color = White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 12.sp,
            maxLines = 1,
        )
    }
}

@Composable
private fun CardDescription(text: String) {
    Text(
        text = text,
        color = Gray550,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun MyCardListItemPreview() {
    CardyTheme {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            dummyHomeCards.forEach { card -> MyCardListItem(card = card, onClick = {}) }
        }
    }
}
