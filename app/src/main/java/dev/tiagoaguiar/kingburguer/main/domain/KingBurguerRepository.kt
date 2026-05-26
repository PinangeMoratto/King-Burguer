package dev.tiagoaguiar.kingburguer.main.domain

import dev.tiagoaguiar.kingburguer.common.apiCall
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.home.data.FeedResponse
import dev.tiagoaguiar.kingburguer.home.data.HighlightProductResponse
import dev.tiagoaguiar.kingburguer.product.data.CouponResponse
import dev.tiagoaguiar.kingburguer.product.data.ProductDetailResponse
import dev.tiagoaguiar.kingburguer.profile.data.ProfileResponse

interface KingBurguerRepository {

    suspend fun fetchFeed(): ApiResult<FeedResponse>

    suspend fun fetchMe(): ApiResult<ProfileResponse>

    suspend fun createCoupon(productId: Int): ApiResult<CouponResponse>

    suspend fun fetchHighlight(): ApiResult<HighlightProductResponse>

    suspend fun fetchProductById(productId: Int): ApiResult<ProductDetailResponse>

    suspend fun fetchCoupons(): ApiResult<List<CouponResponse>>
}