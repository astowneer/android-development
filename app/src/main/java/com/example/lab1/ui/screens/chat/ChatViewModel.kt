package com.example.lab1.ui.screens.chat

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ChatViewModel : ViewModel() {
    var userInput by mutableStateOf("")
        private set

    var lastMessage by mutableStateOf("What can I help with?")
        private set

    var messageSent by mutableStateOf(false)
        private set

    fun onUserInputChange(newInput: String) {
        userInput = newInput
    }

    fun sendMessage() {
        if (userInput.isNotBlank()) {
            lastMessage = userInput
            userInput = ""
            messageSent = true
        }
    }
}
