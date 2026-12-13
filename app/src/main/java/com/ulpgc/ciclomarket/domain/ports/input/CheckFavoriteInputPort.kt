package com.ulpgc.ciclomarket.domain.ports.input

/** Caso de uso: ¿el usuario con la sesión iniciada tiene este producto en favoritos? */
interface CheckFavoriteInputPort {
    suspend fun execute(productId: String): Result<Boolean>
}
