package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Repo.Repo

class UpdateShopUseCase (private val repo: Repo) {
    suspend fun updateShop(shopInfo: ShopInfo){
        return repo.updateShop(shopInfo)
    }
}