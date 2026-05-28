package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.SigninRequest
import com.example.goldapp.Domain.Repo.Repo

class ShopSignInUseCas (private val repo: Repo) {
    suspend fun ShopSignIn(signinRequest: SigninRequest) {
        repo.ShopSignIn(signinRequest)

    }
}