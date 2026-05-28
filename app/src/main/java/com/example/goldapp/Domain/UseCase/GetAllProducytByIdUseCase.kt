package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Repo.Repo

class GetAllProducytByIdUseCase(private val repo: Repo) {
    suspend fun getAllByProducts(): List<ProductInfo> {
        return repo.getAllByProducts()
    }
}