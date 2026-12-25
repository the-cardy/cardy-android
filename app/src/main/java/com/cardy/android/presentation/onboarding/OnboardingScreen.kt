package com.cardy.android.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.Gray200
import com.cardy.android.core.designsystem.theme.Gray500
import com.cardy.android.core.designsystem.theme.Gray600
import com.cardy.android.core.designsystem.theme.Gray700
import com.cardy.android.core.designsystem.theme.Gray800
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.core.designsystem.theme.remainingBottomPadding
import com.cardy.android.core.designsystem.theme.remainingTopPadding

@Composable
fun OnboardingScreen(
    onStartClick: () -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
        ) {
            Spacer(modifier = Modifier.height(remainingTopPadding(72.dp)))

            Text(
                text = "내 카드 혜택 모아보기",
                modifier = Modifier
                    .background(color = Gray200, shape = RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                color = Gray700,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "내 카드 혜택,\n외우지 말고 꺼내 봐요",
                color = Gray900,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 32.sp,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "카드만 고르면 할인과 월 한도가 보여요\n로그인도 카드 번호도 필요 없어요",
                color = Gray600,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            AsyncImage(
                model = null,
                contentDescription = "내 카드와 업종별 혜택 목록",
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(323f / 435f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Gray200),
                contentScale = ContentScale.Crop,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = buildAnnotatedString {
                append("시작하면 ")
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "terms",
                        styles = TextLinkStyles(SpanStyle(textDecoration = TextDecoration.Underline)),
                        linkInteractionListener = { onTermsClick() },
                    ),
                ) {
                    append("이용약관")
                }
                append("에 동의하게 돼요")
            },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = Gray500,
            fontSize = 12.sp,
            lineHeight = 16.sp,
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "개인정보처리방침",
            modifier = Modifier.align(Alignment.CenterHorizontally).clickable(onClick = onPrivacyClick),
            color = Gray500,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            textDecoration = TextDecoration.Underline,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onStartClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gray800,
                contentColor = White,
            ),
        ) {
            Text(
                text = "내 카드 추가하기",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(remainingBottomPadding(40.dp)))
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun OnboardingScreenPreview() {
    CardyTheme {
        OnboardingScreen(onStartClick = {}, onTermsClick = {}, onPrivacyClick = {})
    }
}
