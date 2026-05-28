package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Repo.Repo

class GetAllCustomDesign (private val repo: Repo) {
    suspend fun getAllCustomDesign(): List<UserCustomDesign> {
        return repo.getAllCustomDesigns()
    }
}