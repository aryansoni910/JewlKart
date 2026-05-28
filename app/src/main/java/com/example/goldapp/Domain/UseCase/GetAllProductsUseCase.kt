package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Repo.Repo

class GetAllProductsUseCase(private val repo: Repo) {
    suspend fun getAllProducts(): List<ProductInfo> {
        return repo.getAllProducts()
    }
}