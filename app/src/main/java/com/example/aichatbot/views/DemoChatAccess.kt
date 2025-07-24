
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material.Text
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aichatbot.data.Message
import com.example.aichatbot.viewmodel.ChatBotViewModel





@Composable
fun DisplayAllDemoMessages(demoMessages: List<Message>) {
    val scrollState = rememberScrollState()
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        demoMessages.forEach { message ->
            DisplayMessage(message)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun DisplayDemoMessages( chatViewModel: ChatBotViewModel = viewModel()) {

    val uiState by chatViewModel.uiState.collectAsState()

    DisplayAllDemoMessages(demoMessages = uiState.messages)
}

@Composable
fun DisplayMessage(message: Message) {
    val isUser = message.role.lowercase() == "user"
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = screenWidth * 0.6f)
                .background(
                    color = if (isUser) Color.LightGray else Color(0xFFA5D6A7),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp)
        ) {
            Text(text = message.content, color = Color.Black)
        }
    }
}