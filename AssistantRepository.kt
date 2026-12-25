package com.pluto.assistant.data

/**
 * Demo-only response engine.
 * Replace this class with a repository calling YOUR secure backend.
 * Do not store provider API keys in the Android application.
 */
class AssistantRepository {
    suspend fun reply(message: String): String {
        val text = message.trim()
        if (text.isBlank()) return "I didn't receive a message. Please try again."
        return when {
            text.contains("your name", ignoreCase = true) ->
                "I am PLUTO, your personal assistant."
            text.contains("hello", ignoreCase = true) ||
                text.contains("hi", ignoreCase = true) ->
                "Hello. PLUTO systems are ready. How can I help?"
            else ->
                "I have received: \"$text\". Online intelligence is not connected yet. " +
                "Connect a secure AI backend to enable advanced reasoning."
        }
    }
}
