package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.IncomingMessage

/** Por aquí entra a la app cada push de mensaje nuevo. */
interface ReceiveIncomingMessageInputPort {
    fun receive(message: IncomingMessage)
}
