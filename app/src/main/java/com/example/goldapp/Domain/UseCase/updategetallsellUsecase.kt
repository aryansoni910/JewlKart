package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Repo.Repo

class updategetallsellUsecase(private val repo: Repo) {
    suspend fun updatesellStatus(sellId: String, status: String) {
        repo.updateSellStatus(sellId, status)
    }
}