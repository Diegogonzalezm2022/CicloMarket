package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.ChatError
import com.ulpgc.ciclomarket.domain.model.ChatStatus
import com.ulpgc.ciclomarket.domain.ports.input.ConfirmSaleInputPort
import com.ulpgc.ciclomarket.domain.ports.output.ChatOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ProductOutputPort

/** Caso de uso: el vendedor confirma la venta tras aceptarse una oferta. */
class ConfirmSaleUseCase(
    private val chatAccess: ChatAccess,
    private val chatOutputPort: ChatOutputPort,
    private val productOutputPort: ProductOutputPort,
) : ConfirmSaleInputPort {

    override suspend fun execute(chatId: String, removeFromSale: Boolean): Result<Unit> = runCatching {
        val (userId, chat) = chatAccess.require(chatId)
        if (userId != chat.sellerId) throw ChatError.NotSeller
        if (!chat.isAwaitingSaleDecision) throw ChatError.InvalidSaleState

        // Con este comprador siguen hablando para la entrega y el pago.
        val changes = mutableMapOf(chatId to ChatStatus.SALE_IN_PROGRESS)
        if (removeFromSale) {
            // Primero el producto: así deja de salir en las búsquedas aunque luego falle lo demás.
            productOutputPort.markAsSold(chat.productId)
            // Los demás chats abiertos de este producto se cierran (no se borran).
            // Los que ya tienen una venta en curso (otra unidad) siguen como estaban.
            chatOutputPort.findChatsOfProduct(chat.productId)
                .filter { it.id != chatId && it.status == ChatStatus.OPEN }
                .forEach { changes[it.id] = ChatStatus.PRODUCT_SOLD }
        }
        chatOutputPort.updateStatuses(changes)
    }
}
