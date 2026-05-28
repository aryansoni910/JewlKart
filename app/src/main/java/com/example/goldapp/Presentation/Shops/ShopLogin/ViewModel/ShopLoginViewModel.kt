package com.example.goldapp.Presentation.Shops.ShopLogin.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.SigninRequest
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.UseCase.ShopSignInUseCas
import com.example.goldapp.Presentation.User.UserLogin.ViewModel.SignInState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShopLoginViewModel (private val shopSignInUseCas: ShopSignInUseCas) : ViewModel(){

    private val _shopSignInState = MutableStateFlow(ShopSignInState())
    val shopSignInState = _shopSignInState.asStateFlow()


    fun shopsignin (signinRequest: SigninRequest) {
        viewModelScope.launch {

            _shopSignInState.value = ShopSignInState(loading = true)

            try {
                val result = shopSignInUseCas.ShopSignIn(signinRequest)

                _shopSignInState.value = ShopSignInState(
                    loading = false,
                    success = result.toString()
                )

            } catch (e: Exception) {
                _shopSignInState.value = ShopSignInState(
                    loading = false,
                    error = e.message
                )
            }
        }
    }

}

data class ShopSignInState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)