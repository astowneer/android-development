package com.example.lab1.repository

import com.example.lab1.model.ChatItem
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.UserMessage

class ChatMessagesRepository {
    private val chatMessagesMap = mutableMapOf<Int, List<ChatItem>>(
        1 to listOf(
            ChatItem.User(UserMessage(1, "Привіт! Як працює Compose?")),
            ChatItem.Assistant(ChatMessage(1, "Привіт! Compose використовує декларативний підхід для UI.")),
            ChatItem.User(UserMessage(2, "Чи можна зробити вертикальний і горизонтальний список одночасно?")),
            ChatItem.Assistant(ChatMessage(2, "Так, можна. LazyColumn для вертикального списку і LazyRow всередині елемента."))
        ),
        2 to listOf(
            ChatItem.User(UserMessage(3, "Did you finish the task?")),
            ChatItem.Assistant(ChatMessage(3, "Yes, I sent the report."))
        ),
        3 to listOf(
            ChatItem.User(UserMessage(4, "How are you?")),
            ChatItem.Assistant(ChatMessage(4, "I'm fine, thank you!"))
        )
    )

    fun getChatHistory(chatId: Int): List<ChatItem> {
        return chatMessagesMap[chatId] ?: emptyList()
    }
}