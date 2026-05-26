package dev.tiagoaguiar.kingburguer.coupon.presentation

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
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class CouponViewModel @Inject constructor(
    private val repository: KingBurguerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CouponUiState())
    val uiState: StateFlow<CouponUiState> = _uiState.asStateFlow()

    init {
        fetchCoupons()
    }

    fun fetchCoupons() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = repository.fetchCoupons()
            when (result) {
                is ApiResult.Success -> {
                    val coupons = result.data ?: emptyList()
                    _uiState.update {
                        it.copy(coupons = coupons, isLoading = false)
                    }
                    applyFilter(_uiState.value.filter)
                    fetchProductsNames(coupons.map { it.productId }.distinct())
                }
                is ApiResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = "Erro ao carregar") }
                }
            }
        }
    }

    private fun fetchProductsNames(productIds: List<Int>) {
        productIds.forEach { id ->
            if (!_uiState.value.productsNames.containsKey(id)) {
                viewModelScope.launch {
                    val result = repository.fetchProductById(id)
                    if (result is ApiResult.Success) {
                        result.data?.let { product ->
                            _uiState.update { 
                                val newMap = it.productsNames.toMutableMap()
                                newMap[id] = product.name
                                it.copy(productsNames = newMap)
                            }
                        }
                    }
                }
            }
        }
    }

    fun applyFilter(filter: CouponFilter) {
        val now = Date()
        val filtered = when (filter) {
            CouponFilter.ACTIVE -> _uiState.value.coupons.filter { it.expiresDate.after(now) }
            CouponFilter.EXPIRED -> _uiState.value.coupons.filter { it.expiresDate.before(now) }
            CouponFilter.ALL -> _uiState.value.coupons
        }
        _uiState.update { it.copy(filteredCoupons = filtered, filter = filter) }
    }

}
