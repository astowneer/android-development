package com.example.lab1.repository

import com.example.lab1.dao.AppDao
import com.example.lab1.entity.ChatEntity
import com.example.lab1.entity.MessageEntity
import com.example.lab1.model.Chat
import com.example.lab1.model.Message

interface ChatRepository {
    suspend fun getAllChats(): List<Chat>;
    suspend fun getMessages(chatId: Int): List<Message>;
    suspend fun createChat(chat: Chat): Long;
    suspend fun addMessage(message: Message);
    suspend fun deleteChat(chat: Chat);
    suspend fun deleteMessage(message: Message);
    suspend fun updateChat(chat: Chat);
    suspend fun updateMessage(message: Message);
}
