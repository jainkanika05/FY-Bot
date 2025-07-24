package com.example.aichatbot.repository

import android.util.Log
import com.example.aichatbot.data.ChatRequest
import com.example.aichatbot.data.ChatResponse
import com.example.aichatbot.data.Message
import com.example.aichatbot.network.ApiClient
import com.example.aichatbot.network.ApiInterface
import com.example.aichatbot.network.RetrofitInstance
import com.example.aichatbot.utilis.CHAT_GPT_MODEL
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.HttpException
import retrofit2.Response
import retrofit2.http.Body
import java.io.IOException

class ChatBotRepository {

    private val apiInterface = RetrofitInstance.getInstance().create(ApiInterface::class.java)

    suspend fun sendData(request: ChatRequest): String? {

        try {
            val response = apiInterface.sendData(request)
            if (response.isSuccessful) {
                val chatResponse = response.body()
                return chatResponse?.message
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e("API Error", "Code: ${response.code()}, Message: $errorBody")
                return "Error: ${response.code()}"
            }
        } catch (e: IOException) {
            Log.e("Network Error", e.message.toString())
            return "Network error: ${e.message}"
        } catch (e: Exception) {
            Log.e("Other Error", e.message.toString())
            return "An error occurred: ${e.message}"
        }
    }


    suspend fun getGreeting(): String? {
        Log.d("API Call", "getGreeting() called")
        try {
            val response = apiInterface.getGreeting()

            if (response.isSuccessful) {
                val greetingResponse = response.body() // This is now a GreetingResponse object
                return greetingResponse?.message
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e("API Error", "Code: ${response.code()}, Message: $errorBody")
                return "Error: ${response.code()}"
            }
        } catch (e: IOException) {
            Log.e("Network Error", e.message.toString())
            return "Network error: ${e.message}"
        } catch (e: Exception) {
            Log.e("Other Error", e.message.toString())
            return "An error occurred: ${e.message}"
        }
    }
}