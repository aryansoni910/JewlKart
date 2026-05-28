package com.example.goldapp.Presentation.User.ProductOrder.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.UseCase.GetAllProducytByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetProductByIdViewModel(private val getAllProducytByIdUseCase: GetAllProducytByIdUseCase):
    ViewModel() {

    private val _state = MutableStateFlow<GetProductByIdViewModelState>(
        GetProductByIdViewModelState()
    )
    val state = _state.asStateFlow()

    fun getProductById(){
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            try {
                val products = getAllProducytByIdUseCase.getAllByProducts()
                _state.value = _state.value.copy(isLoading = false, products = products)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message.toString())
            }
        }
    }
}
data class GetProductByIdViewModelState(
    val isLoading: Boolean = false,
    val products: List<ProductInfo> = emptyList(),
    val error: String = ""
)