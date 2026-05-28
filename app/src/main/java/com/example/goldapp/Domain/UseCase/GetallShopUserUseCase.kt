package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Repo.Repo

class GetallShopUserUseCase (private val repo : Repo) {

    suspend fun getallshopuser(): List<ShopInfo> {
        return repo.getallshopuser()
    }
}