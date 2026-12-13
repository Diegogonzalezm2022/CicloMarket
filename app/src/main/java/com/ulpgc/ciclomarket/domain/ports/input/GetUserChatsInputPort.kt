package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.UserChats
import kotlinx.coroutines.flow.Flow

/** Caso de uso: ver en tiempo real los chats del usuario (comprando y vendiendo). */
interface GetUserChatsInputPort {
    fun execute(): Flow<UserChats>
}
