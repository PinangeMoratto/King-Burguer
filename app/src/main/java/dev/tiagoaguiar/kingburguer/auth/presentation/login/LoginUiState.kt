package dev.tiagoaguiar.kingburguer.auth.presentation.login

//Classe de estado da tela de login
data class LoginUiState(
    val isLoading: Boolean = false,
    val goToHome: Boolean = false,
    val error: String? = null
)