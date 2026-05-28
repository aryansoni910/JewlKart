package com.example.goldapp.Domain.Model

import android.media.Image
import android.net.Uri
import java.io.Serializable


data class ShopInfo(
    val shopname: String,
    val ownername: String,
    val email: String,
    val password: String,
    val address: String,
    val phone: String,
    val shopimage: Uri

): Serializable

data class SigninRequest(
    val email: String,
    val password: String

)
data class ShopFormData(
    val ownername: String,
    val email: String,
    val phone: String,
    val password: String
): Serializable



@kotlinx.serialization.Serializable
data class ShopResponse(

    val id: String = "",
    val shopname: String = "",
    val ownername: String = "",
    val email: String = "",
    val password: String = "",
    val address: String = "",
    val phone: String = "",
    val shopimage: String = ""

)