package com.example.lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.api.RetrofitClient
import com.example.lab1.entity.ChatEntity
import com.example.lab1.entity.MessageEntity
import com.example.lab1.model.Chat
import com.example.lab1.model.ChatOverview
import com.example.lab1.model.ChatRequest
import com.example.lab1.model.Message
import com.example.lab1.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class Chat2ViewModel(application: Application) : AndroidViewModel(application) {
    private val repo : ChatRepository = (application as MyApp).appRepository;
//    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
//    val chats: StateFlow<List<Chat>> = _chats
//
//    private val _messages = MutableStateFlow<List<Message>>(emptyList())
//    val messages: StateFlow<List<Message>> = _messages
//
//    fun loadMessages(chatId: Int) {
//        viewModelScope.launch {
//            _messages.value = repo.getMessages(chatId).reversed()
//        }
//    }
////
//    fun sendMessage(chatId: Int, text: String, isUser: Boolean = true) {
//        viewModelScope.launch {
//            repo.addMessage(
//                Message(chatId = chatId, text = text, isUser = isUser)
//            )
//            loadMessages(chatId)
//        }
//    }
//
    fun deleteMessage(message: Message) {
        viewModelScope.launch {
            repo.deleteMessage(message)
            loadMessages(_chatId.value!!)
        }
    }
//
//    fun updateMessage(message: Message, newText: String, chatId: Int) {
//        viewModelScope.launch {
//            repo.updateMessage(message.copy(text = newText))
//            loadMessages(chatId)
//        }
//    }
//
//    fun loadChats() {
//        viewModelScope.launch {
//            _chats.value = repo.getAllChats()
//        }
//    }
//
//    fun addChat(title: String) {
//        viewModelScope.launch {
//            repo.addChat(Chat(title = title))
//            loadChats()
//        }
//    }
//
//    fun deleteChat(chat: Chat) {
//        viewModelScope.launch {
//            repo.deleteChat(chat)
//            loadChats()
//        }
//    }
//
//    fun addMessage(chatId: Int, text: String, isUser: Boolean) {
//        viewModelScope.launch {
//            repo.addMessage(Message(chatId = chatId, text = text, isUser = isUser))
//        }
//    }
private val _chatId = MutableStateFlow<Int?>(null)
    val chatId: StateFlow<Int?> = _chatId

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages

    fun initChat(existingChatId: Int?) {
        _chatId.value = existingChatId

        if (existingChatId != null) {
            viewModelScope.launch {
                loadMessages(existingChatId)
            }
        }
    }

    fun sendMessage(text: String) {
        viewModelScope.launch {
            val id = _chatId.value ?: createNewChat()

            repo.addMessage(
                Message(
                    chatId = id,
                    text = text,
                    isUser = true
                )
            )

            loadMessages(id)

            kotlinx.coroutines.delay(1000)

//            val assistantReply = generateMockReply(text)
//            repo.addMessage(
//                Message(chatId = id, text = assistantReply, isUser = false)
//            )
            val response = RetrofitClient.api.sendMessage(
                ChatRequest(message = text)
            )

            repo.addMessage(
                Message(
                    chatId = id,
                    text = response.reply,
                    isUser = false
                )
            )

            loadMessages(id)
        }
    }

    private fun generateMockReply(userText: String): String {
        return when {
            userText.contains("привіт", ignoreCase = true) -> "Привіт! Як справи?"
            userText.contains("гороскоп", ignoreCase = true) -> "Сьогодні тобі варто бути обережним з фінансами."
            else -> "Цікаво, розкажи більше!"
        }
    }

    private suspend fun createNewChat(): Int {
        val newId = repo.createChat(Chat(title = "New Chat")).toInt();
        _chatId.value = newId
        return newId
    }

    fun updateMessage(messageId: Int, newText: String) {
        val chatId = _chatId.value ?: return
        viewModelScope.launch {
            val message = _messages.value.find { it.id == messageId } ?: return@launch
            repo.updateMessage(message.copy(text = newText))
            loadMessages(chatId)
        }
    }

    private fun loadMessages(chatId: Int) {
        viewModelScope.launch {
            _messages.value = repo.getMessages(chatId).reversed()
        }
    }

    private val _chatOverviews = MutableStateFlow<List<Chat>>(emptyList())
    val chatOverviews: StateFlow<List<Chat>> = _chatOverviews

    fun loadChats() {
        viewModelScope.launch {
            val chats = repo.getAllChats()
            _chatOverviews.value = chats.map { chat ->
                Chat(
                    id = chat.id,
                    title = chat.title
                )
            }
        }
    }
}
