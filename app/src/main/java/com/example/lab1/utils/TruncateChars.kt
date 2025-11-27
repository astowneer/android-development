package com.example.lab1.utils

fun String.truncateChars(maxChars: Int): String {
    return if (this.length <= maxChars) this
    else this.take(maxChars) + "…"
}
