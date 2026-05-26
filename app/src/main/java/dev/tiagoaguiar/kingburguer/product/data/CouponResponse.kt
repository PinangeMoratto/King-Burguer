package dev.tiagoaguiar.kingburguer.product.data

import com.google.gson.annotations.SerializedName
import java.util.Date

data class CouponResponse(
    val id: Int,
    @SerializedName("user_id")
    val userId: Int,
    @SerializedName("expiration_at")
    val expiresDate: Date,
    @SerializedName("product_id")
    val productId: Int,
    val coupon: String,
    @SerializedName("created_at")
    val createdDate: Date,
)
