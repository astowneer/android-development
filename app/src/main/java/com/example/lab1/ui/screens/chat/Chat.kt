package com.example.lab1.ui.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lab1.Chat2ViewModel
import com.example.lab1.entity.ChatEntity
import com.example.lab1.model.ChatItem
import com.example.lab1.ui.screens.history.AssistantMessageItem
import com.example.lab1.ui.screens.history.ChatHistoryViewModel
import com.example.lab1.ui.screens.history.UserMessageItem
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.style.TextAlign
import com.example.lab1.model.Message

sealed class ChatRoutes(val route: String) {
    data object Main : ChatRoutes("chat_main")
    data object ExistingChat : ChatRoutes("chat/{chatId}")
    data object Profile : ChatRoutes("chat_profile")
    data object Details : ChatRoutes("chat_details")
}

@Composable
fun ChatScreen( navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = ChatRoutes.Main.route,
        modifier = modifier
    ) {
        composable(ChatRoutes.Main.route) {
            ChatMainScreen(
                modifier = modifier,
                onGoToProfile = { navController.navigate(ChatRoutes.Profile.route) }
            )
        }

        composable(ChatRoutes.ExistingChat.route) { backStackEntry ->
            val chatId = backStackEntry.arguments?.getString("chatId")?.toIntOrNull() ?: 0
            ChatMainScreen(
                modifier = modifier,
                onGoToProfile = { navController.navigate(ChatRoutes.Profile.route) },
                existingChatId = chatId
            )
        }

        composable(ChatRoutes.Profile.route) {
            ChatProfileScreen(
                onGoToDetails = { navController.navigate(ChatRoutes.Details.route) }
            )
        }

        composable(ChatRoutes.Details.route) {
            ChatDetailsScreen()
        }
    }
}

//@Composable()
//fun ExisitingChatScreen(chatId: Int, viewModel: ChatHistoryViewModel = viewModel()) {
//    val chatHistory = viewModel.getChatHistory(chatId)
//
//    Text(text = "Chat ID: $chatId")
//    LazyColumn(
//        modifier = Modifier.fillMaxSize().padding(16.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        items(chatHistory) { item ->
//            when (item) {
//                is ChatItem.User -> UserMessageItem(item.message)
//                is ChatItem.Assistant -> AssistantMessageItem(item.message)
//            }
//        }
//    }
//}

@Composable
fun ChatMainScreen(
    modifier: Modifier,
    onGoToProfile: () -> Unit,
    existingChatId: Int? = null,
    viewModel: Chat2ViewModel = viewModel()
) {
    val messages by viewModel.messages.collectAsState()

    var input by rememberSaveable { mutableStateOf("") }
    var editingMessageId by rememberSaveable { mutableStateOf<Int?>(null) }

    LaunchedEffect(existingChatId) {
        viewModel.initChat(existingChatId)
    }

    Column(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier.weight(1f),
            reverseLayout = true
        ) {
            items(messages, key = { it.id }) { msg ->
                if (msg.isUser) {
                    MessageBubble(
                        message = msg,
                        onEdit = {
                            input = msg.text
                            editingMessageId = msg.id
                        },
                        onDelete = {
                            viewModel.deleteMessage(msg)
                        }
                    )
                }
                else AssistantMessageItem(msg)
            }
        }

        MessageInput(
            text = input,
            isEditing = editingMessageId != null,
            onTextChange = { input = it },
            onSend = {
                if (editingMessageId != null) {
                    viewModel.updateMessage(editingMessageId!!, input)
                    editingMessageId = null
                } else {
                    viewModel.sendMessage(input)
                }
                input = ""
            }
        )
    }
}

@Composable
fun MessageBubble(
    message: Message,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val isUser = message.isUser

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isUser) Color(0xFFD1E7FF) else Color(0xFFECECEC)
            )
        ) {
            Column(modifier = Modifier.padding(8.dp)) {

                Text(text = message.text)

                if (isUser) {
                    Row(
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Edit",
                            modifier = Modifier
                                .clickable { onEdit() }
                                .padding(end = 8.dp),
                            color = Color.Blue
                        )
                        Text(
                            "Delete",
                            modifier = Modifier.clickable { onDelete() },
                            color = Color.Red
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MessageInput(
    text: String,
    isEditing: Boolean,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .imePadding(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = text,
            onValueChange = onTextChange,
            modifier = Modifier.weight(1f),
            placeholder = {
                Text(if (isEditing) "Edit message..." else "Type a message...")
            }
        )
        IconButton(
            onClick = {
                if (text.isNotBlank()) onSend()
            }
        ) {
            Icon(Icons.Default.Send, contentDescription = "Send")
        }
    }
}

//@Composable()
//fun ChatMainScreen(modifier: Modifier, onGoToProfile: () -> Unit, viewModel: Chat2ViewModel = viewModel()) {
////    val chats by viewModel.chats.collectAsState()
//
////    LaunchedEffect(Unit) {
////        viewModel.loadChats()
////    }
//
////    LazyColumn(
////        modifier = Modifier
////            .fillMaxSize()
////            .padding(16.dp)
////    ) {
////        items(
////            items = chats,
////            key = { it.id }
////        ) { chat ->
////            ChatOverviewItem(
////                chat = chat,
////                onClick = { /* navigate */ },
////                onDelete = { viewModel.deleteChat(chat) }
////            )
////        }
////    }
////    Column(
////        modifier = modifier
////            .fillMaxSize()
////            .padding(16.dp),
////        verticalArrangement = Arrangement.SpaceBetween
////    ) {
////        Column(
////            modifier = Modifier
////                .fillMaxWidth()
////                .weight(1f),
////            horizontalAlignment = if (viewModel.messageSent) Alignment.Start else Alignment.CenterHorizontally,
////            verticalArrangement = if (viewModel.messageSent) Arrangement.Top else Arrangement.Center
////        ) {
////            Text(
////                text = viewModel.lastMessage,
////                style = if (viewModel.messageSent) MaterialTheme.typography.bodySmall
////                else MaterialTheme.typography.headlineLarge
////            )
////        }
////
////        Button(onClick = onGoToProfile, modifier = Modifier.padding(top = 16.dp)) {
////            Text("Profile")
////        }
////
////        Row(
////            modifier = Modifier
////                .fillMaxWidth()
////                .imePadding(),
////        ) {
////            TextField(
////                value = viewModel.userInput,
////                onValueChange = { viewModel.onUserInputChange(it) },
////                placeholder = { Text("Type your message...") },
////                modifier = Modifier.weight(1f),
////                trailingIcon = {
////                    IconButton(
////                        onClick = {
////                            viewModel.sendMessage()
////                        }
////                    ) {
////                        Icon(
////                            imageVector = Icons.Default.Send,
////                            contentDescription = "Send",
////                            tint = Color.Black
////                        )
////                    }
////                }
////            )
////        }
////    }
//}

@Composable
fun ChatOverviewItem(chat: ChatEntity, onClick: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = chat.title)
            Button(onClick = onDelete) {
                Text("Delete")
            }
        }
    }
}

@Composable
fun ChatProfileScreen(
    profileName: String = "Vladyslav",
    profileLastName: String = "Drobidko",
    profileEmail: String? = null,
    onGoToDetails: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Profile",
            style = MaterialTheme.typography.titleLarge
        )

        ProfileField(label = "First Name", value = profileName)
        ProfileField(label = "Last Name", value = profileLastName)

        profileEmail?.let {
            ProfileField(label = "Email", value = it)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onGoToDetails,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("More Details")
        }
    }
}

@Composable
private fun ProfileField(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun ChatDetailsScreen(
    theme: String = "White",
    basePrompt: String = "You are an Android developer"
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Your Preferences",
            style = MaterialTheme.typography.titleLarge
        )

        ProfileField(label = "Theme", value = theme)
        ProfileField(label = "Base Prompt", value = basePrompt)
    }
}

