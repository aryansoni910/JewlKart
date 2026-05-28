package com.example.goldapp.Domain.Model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoldResponse(

    @SerialName("price")
    val price: Double? = 0.0,

    @SerialName("currency")
    val currency: String? = "",

    @SerialName("metal")
    val metal: String? = ""
)