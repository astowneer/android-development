package com.example.lab1.model

sealed class ChatItem {
    data class User(val message: UserMessage): ChatItem()
    data class Assistant(val message: ChatMessage): ChatItem()
}