package dev.tiagoaguiar.kingburguer.profile.presentation

import dev.tiagoaguiar.kingburguer.profile.data.ProfileResponse

data class ProfileUiState(
    val isLoading: Boolean = false,
    val profile: ProfileResponse? = null,
    val error: String? = null
)