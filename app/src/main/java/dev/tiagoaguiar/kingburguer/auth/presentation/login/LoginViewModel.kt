package dev.tiagoaguiar.kingburguer.auth.presentation.login

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.tiagoaguiar.kingburguer.auth.data.LoginRequest
import dev.tiagoaguiar.kingburguer.auth.domain.AuthRepository
import dev.tiagoaguiar.kingburguer.auth.presentation.signup.FieldState
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.core.validation.EmailValidator
import dev.tiagoaguiar.kingburguer.core.validation.PasswordValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel //Injeção de dependência
class LoginViewModel @Inject constructor(
    private val repository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState()) //Controle de estado da tela de login

    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow() //Coleta o estado da tela

    var formState by mutableStateOf(FormState()) //Controle dos campos da tela de login

    private val emailValidator = EmailValidator() //Validação do campo email
    private val passwordValidator = PasswordValidator() //Validação do campo senha


    fun reset() { //Reseta o estado da tela de login
        _uiState.update { LoginUiState() }
    }

    fun updateEmail(newEmail: String) { //Atualiza o estado do campo email
        val textString = emailValidator.validate(newEmail)
        formState = formState.copy(
            email = FieldState(field = newEmail, error = textString, isValid = textString == null)
        )
        updateButton()
    }

    fun updatePassword(newPassword: String) { //Atualiza o estado do campo senha
        val textString = passwordValidator.validate(newPassword)
        formState = formState.copy(
            password = FieldState(
                field = newPassword,
                error = textString,
                isValid = textString == null
            )
        )

        updateButton()
    }

    fun updateRememberMe(rememberMe: Boolean) { //Atualiza o estado do campo lembrar sempre
        formState = formState.copy(
            rememberMe = rememberMe
        )
    }

    private fun updateButton() { //Atualiza o estado do botão de login
        val formIsValid = with(formState) {
            email.isValid && password.isValid
        }

        formState = formState.copy(
            formIsValid = formIsValid
        )
    }

    fun send() { //Envia os dados para o servidor
        _uiState.update { it.copy(isLoading = true) }

        // simulação de latencia de rede / atraso de chamada
        viewModelScope.launch {
            with(formState) {
                val loginRequest = LoginRequest(
                    username = email.field,
                    password = password.field,
                )

                val result = repository.login(loginRequest, rememberMe)
                Log.i("Teste", "result is $result")
                // grande poder da classe selada!
                // tratar nossas classes com WHEN

                when (result) {
                    is ApiResult.Success -> {
                        _uiState.update { it.copy(isLoading = false, goToHome = true) }
                    }
                    is ApiResult.Error -> {
                        _uiState.update { it.copy(isLoading = false, error = result.message) }
                    }
                }

            }
        }
    }

}