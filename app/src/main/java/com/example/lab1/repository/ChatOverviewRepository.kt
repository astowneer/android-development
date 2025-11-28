package com.example.lab1.repository

import com.example.lab1.model.ChatOverview

class ChatOverviewRepository {
    fun getChatOverviews(): List<ChatOverview> {
        return listOf(
            ChatOverview(1, "Chat with Assistant", "You: Hello!"),
            ChatOverview(2, "Project Discussion", "You: Did you finish the task?"),
            ChatOverview(3, "Random Talk", "You: How are you?")
        )
    }
}