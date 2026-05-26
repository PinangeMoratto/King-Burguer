package dev.tiagoaguiar.kingburguer.product.presentation

import dev.tiagoaguiar.kingburguer.product.data.CouponResponse
import dev.tiagoaguiar.kingburguer.product.data.ProductDetailResponse

data class ProductUiState(
    val isLoading: Boolean = false,
    val productDetail: ProductDetailResponse? = null,
    val coupon: CouponResponse? = null,
    val error: String? = null
)
