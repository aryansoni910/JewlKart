package com.example.goldapp.Presentation.User.SellGold.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.UseCase.SellUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SellViewModel (private val sellUseCase: SellUseCase): ViewModel() {

    private val _sellState = MutableStateFlow(SellState())
    val sellState = _sellState.asStateFlow()

    fun sell (sellModel: SellModel , context: Context){
        viewModelScope.launch {
            _sellState.value = SellState(loading = true)

            try {
                sellUseCase.sell(sellModel, context)
                _sellState.value = SellState(loading = false, success = "Sell successful")
            } catch (e: Exception) {
                _sellState.value = SellState(loading = false, error = e.message)
            }
        }
    }

}

data class SellState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)
