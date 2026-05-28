package com.example.goldapp.Presentation.User.AllShopUser.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.UseCase.GetallShopUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetAllShopViewmodel(
    private val getallShopUserUseCase: GetallShopUserUseCase
) : ViewModel() {

    private val _getallShopUserState = MutableStateFlow(ShopState())
    val getallShopUserState = _getallShopUserState.asStateFlow()


    fun getallshopuser(){
        viewModelScope.launch {
            _getallShopUserState.value =
                _getallShopUserState.value.copy(
                    isLoading = true
                )

            try {

                val result = getallShopUserUseCase.getallshopuser()

                _getallShopUserState.value =
                    _getallShopUserState.value.copy(
                        isLoading = false,
                        shops = result
                    )

            } catch (e: Exception) {

                _getallShopUserState.value =
                    _getallShopUserState.value.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown Error"
                    )
            }
        }
    }

}

data class ShopState(

    val isLoading: Boolean = false,

    val shops: List<ShopInfo> = emptyList(),

    val error: String = ""
)