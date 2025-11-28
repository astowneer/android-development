package com.example.lab1.ui.screens.chat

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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lab1.model.ChatItem
import com.example.lab1.ui.screens.history.AssistantMessageItem
import com.example.lab1.ui.screens.history.ChatHistoryViewModel
import com.example.lab1.ui.screens.history.UserMessageItem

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
            ExisitingChatScreen(
                chatId = chatId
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

@Composable()
fun ExisitingChatScreen(chatId: Int, viewModel: ChatHistoryViewModel = viewModel()) {
    val chatHistory = viewModel.getChatHistory(chatId)

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(chatHistory) { item ->
            when (item) {
                is ChatItem.User -> UserMessageItem(item.message)
                is ChatItem.Assistant -> AssistantMessageItem(item.message)
            }
        }
    }
}

@Composable()
fun ChatMainScreen(modifier: Modifier, onGoToProfile: () -> Unit, viewModel: ChatViewModel = viewModel()) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = if (viewModel.messageSent) Alignment.Start else Alignment.CenterHorizontally,
            verticalArrangement = if (viewModel.messageSent) Arrangement.Top else Arrangement.Center
        ) {
            Text(
                text = viewModel.lastMessage,
                style = if (viewModel.messageSent) MaterialTheme.typography.bodySmall
                else MaterialTheme.typography.headlineLarge
            )
        }

        Button(onClick = onGoToProfile, modifier = Modifier.padding(top = 16.dp)) {
            Text("Profile")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding(),
        ) {
            TextField(
                value = viewModel.userInput,
                onValueChange = { viewModel.onUserInputChange(it) },
                placeholder = { Text("Type your message...") },
                modifier = Modifier.weight(1f),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            viewModel.sendMessage()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send",
                            tint = Color.Black
                        )
                    }
                }
            )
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

