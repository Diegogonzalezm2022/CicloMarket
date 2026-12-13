package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Chat
import com.ulpgc.ciclomarket.domain.model.Product

/** Caso de uso: obtener o crear el chat del usuario actual con el vendedor de un producto. */
interface GetOrCreateChatInputPort {
    suspend fun execute(product: Product): Result<Chat>
}
