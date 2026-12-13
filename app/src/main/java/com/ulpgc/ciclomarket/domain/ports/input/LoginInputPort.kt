package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile

/** Puerto de Entrada para Inicio de Sesión */
interface LoginInputPort {
    suspend fun execute(identifier: String, password: String): AuthResult<UserProfile>
}
