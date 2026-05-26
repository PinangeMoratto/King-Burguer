package dev.tiagoaguiar.kingburguer.auth.data

import dev.tiagoaguiar.kingburguer.core.api.KingBurguerService
import dev.tiagoaguiar.kingburguer.auth.domain.AuthRepository
import dev.tiagoaguiar.kingburguer.common.apiCall
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalDataSource
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalStorage
import dev.tiagoaguiar.kingburguer.core.data.UserCredentials
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val service: KingBurguerService,
    private val localDataSource: KingBurguerLocalDataSource
) : AuthRepository {

    override suspend fun login(loginRequest: LoginRequest, keepLogged: Boolean): ApiResult<LoginResponse> {
        val result = apiCall { service.login(loginRequest) }
        if (result is ApiResult.Success<LoginResponse>) {
            updateCredentials(result.data, keepLogged)
        }
        return result
    }

    override suspend fun postUser(userCreateRequest: UserCreateRequest): ApiResult<UserCreateResponse> {
        val result = apiCall { service.postUser(userCreateRequest) }
        return result
    }

    override suspend fun refreshToken(request: RefreshTokenRequest): ApiResult<LoginResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        val result = apiCall { service.refreshToken(request, token) }
        if (result is ApiResult.Success<LoginResponse>) {
            updateCredentials(result.data, true)
        }
        return result
    }

    override suspend fun fetchInitialCredentials() = localDataSource.fetchInitialUserCredentials()

    private suspend fun updateCredentials(data: LoginResponse, keepLogged: Boolean) {
        val newUserCredentials = UserCredentials(
            data.accessToken,
            data.refreshToken,
            data.expiresSeconds.toLong(),
            data.tokenType,
        )
        localDataSource.updateUserCredential(newUserCredentials, keepLogged)
    }

}