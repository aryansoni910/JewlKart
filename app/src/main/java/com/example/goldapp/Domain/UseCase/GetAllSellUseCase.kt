package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Repo.Repo

class GetAllSellUseCase (private val repo: Repo) {
    suspend fun getAllSell(): List<SellModel> {
        return repo.getAllSellGold()
    }
}