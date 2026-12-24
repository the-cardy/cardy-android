package com.cardy.android.presentation.home.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.data.model.Card

@Composable
fun MyCardListItem(card: Card, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(HomeColors.Background)
            .border(1.dp, HomeColors.Border, shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CardThumbnail(issuer = card.issuer)
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = card.name,
                style = TextStyle(fontSize = 16.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold),
                color = HomeColors.Text,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            CardDescription(text = card.type)
            CardDescription(text = card.summary)
        }
        Text(
            text = ">",
            style = TextStyle(fontSize = 16.sp, lineHeight = 20.sp),
            color = HomeColors.SecondaryText,
        )
    }
}

@Composable
private fun CardThumbnail(issuer: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 64.dp, height = 40.dp)
            .background(HomeColors.CardImage, RoundedCornerShape(5.dp))
            .padding(start = 6.dp, bottom = 4.dp),
        contentAlignment = Alignment.BottomStart,
    ) {
        Text(
            text = issuer,
            style = TextStyle(fontSize = 10.sp, lineHeight = 12.sp, fontWeight = FontWeight.Bold),
            color = Color.White,
            maxLines = 1,
        )
    }
}

@Composable
private fun CardDescription(text: String) {
    Text(
        text = text,
        style = TextStyle(fontSize = 12.sp, lineHeight = 14.sp),
        color = HomeColors.SecondaryText,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}
