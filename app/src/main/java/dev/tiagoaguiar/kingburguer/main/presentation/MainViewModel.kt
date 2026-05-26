package dev.tiagoaguiar.kingburguer.main.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalStorage
import dev.tiagoaguiar.kingburguer.core.data.UserCredentials
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val localStorage: KingBurguerLocalStorage
) : ViewModel() {

    private val _uiState = MutableStateFlow(false) // false -> permanecer | true -> DEVE SAIR
    val uiStorage: StateFlow<Boolean> = _uiState.asStateFlow()


    fun logout() {
        viewModelScope.launch {
            localStorage.updateUserCredential(UserCredentials())
            _uiState.value = true
        }
    }

    fun reset() {
        _uiState.value = false
    }

}