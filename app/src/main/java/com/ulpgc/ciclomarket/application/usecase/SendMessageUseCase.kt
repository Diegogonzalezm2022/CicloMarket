package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.ChatError
import com.ulpgc.ciclomarket.domain.model.ChatMessage
import com.ulpgc.ciclomarket.domain.ports.input.SendMessageInputPort
import com.ulpgc.ciclomarket.domain.ports.output.ChatOutputPort

/** Caso de uso para enviar un nuevo mensaje de texto dentro de un chat. */
class SendMessageUseCase(
    private val chatAccess: ChatAccess,
    private val chatOutputPort: ChatOutputPort,
) : SendMessageInputPort {

    override suspend fun execute(chatId: String, text: String): Result<Unit> = runCatching {
        val cleanText = text.trim()
        if (cleanText.isEmpty()) throw ChatError.EmptyMessage
        val (userId, chat) = chatAccess.require(chatId)
        if (!chat.status.canSendMessages) throw ChatError.ChatClosed
        chatOutputPort.sendMessage(ChatMessage(chatId = chatId, senderId = userId, text = cleanText))
    }
}
