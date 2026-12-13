package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductError
import com.ulpgc.ciclomarket.domain.ports.input.GetMyProductsInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ProductOutputPort

class GetMyProductsUseCase(
    private val authOutputPort: AuthOutputPort,
    private val productOutputPort: ProductOutputPort,
) : GetMyProductsInputPort {

    override suspend fun execute(): Result<List<Product>> {
        val user = authOutputPort.getCurrentUser()
            ?: return Result.failure(ProductError.NotLoggedIn)
        return Result.success(productOutputPort.findBySeller(user.id))
    }
}
