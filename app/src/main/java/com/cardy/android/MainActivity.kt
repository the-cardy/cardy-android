package com.cardy.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cardy.android.core.designsystem.theme.CardyTheme
import com.cardy.android.core.designsystem.theme.White
import com.cardy.android.presentation.main.CardyNavDisplay
import com.cardy.android.presentation.main.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val startKey by viewModel.startKey.collectAsStateWithLifecycle()

            CardyTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = White,
                    contentWindowInsets = WindowInsets.safeDrawing,
                ) { innerPadding ->
                    startKey?.let {
                        CardyNavDisplay(
                            startKey = it,
                            modifier = Modifier
                                .padding(innerPadding)
                                .consumeWindowInsets(innerPadding),
                        )
                    }
                }
            }
        }
    }
}
