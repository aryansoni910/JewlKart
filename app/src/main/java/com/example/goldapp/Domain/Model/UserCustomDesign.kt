package com.example.goldapp.Domain.Model

import kotlinx.serialization.Serializable

@Serializable
data class UserCustomDesign(

    val id: String? = null,

    val user_id: String? = null,

    val user_name: String? = null,

    val user_email: String? = null,

    val metal: String? = null,

    val gram: Double? = null,

    val carat: Int? = null,

    val image_url: String? = null,

    val description: String? = null,

    val status: String? = "Pending",

    val created_at: String? = null
)