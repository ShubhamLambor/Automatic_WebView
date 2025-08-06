package com.example.automaticwebview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WebViewViewModel : ViewModel() {

    private val _htmlContent = MutableStateFlow("")
    val htmlContent: StateFlow<String> = _htmlContent

    fun generateHtml(prompt: String, apiKey: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.generateContent(
                    apiKey,
                    GeminiRequest(listOf(Content(listOf(Part(prompt)))))
                )
                val html = response.candidates[0].content.parts[0].text
                _htmlContent.value = html
            } catch (e: Exception) {
                _htmlContent.value = "<html><body><h2>Error occurred: ${e.message}</h2></body></html>"
            }
        }
    }
}
