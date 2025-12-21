package com.example.lab1.ui.screens.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.lab1.utils.truncateChars
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.lab1.Chat2ViewModel
import com.example.lab1.model.Chat
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.ChatOverview
import com.example.lab1.model.GeneratedImage
import com.example.lab1.model.Message
import com.example.lab1.model.Recommendation
import com.example.lab1.model.UserMessage

@Composable
fun HistoryScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: Chat2ViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.loadChats()
    }

    val chats by viewModel.chatOverviews.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                "Recommendations",
                modifier = Modifier.padding(bottom = 8.dp)
            )

//            LazyRow(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(bottom = 16.dp)
//            ) {
//                items(viewModel.recommendations) { rec ->
//                    RecommendationCard(rec)
//                }
//            }
        }

        item {
            Text(
                "Generated images",
                modifier = Modifier.padding(bottom = 8.dp)
            )
//            LazyRow(
//                horizontalArrangement = Arrangement.spacedBy(12.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                items(viewModel.lastGeneratedImages) { img ->
//                    GeneratedImageCard(img)
//                }
//            }
        }

        item {
            Text(
                "History",
                modifier = Modifier
                    .padding(vertical = 8.dp),
            )
        }

        items(chats) { chat ->
            ChatOverviewItem(chat) {
                navController.navigate("chat/${chat.id}")
            }
        }

//        items(viewModel.chatOverviews) { chat ->
//            ChatOverviewItem(chat) {
//                navController.navigate("chat/${chat.id}")
//            }
//        }
    }
}

@Composable
fun GeneratedImageCard(item: GeneratedImage) {
    Card(
        modifier = Modifier
            .size(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFEFEF))
    ) {
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun RecommendationCard(item: Recommendation) {
    Card(
        modifier = Modifier
            .width(220.dp)
            .height(120.dp)
            .padding(end = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD0F0FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.title.truncateChars(20))
            Text(
                text = item.description.truncateChars(40),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun ChatOverviewItem(chat: Chat, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
    ) {
        Text(
            text = "${chat.title}\n",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun UserMessageItem(message: Message) {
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
fun AssistantMessageItem(message: Message) {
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
