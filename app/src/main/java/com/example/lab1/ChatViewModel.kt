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
import com.example.lab1.model.GeneratedImage
import com.example.lab1.model.Message
import com.example.lab1.model.Recommendation
import com.example.lab1.repository.ChatRepository
import com.example.lab1.repository.GeneratedImagesRepository
import com.example.lab1.repository.RecommendationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class Chat2ViewModel(application: Application) : AndroidViewModel(application) {
    private val repo : ChatRepository = (application as MyApp).appRepository;

    private val _chatId = MutableStateFlow<Int?>(null)
    val chatId: StateFlow<Int?> = _chatId

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages

    private val _chatOverviews = MutableStateFlow<List<Chat>>(emptyList())
    val chatOverviews: StateFlow<List<Chat>> = _chatOverviews

    private val recommendationRepo = RecommendationRepository()
    private val _recommendations =
        MutableStateFlow<List<Recommendation>>(emptyList())

    val recommendations: StateFlow<List<Recommendation>> = _recommendations

    fun loadRecommendations() {
        _recommendations.value = recommendationRepo.getRecommendations()
    }

    private val generatedImagesRepo = GeneratedImagesRepository()
    private val _generatedImages =
        MutableStateFlow<List<GeneratedImage>>(emptyList())

    val generatedImages: StateFlow<List<GeneratedImage>> = _generatedImages
    fun loadGeneratedImages() {
        _generatedImages.value = generatedImagesRepo.getLastGeneratedImages()
    }

    fun startNewChat() {
        _chatId.value = null
        _messages.value = emptyList()
    }

    fun deleteMessage(message: Message) {
        viewModelScope.launch {
            repo.deleteMessage(message)
            loadMessages(_chatId.value!!)
        }
    }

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

    private suspend fun createNewChat(): Int {
        val random = (1000..9999).random()
        val newId = repo.createChat(
            Chat(title = "Chat #$random")
        ).toInt()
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

    fun deleteChat(chat: Chat) {
        viewModelScope.launch {
            repo.deleteChat(chat)
            loadChats()
        }
    }

    private fun loadMessages(chatId: Int) {
        viewModelScope.launch {
            _messages.value = repo.getMessages(chatId).reversed()
        }
    }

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
