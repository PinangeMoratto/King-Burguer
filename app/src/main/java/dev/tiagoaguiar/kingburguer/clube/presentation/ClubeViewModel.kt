package dev.tiagoaguiar.kingburguer.clube.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.main.domain.KingBurguerRepository
import dev.tiagoaguiar.kingburguer.product.data.CouponResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class ClubeViewModel @Inject constructor(
    private val repository: KingBurguerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClubeUiState())
    val uiState: StateFlow<ClubeUiState> = _uiState.asStateFlow()

    private val POINTS_PER_COUPON = 5

    init {
        fetchUserData()
    }

    fun fetchUserData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Busca dados do perfil
            val profileResult = repository.fetchMe()
            // Busca cupons para calcular pontos
            val couponsResult = repository.fetchCoupons()

            if (profileResult is ApiResult.Success && couponsResult is ApiResult.Success) {
                val coupons = couponsResult.data ?: emptyList()
                val now = Date()
                
                // Filtra apenas os cupons que ainda não expiraram para o saldo atual
                val activeCoupons = coupons.filter { it.expiresDate.after(now) }
                
                // Gera a lista de transações para o extrato
                val transactions = generateTransactions(coupons)

                _uiState.update {
                    it.copy(
                        name = profileResult.data?.name ?: "",
                        document = profileResult.data?.document ?: "",
                        points = activeCoupons.size * POINTS_PER_COUPON,
                        transactions = transactions,
                        isLoading = false
                    )
                }
            } else {
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        error = "Erro ao carregar dados do Clube"
                    ) 
                }
            }
        }
    }

    private fun generateTransactions(coupons: List<CouponResponse>): List<ExtratoTransaction> {
        val transactions = mutableListOf<ExtratoTransaction>()
        val now = Date()

        coupons.forEach { coupon ->
            // Transação de Ganho (quando o cupom foi criado)
            transactions.add(
                ExtratoTransaction(
                    id = coupon.id,
                    date = coupon.createdDate,
                    description = "Ganho de pontos",
                    points = POINTS_PER_COUPON,
                    type = TransactionType.GAIN
                )
            )

            // Transação de Expiração (se já expirou ou vai expirar)
            if (coupon.expiresDate.before(now)) {
                transactions.add(
                    ExtratoTransaction(
                        id = coupon.id + 1000000, // ID único simples para a expiração
                        date = coupon.expiresDate,
                        description = "Pontos expirados",
                        points = -POINTS_PER_COUPON,
                        type = TransactionType.EXPIRED
                    )
                )
            }
        }

        // Ordena por data decrescente (mais recente primeiro)
        return transactions.sortedByDescending { it.date }
    }
}
