package com.example.aichatbot.data

import kotlinx.serialization.Serializable

@Serializable
data class ChatRequest(val prompt:String)