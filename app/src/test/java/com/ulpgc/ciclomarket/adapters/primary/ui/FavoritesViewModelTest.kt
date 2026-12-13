package com.ulpgc.ciclomarket.adapters.primary.ui

import com.ulpgc.ciclomarket.adapters.primary.ui.favorites.FavoritesUiState
import com.ulpgc.ciclomarket.adapters.primary.ui.favorites.FavoritesViewModel
import com.ulpgc.ciclomarket.adapters.secondary.persistence.mock.InMemoryAuthGateway
import com.ulpgc.ciclomarket.adapters.secondary.persistence.mock.InMemoryFavoriteRepository
import com.ulpgc.ciclomarket.adapters.secondary.persistence.mock.InMemoryProductRepository
import com.ulpgc.ciclomarket.application.usecase.CreateProductUseCase
import com.ulpgc.ciclomarket.application.usecase.GetFavoritesUseCase
import com.ulpgc.ciclomarket.application.usecase.SetFavoriteUseCase
import com.ulpgc.ciclomarket.domain.model.ProductTag
import com.ulpgc.ciclomarket.domain.model.UserProfile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FavoritesViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var authGateway: InMemoryAuthGateway
    private lateinit var favoriteRepository: InMemoryFavoriteRepository
    private lateinit var productRepository: InMemoryProductRepository
    private lateinit var getFavoritesUseCase: GetFavoritesUseCase
    private lateinit var setFavoriteUseCase: SetFavoriteUseCase
    private lateinit var createProductUseCase: CreateProductUseCase
    private lateinit var viewModel: FavoritesViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        authGateway = InMemoryAuthGateway()
        favoriteRepository = InMemoryFavoriteRepository()
        productRepository = InMemoryProductRepository()
        getFavoritesUseCase = GetFavoritesUseCase(authGateway, favoriteRepository, productRepository)
        setFavoriteUseCase = SetFavoriteUseCase(authGateway, favoriteRepository)
        createProductUseCase = CreateProductUseCase(authGateway, productRepository)
        viewModel = FavoritesViewModel(getFavoritesUseCase, setFavoriteUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadFavorites shows empty state when no favorites exist`() = runTest {
        val userMe = UserProfile(id = "user_me", username = "Yo", email = "yo@test.com")
        authGateway.register(userMe, "123456")

        viewModel.loadFavorites()
        assertTrue(viewModel.uiState is FavoritesUiState.Empty)
    }

    @Test
    fun `loadFavorites shows success state when favorites exist`() = runTest {
        val userMe = UserProfile(id = "user_me", username = "Yo", email = "yo@test.com")
        authGateway.register(userMe, "123456")

        val product = createProductUseCase.execute("Teclado", "Mecánico", 5000L, listOf(ProductTag.ELECTRONICS), emptyList()).getOrThrow()
        setFavoriteUseCase.execute(product.id, true)

        viewModel.loadFavorites()

        val state = viewModel.uiState
        assertTrue(state is FavoritesUiState.Success)
        val list = (state as FavoritesUiState.Success).products
        assertEquals(1, list.size)
        assertEquals(product.id, list.first().id)
    }
}
