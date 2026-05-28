package com.example.goldapp.Domain.Model

import kotlinx.serialization.Serializable

@Serializable
data class SellModel(

    val id: String? = null,

    val user_id: String? = null,

    val user_name: String? = null,

    val user_email: String? = null,

    val item_type: String? = null,

    val metal_type: String? = null,

    val weight: String? = null,

    val price: String? = null,

    val image_url: String? = null,

    val status: String? = null,

    val created_at: String? = null
)