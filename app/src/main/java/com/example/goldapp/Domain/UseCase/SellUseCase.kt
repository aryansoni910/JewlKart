package com.example.goldapp.Domain.UseCase

import android.content.Context
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Repo.Repo

class SellUseCase (private  val repo: Repo) {
    suspend fun sell(sellModel: SellModel , context: Context) {
        repo.uploadSellGold(context,sellModel)
    }
}