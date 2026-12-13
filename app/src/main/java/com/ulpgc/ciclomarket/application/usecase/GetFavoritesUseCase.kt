package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductError
import com.ulpgc.ciclomarket.domain.ports.input.GetFavoritesInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.FavoriteOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ProductOutputPort

/**
 * Caso de uso para obtener la lista completa de productos favoritos del usuario actual.
 */
class GetFavoritesUseCase(
    private val authOutputPort: AuthOutputPort,
    private val favoriteOutputPort: FavoriteOutputPort,
    private val productOutputPort: ProductOutputPort,
) : GetFavoritesInputPort {

    override suspend fun execute(): Result<List<Product>> = runCatching {
        val user = authOutputPort.getCurrentUser()
            ?: throw ProductError.NotLoggedIn

        val favoriteIds = favoriteOutputPort.getFavorites(user.id)
        productOutputPort.findByIds(favoriteIds)
    }
}
