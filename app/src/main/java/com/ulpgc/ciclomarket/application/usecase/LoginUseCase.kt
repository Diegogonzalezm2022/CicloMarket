package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile
import com.ulpgc.ciclomarket.domain.ports.input.AuthInputPort
import com.ulpgc.ciclomarket.domain.ports.input.LoginInputPort

/**
 * Caso de Uso de Login delegando en [AuthInputPort].
 */
class LoginUseCase(
    private val authInputPort: AuthInputPort
) : LoginInputPort {

    override suspend fun execute(identifier: String, password: String): AuthResult<UserProfile> {
        return authInputPort.login(identifier, password)
    }
}
