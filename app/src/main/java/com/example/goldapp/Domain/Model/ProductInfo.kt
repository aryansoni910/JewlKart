package com.example.goldapp.Domain.Model

import kotlinx.serialization.Serializable

@Serializable
data class ProductInfo(

    val product_id: String? = null,

    val shop_id: String = "",

    val shop_name: String = "",

    val product_name: String = "",

    val category: String = "",

    val metal_type: String = "",

    val carat: Int = 0,

    val weight: Double = 0.0,

    val price: Double = 0.0,

    val image_url: String? = null,

    val status: String = "Pending",

    val add_to_cart: Boolean = false,

    val created_at: Long? = null,

    val user_id: String? = null,

    val user_name: String? = null,

    val user_phone: String? = null,

    val user_address: String? = null,
)