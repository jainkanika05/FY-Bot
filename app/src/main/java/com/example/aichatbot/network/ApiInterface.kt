package com.example.aichatbot.network

import com.example.aichatbot.data.ChatRequest
import com.example.aichatbot.data.ChatResponse
import com.example.aichatbot.utilis.OPENAI_API_KEY
import kotlinx.serialization.Serializable
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface ApiInterface {

    @POST("/botresponse")
    suspend fun sendData(@Body request: ChatRequest): Response<ChatResponse>

    @GET("/api/greeting")
    suspend fun getGreeting(): Response<ChatResponse>
}