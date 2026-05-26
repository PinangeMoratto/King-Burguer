package dev.tiagoaguiar.kingburguer.main.data

import dev.tiagoaguiar.kingburguer.common.apiCall
import dev.tiagoaguiar.kingburguer.core.api.KingBurguerService
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalDataSource
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalStorage
import dev.tiagoaguiar.kingburguer.home.data.FeedResponse
import dev.tiagoaguiar.kingburguer.home.data.HighlightProductResponse
import dev.tiagoaguiar.kingburguer.main.domain.KingBurguerRepository
import dev.tiagoaguiar.kingburguer.product.data.CouponResponse
import dev.tiagoaguiar.kingburguer.product.data.ProductDetailResponse
import dev.tiagoaguiar.kingburguer.profile.data.ProfileResponse
import javax.inject.Inject

class KingBurguerRepositoryImpl @Inject constructor(
    private val service: KingBurguerService,
    private val localDataSource: KingBurguerLocalDataSource
): KingBurguerRepository {

    //"get"
    override suspend fun fetchFeed(): ApiResult<FeedResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        return apiCall { service.fetchFeed(token) }
    }

    override suspend fun fetchMe(): ApiResult<ProfileResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        return apiCall { service.fetchMe(token) }
    }

    override suspend fun createCoupon(productId: Int): ApiResult<CouponResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        return apiCall { service.createCoupon(token, productId) }
    }

    override suspend fun fetchHighlight(): ApiResult<HighlightProductResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        return apiCall { service.fetchHighlight(token) }
    }

    override suspend fun fetchProductById(productId: Int): ApiResult<ProductDetailResponse> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        return apiCall { service.fetchProductById(token, productId) }
    }

    override suspend fun fetchCoupons(): ApiResult<List<CouponResponse>> {
        val userCredentials = localDataSource.fetchInitialUserCredentials()
        val token = "${userCredentials.tokenType} ${userCredentials.accessToken}"
        // Chamada ajustada
        return apiCall {
            val response = service.fetchCoupons(token)
            // Se a resposta for sucesso, extraímos a lista do corpo'
            if (response.isSuccessful) {
                val body = response.body()
                retrofit2.Response.success(body?.data ?: emptyList())
            } else {
                response as retrofit2.Response<List<CouponResponse>>
            }
        }
    }

}