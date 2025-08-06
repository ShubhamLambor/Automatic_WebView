package com.example.automaticwebview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.automaticwebview.ui.theme.AutomaticWebViewTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AutomaticWebViewTheme {
                WebViewScreen()
            }
        }
    }
}
