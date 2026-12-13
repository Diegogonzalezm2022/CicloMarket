package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductTag

/** Caso de uso: editar título, descripción y precio de uno de mis productos. */
interface UpdateProductInputPort {
    suspend fun execute(
        productId: String,
        title: String,
        description: String,
        priceInCents: Long,
        tags: List<ProductTag>,
        images: List<String> = emptyList()
    ): Result<Product>
}
