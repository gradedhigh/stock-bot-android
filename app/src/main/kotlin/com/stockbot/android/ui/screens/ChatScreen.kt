package com.stockbot.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stockbot.android.api.ApiClient
import com.stockbot.android.api.ChatMessage
import com.stockbot.android.api.ChatRequest
import kotlinx.coroutines.launch

@Composable
fun ChatScreen() {
    var messages by remember { mutableStateOf<List<ChatMessage>>(generateMockMessages()) }
    var inputText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var conversationId by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
    
    fun sendMessage() {
        if (inputText.isBlank()) return
        
        val userMessage = ChatMessage(
            id = "msg_${System.currentTimeMillis()}",
            role = "user",
            content = inputText,
            timestamp = System.currentTimeMillis()
        )
        
        messages = messages + userMessage
        inputText = ""
        
        coroutineScope.launch {
            try {
                isLoading = true
                val response = ApiClient.apiService.sendChatMessage(
                    ChatRequest(
                        message = userMessage.content,
                        conversationId = conversationId
                    )
                )
                conversationId = response.conversationId
                messages = messages + response.message
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    id = "msg_error_${System.currentTimeMillis()}",
                    role = "assistant",
                    content = "Error: ${e.message ?: "Unknown error"}",
                    timestamp = System.currentTimeMillis()
                )
                messages = messages + errorMessage
            } finally {
                isLoading = false
            }
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a1a))
    ) {
        // Header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            color = Color(0xFF2a2a2a),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    "Trading Assistant",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Ask about trading, portfolio, or market analysis",
                    color = Color(0xFF999999),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
        
        // Messages List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(12.dp),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                ChatMessageBubble(message)
            }
            
            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.CenterVertically),
                            color = Color(0xFF0099FF),
                            strokeWidth = 2.dp
                        )
                        Text(
                            "Thinking...",
                            color = Color(0xFF999999),
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .align(Alignment.CenterVertically)
                        )
                    }
                }
            }
        }
        
        // Input Area
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            color = Color(0xFF2a2a2a),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 40.dp, max = 100.dp),
                    placeholder = {
                        Text(
                            "Ask about trading...",
                            color = Color(0xFF666666)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF1a1a1a),
                        unfocusedContainerColor = Color(0xFF1a1a1a),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedIndicatorColor = Color(0xFF0099FF),
                        unfocusedIndicatorColor = Color(0xFF444444)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    enabled = !isLoading
                )
                
                IconButton(
                    onClick = { sendMessage() },
                    enabled = !isLoading && inputText.isNotBlank(),
                    modifier = Modifier
                        .background(
                            color = if (!isLoading && inputText.isNotBlank())
                                Color(0xFF0099FF) else Color(0xFF444444),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .size(40.dp)
                ) {
                    Icon(
                        Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun ChatMessageBubble(message: ChatMessage) {
    val isUser = message.role == "user"
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .padding(horizontal = 4.dp),
            color = if (isUser) Color(0xFF0099FF) else Color(0xFF2a2a2a),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    message.content,
                    color = if (isUser) Color.Black else Color.White,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                
                Text(
                    formatTime(message.timestamp),
                    color = if (isUser) Color(0xFF003366) else Color(0xFF666666),
                    fontSize = 10.sp
                )
            }
        }
    }
}

fun formatTime(timestamp: Long): String {
    val sdf = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
    return sdf.format(java.util.Date(timestamp))
}

fun generateMockMessages(): List<ChatMessage> {
    return listOf(
        ChatMessage(
            id = "msg_1",
            role = "assistant",
            content = "Hello! I'm your trading assistant. Ask me anything about trading strategies, market analysis, or portfolio optimization.",
            timestamp = System.currentTimeMillis()
        ),
    )
}
