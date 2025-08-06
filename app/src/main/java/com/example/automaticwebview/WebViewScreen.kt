package com.example.automaticwebview

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle



@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(viewModel: WebViewViewModel = viewModel()) {
    var prompt by remember { mutableStateOf("") }
    val htmlContent by viewModel.htmlContent.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = prompt,
            onValueChange = { prompt = it },
            label = { Text("Enter your prompt") },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(color = Color.Black), // 👈 Set input text color here
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Black,
                focusedBorderColor = Color.Blue,
                cursorColor = Color.Black,
                focusedLabelColor = Color.DarkGray,
                unfocusedLabelColor = Color.Gray,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.LightGray
            )
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.generateHtml(prompt, "AIzaSyDJVKzRSMW5QFfbkN-_pIwHFysNQoO19Hw")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Website")
        }

        Spacer(Modifier.height(16.dp))

        AndroidView(
            factory = {
                WebView(it).apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                }
            },
            update = {
                it.loadDataWithBaseURL(null, htmlContent, "text/html", "utf-8", null)
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}
