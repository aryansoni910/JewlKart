package com.example.goldapp.Domain.UseCase

import android.content.Context
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Repo.Repo

class UserCustomDesignUseCase (private val repo: Repo) {
    suspend fun insertDesign(userCustomDesign: UserCustomDesign , context: Context){
        repo.insertDesign(context, userCustomDesign)
    }
}
