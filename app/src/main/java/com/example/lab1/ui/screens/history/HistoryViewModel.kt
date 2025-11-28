package com.example.lab1.ui.screens.history

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.UserMessage

class ChatHistoryViewModel : ViewModel() {
    val userMessages = mutableStateListOf(
        UserMessage(1, "Привіт! Як працює Compose?"),
        UserMessage(2, "Чи можна зробити вертикальний і горизонтальний список одночасно?")
    )

    val assistantMessages = mutableStateListOf(
        ChatMessage(1, "Привіт! Compose використовує декларативний підхід для UI."),
        ChatMessage(2, "Так, можна. LazyColumn для вертикального списку і LazyRow всередині елемента.")
    )

    val chatHistory = mutableStateListOf<Any>().apply {
        add(userMessages[0])
        add(assistantMessages[0])
        add(userMessages[1])
        add(assistantMessages[1])
    }
}
