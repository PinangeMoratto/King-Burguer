package dev.tiagoaguiar.kingburguer.home.presentation

import dev.tiagoaguiar.kingburguer.home.data.CategoryResponse
import dev.tiagoaguiar.kingburguer.home.data.HighlightProductResponse

data class HomeUiState(
    val categoryUiState: CategoryUiState = CategoryUiState(),
    val highlightUiState: HighlightUiState = HighlightUiState()
)

data class CategoryUiState(
    val isLoading: Boolean = false,
    val categories: List<CategoryResponse> = emptyList(),
    val error: String? = null,
)

data class HighlightUiState(
    val isLoading: Boolean = false,
    val product: HighlightProductResponse? = null,
    val error: String? = null,
)