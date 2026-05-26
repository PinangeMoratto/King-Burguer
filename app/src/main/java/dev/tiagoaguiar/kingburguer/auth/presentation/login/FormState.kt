package dev.tiagoaguiar.kingburguer.auth.presentation.login

import dev.tiagoaguiar.kingburguer.auth.presentation.signup.FieldState

//Responsável por armazenar o estado das variáveis
data class FormState(
    val email: FieldState = FieldState(),
    val password: FieldState = FieldState(),
    val rememberMe: Boolean = false,
    val formIsValid: Boolean = false
)