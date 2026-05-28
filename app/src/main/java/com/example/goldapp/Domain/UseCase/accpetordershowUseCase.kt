package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Repo.Repo

class accpetordershowUseCase(private val repo: Repo) {
    suspend fun getaccpetedorders() = repo.getAllaccpetProducts()
}