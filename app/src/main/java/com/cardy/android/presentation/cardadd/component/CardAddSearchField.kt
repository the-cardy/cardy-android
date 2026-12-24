package com.cardy.android.presentation.cardadd.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cardy.android.R
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray100
import com.cardy.android.core.designsystem.theme.Gray500
import com.cardy.android.core.designsystem.theme.Gray700
import com.cardy.android.core.designsystem.theme.Gray800

@Composable
fun CardAddSearchField(query: String, onQueryChange: (String) -> Unit, modifier: Modifier = Modifier) {
    val focusManager = LocalFocusManager.current

    BasicTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        textStyle = TextStyle(color = Gray800, fontSize = 14.sp, lineHeight = 20.sp),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        singleLine = true,
        cursorBrush = SolidColor(Gray800),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .background(color = Gray100, shape = RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (query.isEmpty()) {
                        Text(
                            text = "카드사나 카드 이름 검색",
                            color = Gray500,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                        )
                    }
                    innerTextField()
                }
                if (query.isNotEmpty()) {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = "검색어 지우기",
                        modifier = Modifier
                            .size(18.dp)
                            .noRippleClickable { onQueryChange("") },
                        tint = Gray700,
                    )
                }
            }
        },
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CardAddSearchFieldPreview() {
    CardyTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            CardAddSearchField(query = "", onQueryChange = {})
            CardAddSearchField(query = "국민카드", onQueryChange = {})
        }
    }
}
