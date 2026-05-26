package dev.tiagoaguiar.kingburguer.core.api

import dev.tiagoaguiar.kingburguer.BuildConfig
import dev.tiagoaguiar.kingburguer.auth.data.LoginRequest
import dev.tiagoaguiar.kingburguer.auth.data.LoginResponse
import dev.tiagoaguiar.kingburguer.auth.data.RefreshTokenRequest
import dev.tiagoaguiar.kingburguer.auth.data.UserCreateRequest
import dev.tiagoaguiar.kingburguer.auth.data.UserCreateResponse
import dev.tiagoaguiar.kingburguer.coupon.data.CouponsListResponse
import dev.tiagoaguiar.kingburguer.home.data.FeedResponse
import dev.tiagoaguiar.kingburguer.home.data.HighlightProductResponse
import dev.tiagoaguiar.kingburguer.product.data.CouponResponse
import dev.tiagoaguiar.kingburguer.product.data.ProductDetailResponse
import dev.tiagoaguiar.kingburguer.profile.data.ProfileResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface KingBurguerService {

    //Serviço para criação de usuário
    @POST("users")
    suspend fun postUser(
        @Body userCreateRequest: UserCreateRequest,
        @Header("x-secret-key") secretKey: String = BuildConfig.X_SECRET_KEY,
    ): Response<UserCreateResponse>

    //Serviço para login de usuário
    @POST("auth/login")
    suspend fun login(
        @Body loginRequest: LoginRequest,
        @Header("x-secret-key") secretKey: String = BuildConfig.X_SECRET_KEY,
    ): Response<LoginResponse>

    //Serviço para atualização de token
    @PUT("auth/refresh-token")
    suspend fun refreshToken(
        @Body request: RefreshTokenRequest,
        @Header("Authorization") token: String,
    ): Response<LoginResponse>

    // Serviço para buscar categorias de alimentos
    @GET("feed")
    suspend fun fetchFeed(
        @Header("Authorization") token: String,
    ) : Response<FeedResponse>

    //Serviço para buscar detalhes de um produto
    @GET("products/{id}")
    suspend fun fetchProductById(
        @Header("Authorization") token: String,
        @Path("id") productId: Int,
    ): Response<ProductDetailResponse>

    //Serviço para buscar perfil do usuário
    @GET("users/me")
    suspend fun fetchMe(
        @Header("Authorization") token: String,
    ): Response<ProfileResponse>

    //Serviço para criação de cupom de um produto específico
    @POST("products/{id}/coupon")
    suspend fun createCoupon(
        @Header("Authorization") token: String,
        @Path("id") productId: Int,
    ): Response<CouponResponse>

    // Serviço para buscar produto em destaque
    @GET("highlight")
    suspend fun fetchHighlight(
        @Header("Authorization") token: String,
    ): Response<HighlightProductResponse>

    //Serviço para busca de cupons
    @GET("coupons")
    suspend fun fetchCoupons(
        @Header("Authorization") token: String,
    ): Response<CouponsListResponse>

}