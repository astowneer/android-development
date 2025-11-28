package com.example.lab1.ui.screens.history

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lab1.model.ChatItem
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.ChatOverview
import com.example.lab1.model.GeneratedImage
import com.example.lab1.model.Recommendation
import com.example.lab1.model.UserMessage

class ChatHistoryViewModel : ViewModel() {
    val chatOverviews = mutableStateListOf(
        ChatOverview(1, "Chat with Assistant", "You: Hello!"),
        ChatOverview(2, "Project Discussion", "You: Did you finish the task?"),
        ChatOverview(3, "Random Talk", "You: How are you?")
    )

    private val chatMessagesMap = mutableMapOf<Int, MutableList<ChatItem>>(
        1 to mutableListOf(
            ChatItem.User(UserMessage(1, "Привіт! Як працює Compose?")),
            ChatItem.Assistant(ChatMessage(1, "Привіт! Compose використовує декларативний підхід для UI.")),
            ChatItem.User(UserMessage(2, "Чи можна зробити вертикальний і горизонтальний список одночасно?")),
            ChatItem.Assistant(ChatMessage(2, "Так, можна. LazyColumn для вертикального списку і LazyRow всередині елемента."))
        ),
        2 to mutableListOf(
            ChatItem.User(UserMessage(3, "Did you finish the task?")),
            ChatItem.Assistant(ChatMessage(3, "Yes, I sent the report."))
        ),
        3 to mutableListOf(
            ChatItem.User(UserMessage(4, "How are you?")),
            ChatItem.Assistant(ChatMessage(4, "I'm fine, thank you!"))
        )
    )

    val recommendations = listOf(
        Recommendation("Learn Kotlin", "Improve your Kotlin skills with hands-on projects"),
        Recommendation("Jetpack Compose", "Build modern UI using Compose"),
        Recommendation("Android Architecture", "Master MVVM, Clean Architecture, Modules"),
        Recommendation("Coroutines", "Write clean concurrent code with ease")
    )

    val lastGeneratedImages = listOf(
        GeneratedImage(1, "https://picsum.photos/200/200?random=1"),
        GeneratedImage(2, "https://picsum.photos/200/200?random=2"),
        GeneratedImage(3, "https://picsum.photos/200/200?random=3"),
        GeneratedImage(4, "https://picsum.photos/200/200?random=4")
    )

    fun getChatHistory(chatId: Int): List<ChatItem> {
        return chatMessagesMap[chatId] ?: emptyList()
    }
}
