package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.Repo.Repo

class GetUserBYdata(private val repo: Repo) {
   suspend fun getUserbydata(): Userinfo {
       return repo.getUserbydata()
    }
}