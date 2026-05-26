package dev.tiagoaguiar.kingburguer.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.main.domain.KingBurguerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: KingBurguerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        fetchCategories()
        fetchHighlight()
    }

    fun fetchCategories() {
        _uiState.update { it.copy(categoryUiState = CategoryUiState(isLoading = true)) }
        viewModelScope.launch {
            val response = repository.fetchFeed()
            when(response) {
                is ApiResult.Error -> {
                    val state = CategoryUiState(isLoading = false, error = response.message)
                    _uiState.update { it.copy(categoryUiState = state) }
                }
                is ApiResult.Success -> {
                    val state =
                        CategoryUiState(isLoading = false, categories = response.data.categories)
                    _uiState.update { it.copy(categoryUiState = state) }
                }
            }
        }
    }

    fun fetchHighlight() {
        _uiState.update { it.copy(highlightUiState = HighlightUiState(isLoading = true)) }
        viewModelScope.launch {
            val response = repository.fetchHighlight()
            when(response) {
                is ApiResult.Error -> {
                    val state = HighlightUiState(isLoading = false, error = response.message)
                    _uiState.update { it.copy(highlightUiState = state) }
                }
                is ApiResult.Success -> {
                    val state = HighlightUiState(isLoading = false, product = response.data)
                    _uiState.update { it.copy(highlightUiState = state) }
                }
            }
        }
    }

}