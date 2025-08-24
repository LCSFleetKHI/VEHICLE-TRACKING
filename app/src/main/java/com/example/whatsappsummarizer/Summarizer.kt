package com.example.whatsappsummarizer

object Summarizer {

    fun summarizeMessages(messages: List<Message>): String {
        if (messages.isEmpty()) {
            return "No new messages to summarize."
        }

        // A very simple summarization: count messages per sender.
        val messageCountBySender = messages.groupBy { it.sender }
            .mapValues { it.value.size }
            .map { "${it.key}: ${it.value} message(s)" }
            .joinToString("\n")

        val totalMessages = messages.size
        val uniqueSenders = messages.distinctBy { it.sender }.size

        return """
        Summary of the last $totalMessages messages from $uniqueSenders senders:

        $messageCountBySender
        """.trimIndent()
    }
}
