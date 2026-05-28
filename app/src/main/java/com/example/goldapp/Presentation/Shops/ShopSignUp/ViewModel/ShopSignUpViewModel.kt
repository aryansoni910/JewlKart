package com.example.goldapp.Presentation.Shops.ShopSignUp.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.UseCase.ShopSignUpUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShopSignUpViewModel (private val shopSignUpUsecase: ShopSignUpUsecase) : ViewModel() {
 private val _shopSignUpState = MutableStateFlow(ShopSignUpState())
    val shopSignUpState = _shopSignUpState.asStateFlow()


     fun shopsignup (shopinfo: ShopInfo , context: Context) {
        _shopSignUpState.value = ShopSignUpState(loading = true)
       viewModelScope.launch {
        try {
            val result = shopSignUpUsecase.ShopSignUp(shopinfo , context)

            _shopSignUpState.value = ShopSignUpState(
                loading = false,
                success = result.toString()
            )
        }catch (e: Exception) {
            _shopSignUpState.value = ShopSignUpState(
                loading = false,
                error = e.message
            )
        }
        }}
}
data class ShopSignUpState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)