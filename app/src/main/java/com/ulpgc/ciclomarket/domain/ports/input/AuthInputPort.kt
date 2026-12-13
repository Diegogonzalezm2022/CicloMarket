package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile

/**
 * Puerto de Entrada (Primary Port) para Autenticación y Gestión de Usuarios.
 */
interface AuthInputPort {
    suspend fun getCurrentUser(): UserProfile?
    suspend fun login(identifier: String, password: String): AuthResult<UserProfile>
    suspend fun register(user: UserProfile, password: String): AuthResult<UserProfile>
    suspend fun updateProfile(user: UserProfile): AuthResult<UserProfile>
    suspend fun logout()
    suspend fun deleteAccount(password: String): AuthResult<Unit>
}
