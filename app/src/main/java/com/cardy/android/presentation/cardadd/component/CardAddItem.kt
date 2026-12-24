package com.cardy.android.presentation.cardadd.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray300
import com.cardy.android.core.designsystem.theme.Gray400
import com.cardy.android.core.designsystem.theme.Gray500
import com.cardy.android.core.designsystem.theme.Gray700
import com.cardy.android.core.designsystem.theme.Gray800
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.presentation.cardadd.model.CardAddUiModel
import com.cardy.android.presentation.cardadd.model.dummyCards

@Composable
fun CardAddItem(card: CardAddUiModel, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(12.dp)
    val addedAlpha = if (card.isAdded) 0.5f else 1f

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(
                width = if (isSelected) 1.5.dp else 1.dp,
                color = if (isSelected) Gray800 else Gray300,
                shape = shape,
            )
            .semantics { selected = isSelected }
            .noRippleClickable(
                enabled = !card.isAdded,
                role = Role.Checkbox,
                onClick = onClick,
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(width = 54.dp, height = 36.dp)
                    .alpha(addedAlpha)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Gray400),
                contentAlignment = Alignment.BottomStart,
            ) {
                Text(
                    text = card.issuer,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                    color = White,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 10.sp,
                    maxLines = 1,
                )
                AsyncImage(
                    model = card.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
            Column {
                Text(
                    text = card.name,
                    color = if (card.isAdded) Gray700 else Gray900,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 20.sp,
                )
                Text(
                    text = card.type,
                    modifier = Modifier.alpha(addedAlpha),
                    color = Gray500,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                )
            }
        }
        when {
            card.isAdded -> Text(
                text = "추가됨",
                color = Gray700,
                fontSize = 12.sp,
            )

            isSelected -> Box(
                modifier = Modifier
                    .size(22.dp)
                    .background(color = Gray800, shape = CircleShape),
            )

            else -> Box(
                modifier = Modifier
                    .size(22.dp)
                    .border(width = 1.dp, color = Gray400, shape = CircleShape),
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CardAddItemPreview() {
    CardyTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            CardAddItem(card = dummyCards[0], isSelected = false, onClick = {})
            CardAddItem(card = dummyCards[1], isSelected = true, onClick = {})
            CardAddItem(card = dummyCards[2].copy(isAdded = true), isSelected = false, onClick = {})
        }
    }
}
