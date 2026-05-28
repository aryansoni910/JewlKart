package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Repo.Repo

class trackSellGoldUseCase (private val repo: Repo) {
    suspend fun getUserSellGold(): List<SellModel> {
        return repo.getUserSellGold()
    }
}