package com.example.lab1.repository

import com.example.lab1.model.Recommendation

class RecommendationRepository {
    fun getRecommendations(): List<Recommendation> {
        return listOf(
            Recommendation("Learn Kotlin", "Improve your Kotlin skills with hands-on projects"),
            Recommendation("Jetpack Compose", "Build modern UI using Compose"),
            Recommendation("Android Architecture", "Master MVVM, Clean Architecture, Modules"),
            Recommendation("Coroutines", "Write clean concurrent code with ease")
        )
    }
}