package com.example.goldapp.Domain.UseCase

import android.content.Context
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Repo.Repo
import javax.inject.Inject

class ShopSignUpUsecase (private val repo: Repo) {
    suspend fun ShopSignUp(shopinfo: ShopInfo , context: Context) {
        repo.ShopSignUp(shopinfo , context)
    }
}