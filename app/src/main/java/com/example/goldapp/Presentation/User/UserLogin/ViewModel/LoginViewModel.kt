package com.example.goldapp.Presentation.User.UserLogin.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Common.ResultState
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.UseCase.SignInUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val signInUseCase: SignInUseCase,
) : ViewModel() {
    private val _signinState = MutableStateFlow(SignInState())
    val signinState = _signinState.asStateFlow()




    fun signIn(userinfo: Userinfo) {
        viewModelScope.launch {

            _signinState.value = SignInState(loading = true)

            try {
                val result = signInUseCase.signin(userinfo)

                _signinState.value = SignInState(
                    loading = false,
                    success = result.toString()
                )

            } catch (e: Exception) {
                _signinState.value = SignInState(
                    loading = false,
                    error = e.message
                )
            }
        }
    }


}


data class SignInState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)

