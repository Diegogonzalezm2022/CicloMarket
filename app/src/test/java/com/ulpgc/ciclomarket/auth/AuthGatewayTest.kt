package com.ulpgc.ciclomarket.auth

import com.ulpgc.ciclomarket.adapters.secondary.persistence.mock.InMemoryAuthGateway
import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AuthGatewayTest {

    private lateinit var authGateway: InMemoryAuthGateway

    @Before
    fun setUp() {
        authGateway = InMemoryAuthGateway()
    }

    @Test
    fun `login fails with wrong password`() = runTest {
        val result = authGateway.loginWithEmail("demo@pamn.test", "wrongpassword")
        assertTrue(result is AuthResult.Error)
    }

    @Test
    fun `login succeeds with correct credentials`() = runTest {
        val result = authGateway.loginWithEmail("demo@pamn.test", "123456")
        assertTrue(result is AuthResult.Success)
        val currentUser = authGateway.getCurrentUser()
        assertNotNull(currentUser)
        assertEquals("demo@pamn.test", currentUser?.email)
    }

    @Test
    fun `register new user succeeds`() = runTest {
        val newProfile = UserProfile(id = "u99", username = "Elena", email = "elena@pamn.test")
        val registerResult = authGateway.register(newProfile, "password123")
        assertTrue(registerResult is AuthResult.Success)

        val currentUser = authGateway.getCurrentUser()
        assertEquals("elena@pamn.test", currentUser?.email)
    }

    @Test
    fun `logout clears current user`() = runTest {
        authGateway.loginWithEmail("demo@pamn.test", "123456")
        assertNotNull(authGateway.getCurrentUser())

        authGateway.logout()
        assertNull(authGateway.getCurrentUser())
    }
}
