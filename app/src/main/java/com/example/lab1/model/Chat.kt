package com.example.lab1.model

data class Chat(
    override val id: Int = 0,
    var title: String,
) : IListable
