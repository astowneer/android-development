package com.example.lab1.ui.screens.history

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lab1.model.ChatItem
import com.example.lab1.model.ChatMessage
import com.example.lab1.model.ChatOverview
import com.example.lab1.model.GeneratedImage
import com.example.lab1.model.Recommendation
import com.example.lab1.model.UserMessage
import com.example.lab1.repository.ChatMessagesRepository
import com.example.lab1.repository.ChatOverviewRepository
import com.example.lab1.repository.GeneratedImagesRepository
import com.example.lab1.repository.RecommendationRepository

class ChatHistoryViewModel : ViewModel() {
    private val chatRepo = ChatOverviewRepository()
    private val messagesRepo = ChatMessagesRepository()
    private val recommendationsRepo = RecommendationRepository()
    private val imagesRepo = GeneratedImagesRepository()

    val chatOverviews = mutableStateListOf<ChatOverview>().apply {
        addAll(chatRepo.getChatOverviews())
    }

    val recommendations = recommendationsRepo.getRecommendations()
    val lastGeneratedImages = imagesRepo.getLastGeneratedImages()

    fun getChatHistory(chatId: Int): List<ChatItem> {
        return messagesRepo.getChatHistory(chatId)
    }
}
