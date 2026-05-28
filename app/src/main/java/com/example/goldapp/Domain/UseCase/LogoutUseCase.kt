package com.example.goldapp.Domain.UseCase

import com.example.goldapp.Domain.Repo.Repo

class LogoutUseCase (private val repo: Repo) {
   suspend fun logout(){
         repo.logout()

    }
}