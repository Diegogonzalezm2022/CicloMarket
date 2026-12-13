package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.Chat
import com.ulpgc.ciclomarket.domain.model.ChatError
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ChatOutputPort

/**
 * Regla común a todos los casos de uso del chat: solo entran el comprador y el vendedor.
 * Está en un único sitio para que ningún caso de uso se olvide de comprobarlo.
 */
class ChatAccess(
    private val authOutputPort: AuthOutputPort,
    private val chatOutputPort: ChatOutputPort,
) {
    /** @property userId el usuario con la sesión iniciada. */
    data class Access(val userId: String, val chat: Chat)

    suspend fun require(chatId: String): Access {
        val user = authOutputPort.getCurrentUser() ?: throw ChatError.NotLoggedIn
        val chat = chatOutputPort.getChatById(chatId) ?: throw ChatError.NotFound
        if (!chat.isParticipant(user.id)) throw ChatError.NotParticipant
        return Access(user.id, chat)
    }
}
