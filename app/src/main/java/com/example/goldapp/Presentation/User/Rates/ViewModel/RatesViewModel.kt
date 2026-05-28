package com.example.goldapp.Presentation.User.Rates.ViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.UseCase.RatesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RatesViewModel(
    private val ratesUseCase: RatesUseCase
) : ViewModel() {

    private val _ratesState = MutableStateFlow(RatesState())

    val ratesState = _ratesState.asStateFlow()

    fun fetchRates() {

        viewModelScope.launch {

            _ratesState.value = _ratesState.value.copy(
                isLoading = true
            )

            try {

                // GOLD
                val goldResponse = ratesUseCase("XAU")

                // SILVER
                val silverResponse = ratesUseCase("XAG")

                Log.d("GOLD_DATA", goldResponse.toString())

                /*
                 API returns ounce price in USD
                 */

                val usdToInr = 95.0

                // 1 ounce = 31.1035 grams

                val goldPerGram24K =
                    ((goldResponse?.price ?: 0.0) * usdToInr) / 31.1035

                val gold22K = goldPerGram24K * 0.916

                val gold18K = goldPerGram24K * 0.750

                val silverPerGram =
                    ((silverResponse?.price ?: 0.0) * usdToInr) / 31.1035

                _ratesState.value = RatesState(
                    isLoading = false,

                    goldPrice = goldPerGram24K,

                    gold22K = gold22K,

                    gold18K = gold18K,

                    silverPrice = silverPerGram
                )

                Log.d("FINAL_GOLD", goldPerGram24K.toString())

            } catch (e: Exception) {

                e.printStackTrace()

                _ratesState.value = RatesState(
                    isLoading = false
                )
            }
        }
    }
}
data class RatesState(

    val goldPrice: Double? = null,

    val gold22K: Double? = null,

    val gold18K: Double? = null,

    val silverPrice: Double? = null,

    val isLoading: Boolean = false,

    val error: String? = null
)