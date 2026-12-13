package com.ulpgc.ciclomarket.application.usecase

import com.ulpgc.ciclomarket.domain.model.AuthResult
import com.ulpgc.ciclomarket.domain.model.UserProfile
import com.ulpgc.ciclomarket.domain.ports.input.AuthInputPort
import com.ulpgc.ciclomarket.domain.ports.input.RegisterInputPort

/**
 * Caso de Uso de Registro delegando en [AuthInputPort].
 */
class RegisterUseCase(
    private val authInputPort: AuthInputPort
) : RegisterInputPort {

    override suspend fun execute(user: UserProfile, password: String): AuthResult<UserProfile> {
        return authInputPort.register(user, password)
    }
}
