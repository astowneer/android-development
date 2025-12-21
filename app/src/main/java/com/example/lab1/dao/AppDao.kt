package com.example.lab1.dao
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import com.example.lab1.entity.ChatEntity
import com.example.lab1.entity.MessageEntity

@Dao
interface AppDao {
    @Query("SELECT * FROM chats")
    suspend fun getAllChats(): List<ChatEntity>

    @Insert
    suspend fun insertChat(chat: ChatEntity): Long

    @Delete
    suspend fun deleteChat(chat: ChatEntity)

    @Update
    suspend fun updateChat(chat: ChatEntity)

    @Query("SELECT * FROM messages WHERE chatId = :chatId")
    suspend fun getMessagesForChat(chatId: Int): List<MessageEntity>

    @Insert
    suspend fun insertMessage(message: MessageEntity)

    @Delete
    suspend fun deleteMessage(message: MessageEntity)

    @Update
    suspend fun updateMessage(message: MessageEntity)
}
