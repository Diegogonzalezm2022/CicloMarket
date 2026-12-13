package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.ProductError
import com.ulpgc.ciclomarket.domain.ports.input.CheckFavoriteInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.FavoriteOutputPort

class CheckFavoriteUseCase(
    private val authOutputPort: AuthOutputPort,
    private val favoriteOutputPort: FavoriteOutputPort,
) : CheckFavoriteInputPort {

    override suspend fun execute(productId: String): Result<Boolean> {
        val user = authOutputPort.getCurrentUser()
            ?: return Result.failure(ProductError.NotLoggedIn)
        return runCatching { favoriteOutputPort.isFavorite(user.id, productId) }
    }
}
