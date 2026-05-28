package com.example.goldapp.Presentation.User.UserSignUp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.UseCase.SignUpUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SignUpViewModel(private val signUpUseCase: SignUpUseCase) : ViewModel()  {
    private val _signupstate = MutableStateFlow(SignUpState())
    val signupstate = _signupstate.asStateFlow()

     fun signup(userinfo: Userinfo){
        _signupstate.value = SignUpState(loading = true)

         viewModelScope.launch {
        try {
            val result = signUpUseCase.signup(userinfo)
            _signupstate.value = SignUpState(
                loading = false,
                success = result.toString()
            )
        }
        catch (e:Exception){
            _signupstate.value = SignUpState(
                loading = false,
                error = e.message
            )
        }
         }
    }

}
data class SignUpState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)