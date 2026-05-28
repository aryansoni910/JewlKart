package com.example.goldapp.Domain.Model

import kotlinx.serialization.Serializable


@Serializable
data class Userinfo(
    val name: String = "",
    val email: String = "",
    val password : String = "",
    val address: String = "",
    val phone : String= ""
)

