package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.Repo.Repo

class SignUpUseCase (private val repo: Repo){
    suspend  fun signup(userinfo: Userinfo) {
        repo.SignUp(userinfo)
    }
}