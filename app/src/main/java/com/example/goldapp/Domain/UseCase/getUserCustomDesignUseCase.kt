package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Repo.Repo

class getUserCustomDesignUseCase (private val repo: Repo) {

    suspend fun getUserCustomDesign():List<UserCustomDesign> {

  return   repo.getUsercustomdesign()
}}