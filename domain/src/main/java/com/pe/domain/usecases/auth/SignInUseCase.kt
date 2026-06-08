package com.pe.domain.usecases.auth

import com.pe.common.model.domain.DataAuth
import com.pe.common.model.platform.Result
import com.pe.domain.repository.AuthRepository
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        email: String?,
        password: String?
    ): Result<DataAuth> = authRepository.signIn(
        email = email,
        password = password
    )
}