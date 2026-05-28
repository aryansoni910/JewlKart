package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Repo.Repo

class ShopLogoutUseCase(private val repo: Repo) {
    suspend fun shopLogout() {
        repo.Shoplogout()
    }
}