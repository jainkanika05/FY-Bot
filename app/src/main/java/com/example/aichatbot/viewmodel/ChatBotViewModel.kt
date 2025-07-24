package com.example.aichatbot.viewmodel


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aichatbot.data.ChatBotUiState
import com.example.aichatbot.data.ChatRequest
import com.example.aichatbot.data.Message
import com.example.aichatbot.repository.ChatBotRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class ChatBotViewModel() : ViewModel() {

    private val _uiState = MutableStateFlow(ChatBotUiState())
    val uiState: StateFlow<ChatBotUiState> = _uiState.asStateFlow()

    val repository = ChatBotRepository()


    private suspend fun fetchResponse(userMessage: String): String? {
        return try {
            return repository.sendData(ChatRequest(userMessage))
        }catch (e: Exception) {
            Log.e("Response Error", e.message.toString())
            null
        }
    }
    fun sendMessage() {
        val userMessage = uiState.value.userMessage.trim()
        if (userMessage.isNotEmpty()) {
            val newMessage = Message("user", userMessage)
            _uiState.value = _uiState.value.copy(messages = uiState.value.messages + newMessage, userMessage = "")

            viewModelScope.launch {
                _uiState.value = _uiState.value.copy(isLoading = true)
                try {
                    val botResponse = fetchResponse(userMessage)
//                        fetchGreeting(userMessage) // Call with user message
                    val botMessage = Message("assistant", botResponse ?: "No response") // Handle null
                    _uiState.value = _uiState.value.copy(messages = uiState.value.messages + botMessage, isLoading = false)
                } catch (e: IOException) {
                    Log.e("Network Error", e.message.toString())
                    _uiState.value = _uiState.value.copy(isLoading = false, error = "Network error: ${e.message}")
                } catch (e: Exception) {
                    Log.e("Other Error", e.message.toString())
                    _uiState.value = _uiState.value.copy(isLoading = false, error = "An error occurred: ${e.message}")
                }
            }
        }
    }


    private suspend fun fetchGreeting(userMessage: String): String? {
        return try {
            val result = repository.getGreeting()

            result
        } catch (e: Exception) {
            Log.e("Greeting Error", e.message.toString())
            null
        }
    }



    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun resetvalue(input: String) {
        _uiState.value = _uiState.value.copy(userMessage = input)
    }
}