package dev.tiagoaguiar.kingburguer.auth.domain

import dev.tiagoaguiar.kingburguer.auth.data.LoginRequest
import dev.tiagoaguiar.kingburguer.auth.data.LoginResponse
import dev.tiagoaguiar.kingburguer.auth.data.UserCreateRequest
import dev.tiagoaguiar.kingburguer.auth.data.UserCreateResponse
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.auth.data.RefreshTokenRequest
import dev.tiagoaguiar.kingburguer.core.data.UserCredentials

//Interface com funções para autenticação e criação de usuário
interface AuthRepository {
    suspend fun login(loginRequest: LoginRequest, keepLogged: Boolean): ApiResult<LoginResponse>
    suspend fun postUser(userCreateRequest: UserCreateRequest): ApiResult<UserCreateResponse>
    suspend fun refreshToken(request: RefreshTokenRequest): ApiResult<LoginResponse>
    suspend fun fetchInitialCredentials(): UserCredentials
}