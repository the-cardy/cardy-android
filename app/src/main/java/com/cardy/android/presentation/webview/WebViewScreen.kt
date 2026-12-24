package com.cardy.android.presentation.webview

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.view.ViewGroup
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.cardy.android.R
import com.cardy.android.core.common.extension.noRippleClickable
import com.cardy.android.core.designsystem.theme.Gray900
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.core.designsystem.theme.remainingTopPadding

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(url: String, onBackClick: () -> Unit, modifier: Modifier = Modifier) {
    var webView by remember(url) { mutableStateOf<WebView?>(null) }
    var hasError by remember(url) { mutableStateOf(false) }
    val onBack = {
        val view = webView
        if (view != null && view.canGoBack() && !hasError) view.goBack() else onBackClick()
    }

    BackHandler(onBack = onBack)

    Column(modifier = modifier.fillMaxSize().background(White)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, top = remainingTopPadding(56.dp), end = 20.dp, bottom = 14.dp)
                .noRippleClickable(onClick = onBackClick),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_back),
                contentDescription = "뒤로가기",
                modifier = Modifier.size(20.dp),
                tint = Gray900,
            )
            Text(text = "닫기", color = Gray900, fontSize = 15.sp)
        }
        Box(modifier = Modifier.fillMaxSize()) {
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                        )
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.allowFileAccess = false
                        settings.allowContentAccess = false
                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(view: WebView, url: String?, favicon: Bitmap?) {
                                hasError = false
                            }

                            override fun onReceivedError(
                                view: WebView,
                                request: WebResourceRequest,
                                error: WebResourceError,
                            ) {
                                if (request.isForMainFrame) hasError = true
                            }
                        }
                        webView = this
                        loadUrl(url)
                    }
                },
                modifier = Modifier.fillMaxSize(),
                onRelease = { view ->
                    webView = null
                    view.stopLoading()
                    view.removeAllViews()
                    view.destroy()
                },
            )
            if (hasError) {
                Column(
                    modifier = Modifier.fillMaxSize().background(White),
                    verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(text = "인터넷 연결을 확인해 주세요", color = Gray900)
                    Button(onClick = { webView?.loadUrl(url) }) { Text(text = "다시 시도") }
                }
            }
        }
    }
}
