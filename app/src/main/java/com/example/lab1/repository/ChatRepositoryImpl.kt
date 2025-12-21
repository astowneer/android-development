package com.example.lab1.repository

import com.example.lab1.dao.AppDao
import com.example.lab1.entity.ChatEntity
import com.example.lab1.entity.MessageEntity
import com.example.lab1.model.Chat
import com.example.lab1.model.Message
import com.example.lab1.utils.toDomain
import com.example.lab1.utils.toEntity

class ChatRepositoryImpl(private val appDao: AppDao): ChatRepository {
    override suspend fun getAllChats(): List<Chat> { return appDao.getAllChats().map { it.toDomain() }}

    override suspend fun getMessages(chatId: Int): List<Message> { return appDao.getMessagesForChat(chatId).map { it.toDomain() }}

    override suspend fun createChat(chat: Chat): Long { return appDao.insertChat(chat.toEntity()) }
    override suspend fun addMessage(message: Message) { appDao.insertMessage(message.toEntity())}

    override suspend fun deleteChat(chat: Chat) { appDao.deleteChat(chat.toEntity()) }
    override suspend fun deleteMessage(message: Message) { appDao.deleteMessage(message.toEntity()) }

    override suspend fun updateChat(chat: Chat) { appDao.updateChat(chat.toEntity()) }
    override suspend fun updateMessage(message: Message) { appDao.updateMessage(message.toEntity()) }
}
