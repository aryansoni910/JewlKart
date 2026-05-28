package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Repo.Repo

class acceptorder(private val repo: Repo) {
 suspend   fun acceptorder(productId: String, productInfo: ProductInfo) = repo.acceptorder(productId, productInfo)
}