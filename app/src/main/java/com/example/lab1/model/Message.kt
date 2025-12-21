package com.example.lab1.model

data class Message(
    override val id: Int = 0,
    val chatId: Int,
    val text: String,
    val isUser: Boolean
) : IListable