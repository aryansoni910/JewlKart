package com.example.goldapp.Presentation.Shops.ShopProfile.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.ShopResponse
import com.example.goldapp.Domain.UseCase.ShopLogoutUseCase
import com.example.goldapp.Domain.UseCase.ShopProfileUseCase
import com.example.goldapp.Domain.UseCase.UpdateShopUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShopProfileViewModel(
    private val shopProfileUseCase: ShopProfileUseCase,
    private val updateShopUseCase: UpdateShopUseCase,
    private val shopLogoutUseCase: ShopLogoutUseCase
) : ViewModel() {
    private val _shopState =
        MutableStateFlow(GetShopState())

    val shopState = _shopState.asStateFlow()


    private val _updateShopState =
        MutableStateFlow(UpdateShopState())

    val updateShopState =
        _updateShopState.asStateFlow()

    fun updateShop(
        shopInfo: ShopInfo
    ) {

        viewModelScope.launch {

            _updateShopState.value =
                UpdateShopState(loading = true)

            try {

                updateShopUseCase.updateShop(shopInfo)

                _updateShopState.value =
                    UpdateShopState(
                        success = "Updated Successfully"
                    )
                getShopData()

            } catch (e: Exception) {

                _updateShopState.value =
                    UpdateShopState(
                        error = e.message
                    )
            }
        }
    }
    fun resetUpdateState() {
        _updateShopState.value = UpdateShopState()
    }
    fun shopLogout() {
        viewModelScope.launch {
        shopLogoutUseCase.shopLogout()
    }}
    fun getShopData() {

        viewModelScope.launch {

            _shopState.value =
                GetShopState(loading = true)

            try {

                val result =
                    shopProfileUseCase.shopProfile()

                _shopState.value =
                    GetShopState(success = result)

            } catch (e: Exception) {

                _shopState.value =
                    GetShopState(error = e.message)
            }
        }
    }

}



data class UpdateShopState(

    val loading: Boolean = false,

    val success: String? = null,

    val error: String? = null
)
data class GetShopState(

    val loading: Boolean = false,

    val success: ShopResponse? = null,

    val error: String? = null
)