package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.Product
import com.ulpgc.ciclomarket.domain.model.ProductError
import com.ulpgc.ciclomarket.domain.model.ProductStatus
import com.ulpgc.ciclomarket.domain.model.ProductTag
import com.ulpgc.ciclomarket.domain.model.ProductValidator
import com.ulpgc.ciclomarket.domain.ports.input.CreateProductInputPort
import com.ulpgc.ciclomarket.domain.ports.output.AuthOutputPort
import com.ulpgc.ciclomarket.domain.ports.output.ProductOutputPort

class CreateProductUseCase(
    private val authOutputPort: AuthOutputPort,
    private val productOutputPort: ProductOutputPort,
) : CreateProductInputPort {

    override suspend fun execute(
        title: String,
        description: String,
        priceInCents: Long,
        tags: List<ProductTag>,
        images: List<String>
    ): Result<Product> {
        val cleanTitle = title.trim()
        ProductValidator.validate(cleanTitle, priceInCents, tags)?.let { return Result.failure(it) }

        // El vendedor no lo elige la pantalla: siempre es quien tiene la sesión iniciada.
        val seller = authOutputPort.getCurrentUser()
            ?: return Result.failure(ProductError.NotLoggedIn)

        val product = Product(
            title = cleanTitle,
            description = description.trim(),
            priceInCents = priceInCents,
            sellerId = seller.id,
            images = images,
            tags = tags.distinct(),
            status = ProductStatus.AVAILABLE,
        )
        return productOutputPort.save(product)
    }
}
