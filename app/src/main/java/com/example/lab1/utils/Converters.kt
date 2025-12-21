package com.example.lab1.utils
import com.example.lab1.model.Chat
import com.example.lab1.model.Message
import com.example.lab1.entity.ChatEntity
import com.example.lab1.entity.MessageEntity

fun Chat.toEntity() = ChatEntity(
    id = this.id,
    title = this.title,
)

fun ChatEntity.toDomain() = Chat(
    id = this.id,
    title = this.title,
)

fun Message.toEntity() = MessageEntity(
    id = this.id,
    chatId = this.chatId,
    text = this.text,
    isUser = this.isUser
)

fun MessageEntity.toDomain() = Message(
    id = this.id,
    chatId = this.chatId,
    text = this.text,
    isUser = this.isUser
)
