package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.Repo.Repo

class SignInUseCase(private val repo: Repo) {
    suspend fun signin (userinfo: Userinfo) {
        repo.SignIn(userinfo)
    }
}