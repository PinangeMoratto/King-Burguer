package dev.tiagoaguiar.kingburguer.coupon.presentation

import dev.tiagoaguiar.kingburguer.product.data.CouponResponse

enum class CouponFilter { ALL, ACTIVE, EXPIRED }

data class CouponUiState(
    val coupons: List<CouponResponse> = emptyList(),
    val filteredCoupons: List<CouponResponse> = emptyList(),
    val productsNames: Map<Int, String> = emptyMap(),
    val isLoading: Boolean = false,
    val filter: CouponFilter = CouponFilter.ACTIVE,
    val error: String? = null
)