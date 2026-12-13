package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.ProductError
import com.ulpgc.ciclomarket.domain.ports.input.SetFavoriteInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.FavoriteOutputPort

class SetFavoriteUseCase(
    private val authOutputPort: AuthOutputPort,
    private val favoriteOutputPort: FavoriteOutputPort,
) : SetFavoriteInputPort {

    override suspend fun execute(productId: String, favorite: Boolean): Result<Unit> {
        // Los favoritos son de cada usuario: sin sesión no hay a quién guardárselos.
        val user = authOutputPort.getCurrentUser()
            ?: return Result.failure(ProductError.NotLoggedIn)
        return runCatching {
            if (favorite) favoriteOutputPort.add(user.id, productId)
            else favoriteOutputPort.remove(user.id, productId)
        }
    }
}
