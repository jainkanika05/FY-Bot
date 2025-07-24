package com.example.aichatbot.data

data class ChatBotUiState (
    val messages: List<Message> = emptyList(),
    val userMessage: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)