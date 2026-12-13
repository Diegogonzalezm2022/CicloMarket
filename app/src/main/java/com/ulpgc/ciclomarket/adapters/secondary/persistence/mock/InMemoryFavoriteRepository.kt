package com.ulpgc.ciclomarket.adapters.secondary.persistence.mock

import com.ulpgc.ciclomarket.domain.ports.output.FavoriteOutputPort

/** Favoritos en memoria, para probar sin Firebase. Se pierden al cerrar la app. */
class InMemoryFavoriteRepository : FavoriteOutputPort {

    private val favoritesByUser = mutableMapOf<String, MutableSet<String>>()

    override suspend fun isFavorite(userId: String, productId: String): Boolean =
        favoritesByUser[userId]?.contains(productId) == true

    override suspend fun add(userId: String, productId: String) {
        favoritesByUser.getOrPut(userId) { mutableSetOf() }.add(productId)
    }

    override suspend fun remove(userId: String, productId: String) {
        favoritesByUser[userId]?.remove(productId)
    }

    override suspend fun getFavorites(userId: String): List<String> =
        favoritesByUser[userId]?.toList().orEmpty().asReversed()
}
