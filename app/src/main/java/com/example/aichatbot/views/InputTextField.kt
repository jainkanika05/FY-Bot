package com.example.aichatbot.views

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aichatbot.viewmodel.ChatBotViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun InputTextBox(chatViewModel: ChatBotViewModel = viewModel()) {
    val uiState by chatViewModel.uiState.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .wrapContentHeight(Alignment.Bottom)
    ) {

        TextField(
            value = uiState.userMessage,
            onValueChange = {
                chatViewModel.resetvalue(it)
            },
            label = { Text("Enter your message", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth(),
//            colors = TextFieldDefaults.textFieldColors(
//                focusedIndicatorColor = Color.Gray,
//                unfocusedIndicatorColor = Color.Gray,
//                cursorColor = Color.White
//            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))


        Button(
            onClick = {
                Log.d("InputTextBox", "Sent message: ${uiState.userMessage}")
                chatViewModel.sendMessage()
            },
            modifier = Modifier.align(Alignment.End),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray,
                contentColor = Color.Black
            )
        ) {
            Text(text = "Send", color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InputTextBoxPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {
        InputTextBox()
    }
}
