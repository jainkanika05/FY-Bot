package com.example.aichatbot.data

import kotlinx.serialization.Serializable

@Serializable
data class ChatResponse(
    val message: String
)
