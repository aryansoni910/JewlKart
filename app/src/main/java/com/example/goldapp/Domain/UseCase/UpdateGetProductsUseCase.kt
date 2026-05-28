package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Repo.Repo

class UpdateGetProductsUseCase(private val repo: Repo) {

    suspend fun updateProduct(
        productId: String , productInfo: ProductInfo
    ) {
        repo.updateProduct(productId, productInfo)
    }
}