package com.example.goldapp.Presentation.Shops.Add.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.UseCase.ProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddproductsViewModel(private val productsUseCase: ProductsUseCase) : ViewModel() {

    private val _state = MutableStateFlow(AddProductsState())
    val state= _state.asStateFlow()

    fun addProduct(context: Context, productInfo: ProductInfo){
        viewModelScope.launch {
            _state.value = AddProductsState(isLoading = true)
            try {
                val result = productsUseCase.productsInsert(context, productInfo)
                _state.value = AddProductsState(isLoading = false, success = true)
            } catch (e: Exception) {
                _state.value = AddProductsState(isLoading = false, error = e.message.toString())
            }
        }
    }
}
data class AddProductsState(
    val isLoading: Boolean = false,
    val error: String = "",
    val success: Boolean = false
)