package com.example.lab1.ui.screens.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lab1.utils.truncateChars
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.ChatOverview
import com.example.lab1.model.UserMessage

@Composable
fun HistoryScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: ChatHistoryViewModel = viewModel()
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(viewModel.chatOverviews) { chat ->
            ChatOverviewItem(chat) {
                navController.navigate("chat/${chat.id}")
            }
        }
    }
}

@Composable
fun ChatOverviewItem(chat: ChatOverview, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
    ) {
        Text(
            text = "${chat.title}\n${chat.lastMessage}",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun UserMessageItem(message: UserMessage) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD0F0FD))
    ) {
        Text(
            text = message.text.truncateChars(200),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun AssistantMessageItem(message: ChatMessage) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
    ) {
        Text(
            text = message.text.truncateChars(200),
            modifier = Modifier.padding(16.dp)
        )
    }
}
