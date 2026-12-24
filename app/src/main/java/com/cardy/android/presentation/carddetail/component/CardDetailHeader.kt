package com.cardy.android.presentation.carddetail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.R
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray900

@Composable
fun CardDetailHeader(onBackClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.noRippleClickable(onClick = onBackClick),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_back),
            contentDescription = "뒤로가기",
            modifier = Modifier.size(20.dp),
            tint = Gray900,
        )
        Text(text = "카드 혜택", color = Gray900, fontSize = 15.sp, lineHeight = 20.sp)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CardDetailHeaderPreview() {
    CardyTheme {
        CardDetailHeader(onBackClick = {})
    }
}
