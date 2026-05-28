package com.example.goldapp.Domain.UseCase

import android.content.Context
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Repo.Repo

class ProductsUseCase (private val repo: Repo) {
   suspend fun productsInsert(context: Context, productInfo: ProductInfo) = repo.insertProduct(context, productInfo)
}