package com.ulpgc.ciclomarket.domain.ports.input

import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile

/** Puerto de Entrada para Registro de Cuenta */
interface RegisterInputPort {
    suspend fun execute(user: UserProfile, password: String): AuthResult<UserProfile>
}
