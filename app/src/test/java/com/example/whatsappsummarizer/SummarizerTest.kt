package com.example.whatsappsummarizer

import org.junit.Assert.assertEquals
import org.junit.Test

class SummarizerTest {

    @Test
    fun testSummarizeMessages_emptyList() {
        val messages = emptyList<Message>()
        val summary = Summarizer.summarizeMessages(messages)
        assertEquals("No new messages to summarize.", summary)
    }

    @Test
    fun testSummarizeMessages_singleSender() {
        val messages = listOf(
            Message("John", "Hello", 1L),
            Message("John", "How are you?", 2L)
        )
        val summary = Summarizer.summarizeMessages(messages)
        val expected = """
        Summary of the last 2 messages from 1 senders:

        John: 2 message(s)
        """.trimIndent()
        assertEquals(expected, summary)
    }

    @Test
    fun testSummarizeMessages_multipleSenders() {
        val messages = listOf(
            Message("John", "Hello", 1L),
            Message("Jane", "Hi", 2L),
            Message("John", "How are you?", 3L)
        )
        val summary = Summarizer.summarizeMessages(messages)
        // The order of senders from groupBy can vary, so we can't do a simple string comparison.
        val lines = summary.lines()
        assertEquals("Summary of the last 3 messages from 2 senders:", lines[0])
        val summaryLines = lines.drop(2).toSet()
        assertEquals(setOf("John: 2 message(s)", "Jane: 1 message(s)"), summaryLines)
    }
}
