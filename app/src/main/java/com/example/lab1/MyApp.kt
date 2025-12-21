package com.example.lab1

import android.app.Application
import com.example.lab1.repository.ChatRepositoryImpl
import com.example.lab1.bd.AppDb

class MyApp : Application() {
    private val appDb by lazy { AppDb.getDatabase(this) }
    val appRepository by lazy { ChatRepositoryImpl(appDb.appDao()) }
}