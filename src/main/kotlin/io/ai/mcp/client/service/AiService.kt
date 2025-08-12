package io.ai.mcp.client.service

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.messages.SystemMessage
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.ai.ollama.api.OllamaOptions
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class AiService(
    private val chatClient: ChatClient,
    @Value("\${ai.model}") private val model: String
) {
    fun processUserMessage(userMessage: String): String {
        val chatOptions = OllamaOptions.builder()
            .model(model)
            .temperature(0.0)
            .format("json")
            .build()

        val prompt = Prompt(
            listOf(SystemMessage(SYSTEM_PROMPT), UserMessage(userMessage)),
            chatOptions
        )

        return chatClient
            .prompt(prompt)
            .call()
            .content() ?: "Не удалось получить ответ"
    }

    private companion object {
        val SYSTEM_PROMPT = """
            Ты - умный помощник. Отвечай максимально коротко.
        """.trimIndent()
    }
}

