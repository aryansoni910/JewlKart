package com.example.goldapp.Presentation.Shops.ProductsOrder.ViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.UseCase.acceptorder
import com.example.goldapp.Domain.UseCase.accpetordershowUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AcceptOrderViewModel(
    private val acceptorder: acceptorder,
    private val accpetordershowUseCase: accpetordershowUseCase
): ViewModel() {

    private val _state =
        MutableStateFlow(AcceptOrderState())
    val state = _state.asStateFlow()

    private val _getstate =
        MutableStateFlow(AcceptOrderGetState())
    val getstate = _getstate.asStateFlow()

    fun acceptOrder(productId: String, productInfo: ProductInfo) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val response = acceptorder.acceptorder(productId, productInfo)
                _state.value = _state.value.copy(isLoading = false, success = true)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message.toString())
            }
        }
    }
    fun acceptgetstate(){
        viewModelScope.launch {
            _getstate.value = _getstate.value.copy(isLoading = true)
            try {
                val response = accpetordershowUseCase.getaccpetedorders()
                _getstate.value = _getstate.value.copy(isLoading = false, products = response)
            } catch (e: Exception) {
                _getstate.value = _getstate.value.copy(isLoading = false, error = e.message.toString())
            }
        }
    }
}
data class AcceptOrderState(
    val isLoading: Boolean = false,
    val error: String = "",
    val success: Boolean = false
)

data class AcceptOrderGetState(
    val isLoading: Boolean = false,
    val error: String = "",
    val products: List<ProductInfo> = emptyList()
)