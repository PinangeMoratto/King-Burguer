package dev.tiagoaguiar.kingburguer.core.domain

import android.util.Log
import dev.tiagoaguiar.kingburguer.auth.data.RefreshTokenRequest
import dev.tiagoaguiar.kingburguer.auth.domain.AuthRepository
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CheckSessionUseCase @Inject constructor( //Classe para verificar se o usuário está logado
    private val repository: AuthRepository
) {

    operator fun invoke(): Flow<Boolean> = flow { //Função para verificar se o usuário está logado
        with(repository.fetchInitialCredentials()) {
            val res = when {
                accessToken.isEmpty() -> false // nunca logou = false = ir para tela de login
                System.currentTimeMillis() < expiresTimestamp -> true // está ativo (nao expirou) = tela principal
                else -> {
                    Log.d("SplashViewModel", "Token expired. try refresh token.")
                    val response = repository.refreshToken(RefreshTokenRequest(refreshToken))
                    when (response) {
                        is ApiResult.Success -> true
                        else -> false
                    }
                }
            }
            emit(res)
        }
    }

}