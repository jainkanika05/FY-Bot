package com.example.aichatbot.views

import DisplayDemoMessages
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aichatbot.viewmodel.ChatBotViewModel


@Composable
fun DisplayScreen(
    chatViewModel: ChatBotViewModel = viewModel()
){

    Column {
        DisplayDemoMessages(chatViewModel)
        InputTextBox(chatViewModel)
    }
}
@Preview(showBackground = true)
@Composable
fun DisplayScreenPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {
        DisplayScreen()
    }
}