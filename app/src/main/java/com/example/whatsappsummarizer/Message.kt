package com.example.whatsappsummarizer

data class Message(
    val sender: String,
    val content: String,
    val timestamp: Long,
    val group: String? = null // Nullable, as it might be a direct message
)
