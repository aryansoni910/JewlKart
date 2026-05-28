package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.Repo.Repo

class UpdateUserdataUseCase (private val repo: Repo) {
    suspend fun updateuser(userinfo: Userinfo){
        repo.updateUser(userinfo)
    }
}