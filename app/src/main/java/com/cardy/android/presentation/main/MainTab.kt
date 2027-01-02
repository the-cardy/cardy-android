package com.cardy.android.presentation.main

import androidx.navigation3.runtime.NavKey
import com.cardy.android.core.common.navigation.HomeKey
import com.cardy.android.core.common.navigation.MyCardKey
import com.cardy.android.core.common.navigation.MyPageKey
import com.cardy.android.core.common.navigation.PaymentHistoryKey

enum class MainTab(val key: NavKey, val label: String) {
    HOME(HomeKey, "홈"),
    MY_CARD(MyCardKey, "내카드"),
    PAYMENT_HISTORY(PaymentHistoryKey, "결제내역"),
    MY_PAGE(MyPageKey, "마이"),
}
