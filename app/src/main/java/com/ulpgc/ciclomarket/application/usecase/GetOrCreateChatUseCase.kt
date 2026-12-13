package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.Chat
import com.ulpgc.ciclomarket.domain.model.ChatError
import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductStatus
import com.ulpgc.ciclomarket.domain.ports.input.GetOrCreateChatInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ChatOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ProductOutputPort

/** Caso de uso para obtener o iniciar una conversación sobre un producto. */
class GetOrCreateChatUseCase(
    private val authOutputPort: AuthOutputPort,
    private val chatOutputPort: ChatOutputPort,
    private val productOutputPort: ProductOutputPort,
) : GetOrCreateChatInputPort {

    override suspend fun execute(product: Product): Result<Chat> = runCatching {
        val user = authOutputPort.getCurrentUser() ?: throw ChatError.NotLoggedIn
        if (product.sellerId == user.id) throw ChatError.OwnProduct
        // Se mira el estado actual: el producto de la pantalla puede ser de hace un rato.
        val current = productOutputPort.findById(product.id) ?: product
        if (current.status == ProductStatus.SOLD) throw ChatError.ProductSold
        chatOutputPort.getOrCreateChat(
            productId = product.id,
            productTitle = product.title,
            productImage = product.mainImage,
            sellerId = product.sellerId,
            buyerId = user.id
        )
    }
}
