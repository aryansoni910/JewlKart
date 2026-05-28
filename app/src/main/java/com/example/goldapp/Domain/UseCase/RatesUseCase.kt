package com.example.goldapp.Domain.UseCase




import com.example.goldapp.Domain.Model.GoldResponse
import com.example.goldapp.Domain.Repo.Repo
class RatesUseCase(
    private val repo: Repo
) {

    suspend operator fun invoke(symbol: String): GoldResponse? {

        return repo.getMetalPrice(symbol)
    }
}