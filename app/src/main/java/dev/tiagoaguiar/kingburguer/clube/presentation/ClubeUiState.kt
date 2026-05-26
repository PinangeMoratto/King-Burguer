package dev.tiagoaguiar.kingburguer.clube.presentation

import java.util.Date

data class ClubeUiState(
    val name: String = "",
    val document: String = "",
    val points: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null,
    val transactions: List<ExtratoTransaction> = emptyList()
)

data class ExtratoTransaction(
    val id: Int,
    val date: Date,
    val description: String,
    val points: Int,
    val type: TransactionType
)

enum class TransactionType {
    GAIN, EXPIRED
}
