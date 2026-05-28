package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Repo.Repo

class UpdateGetAllCustomDesign (private val repo: Repo) {
        suspend fun updateCustomDesignStatus(designId: String, status: String) {
            repo.updateCustomDesignStatus(designId, status)
        }
}