package com.cardy.android.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.presentation.cardadd.CardAddScreen
import com.cardy.android.presentation.onboarding.OnboardingScreen

@Preview(name = "온보딩", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun OnboardingScreenPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        OnboardingScreen()
    }
}

@Preview(name = "카드 추가", showBackground = true, widthDp = 375, heightDp = 810)
@Composable
private fun CardAddScreenPreview() {
    CardyTheme(dynamicColor = false, darkTheme = false) {
        CardAddScreen()
    }
}
