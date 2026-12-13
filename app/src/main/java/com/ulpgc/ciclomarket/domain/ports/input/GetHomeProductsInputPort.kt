package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Product

/** Caso de uso: productos en venta de **otros** usuarios para el Home, de más nuevo a más viejo. */
interface GetHomeProductsInputPort {
    suspend fun execute(): Result<List<Product>>
}
