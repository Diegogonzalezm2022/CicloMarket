package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Conversation
import kotlinx.coroutines.flow.Flow

/** Caso de uso: ver una conversación en tiempo real. Si falla, el Flow termina con la excepción. */
interface GetChatMessagesInputPort {
    fun execute(chatId: String): Flow<Conversation>
}
