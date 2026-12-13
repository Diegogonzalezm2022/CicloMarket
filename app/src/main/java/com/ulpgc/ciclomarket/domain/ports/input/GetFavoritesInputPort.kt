package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.Product

/** Caso de uso: obtener la lista de productos favoritos del usuario autenticado. */
interface GetFavoritesInputPort {
    suspend fun execute(): Result<List<Product>>
}
