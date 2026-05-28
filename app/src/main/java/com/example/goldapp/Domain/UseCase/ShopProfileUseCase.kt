package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.ShopResponse
import com.example.goldapp.Domain.Repo.Repo

class ShopProfileUseCase(private val repo: Repo) {
        suspend fun shopProfile(): ShopResponse{
            return repo.getShopData()
        }
}