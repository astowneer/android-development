package com.example.lab1.repository

import com.example.lab1.model.GeneratedImage

class GeneratedImagesRepository {
    fun getLastGeneratedImages(): List<GeneratedImage> {
        return listOf(
            GeneratedImage(1, "https://picsum.photos/200/200?random=1"),
            GeneratedImage(2, "https://picsum.photos/200/200?random=2"),
            GeneratedImage(3, "https://picsum.photos/200/200?random=3"),
            GeneratedImage(4, "https://picsum.photos/200/200?random=4")
        )
    }
}