package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.ChatError
import com.ulpgc.ciclomarket.domain.model.ChatMessage
import com.ulpgc.ciclomarket.domain.ports.input.SendPhotoInputPort
import com.ulpgc.ciclomarket.domain.ports.output.ChatOutputPort

/** Caso de uso para enviar una foto dentro de un chat. */
class SendPhotoUseCase(
    private val chatAccess: ChatAccess,
    private val chatOutputPort: ChatOutputPort,
) : SendPhotoInputPort {

    override suspend fun execute(chatId: String, imageUri: String): Result<Unit> = runCatching {
        if (imageUri.isBlank()) throw ChatError.EmptyMessage
        val (userId, chat) = chatAccess.require(chatId)
        if (!chat.status.canSendMessages) throw ChatError.ChatClosed
        chatOutputPort.sendMessage(ChatMessage(chatId = chatId, senderId = userId, imageUrl = imageUri))
    }
}
