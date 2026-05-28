package com.example.goldapp.Presentation.User.GetAllProducts.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.UseCase.GetAllProductsUseCase
import com.example.goldapp.Domain.UseCase.UpdateGetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetAllProductsViewModel(

    private val getAllProductsUseCase: GetAllProductsUseCase,

    private val updateGetProductsUseCase: UpdateGetProductsUseCase

) : ViewModel() {

    private val _state =
        MutableStateFlow(ProductState())

    val state = _state.asStateFlow()

    private val _updateState =
        MutableStateFlow(UpdateState())

    val updateState =
        _updateState.asStateFlow()

    init {

        getProducts()
    }

    fun getProducts() {

        viewModelScope.launch {

            _state.value =
                _state.value.copy(
                    isLoading = true
                )

            try {

                val response =
                    getAllProductsUseCase
                        .getAllProducts()

                _state.value =
                    _state.value.copy(

                        isLoading = false,

                        products = response
                    )

            } catch (e: Exception) {

                _state.value =
                    _state.value.copy(

                        isLoading = false,

                        error =
                            e.message.toString()
                    )
            }
        }
    }

    fun updateProducts(

        productId: String,

        productInfo: ProductInfo
    ) {

        viewModelScope.launch {

            _updateState.value =
                _updateState.value.copy(
                    isLoading = true,
                    error = "",
                    successMessage = ""
                )

            try {

                updateGetProductsUseCase
                    .updateProduct(
                        productId,
                        productInfo
                    )

                _updateState.value =
                    _updateState.value.copy(

                        isLoading = false,

                        successMessage =
                            "Product Added To Cart"
                    )

                // REFRESH PRODUCTS
                getProducts()

            } catch (e: Exception) {

                _updateState.value =
                    _updateState.value.copy(

                        isLoading = false,

                        error =
                            e.message.toString()
                    )
            }
        }
    }
    fun clearMessages() {

        _updateState.value =
            _updateState.value.copy(

                successMessage = "",

                error = ""
            )
    }
}

data class ProductState(

    val isLoading: Boolean = false,

    val products: List<ProductInfo> = emptyList(),

    val error: String = ""
)

data class UpdateState(

    val isLoading: Boolean = false,

    val successMessage: String = "",

    val error: String = ""
)