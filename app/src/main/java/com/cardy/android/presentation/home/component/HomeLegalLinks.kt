package com.cardy.android.presentation.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray550

@Composable
fun HomeLegalLinks(
    onPrivacyClick: () -> Unit,
    onTermsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LegalLink(text = "개인정보처리방침", onClick = onPrivacyClick)
        LegalLink(text = "이용약관", onClick = onTermsClick)
    }
}

@Composable
private fun LegalLink(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier.noRippleClickable(onClick = onClick),
        color = Gray550,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textDecoration = TextDecoration.Underline,
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun HomeLegalLinksPreview() {
    CardyTheme {
        HomeLegalLinks(onPrivacyClick = {}, onTermsClick = {}, onSupportClick = {})
    }
}
