package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductTag

/** Caso de uso: publicar un producto nuevo. El vendedor es el usuario con la sesión iniciada. */
interface CreateProductInputPort {
    suspend fun execute(
        title: String,
        description: String,
        priceInCents: Long,
        tags: List<ProductTag>,
        images: List<String> = emptyList()
    ): Result<Product>
}
