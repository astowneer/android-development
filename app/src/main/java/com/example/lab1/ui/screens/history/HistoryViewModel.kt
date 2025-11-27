package com.example.lab1.ui.screens.history

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ChatHistoryViewModel : ViewModel() {
    val chatHistory = mutableStateListOf(
        "У мене rememberSaveable втрачає значення після переходу між екранами.",
        "Чи потрібно використовувати StateFlow замість LiveData для оновлень UI?",
        "Як відслідковувати стани у Compose при зміні навігації?"
    )
}
