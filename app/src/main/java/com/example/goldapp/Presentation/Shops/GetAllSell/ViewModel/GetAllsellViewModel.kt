package com.example.goldapp.Presentation.Shops.GetAllSell.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.UseCase.GetAllSellUseCase
import com.example.goldapp.Domain.UseCase.updategetallsellUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetAllsellViewModel(
    private val getAllSellUseCase: GetAllSellUseCase,
    private val updategetallsellUsecase: updategetallsellUsecase
) : ViewModel() {

    private val _getsellstate = MutableStateFlow(GellSellState())
    val getsellstate = _getsellstate.asStateFlow()

    init {
        getsell()
    }
    fun getsell() {
        viewModelScope.launch {
            _getsellstate.value = _getsellstate.value.copy(isLoading = true)
            try {
                val response = getAllSellUseCase.getAllSell()
                _getsellstate.value = _getsellstate.value.copy(sellList = response, isLoading = false)
            } catch (e: Exception) {
                _getsellstate.value = _getsellstate.value.copy(error = e.message.toString())
            }
        }
    }
    fun updateSellStatus(
        sellId: String,
        status: String
    ) {

        viewModelScope.launch {

            try {

                updategetallsellUsecase.updatesellStatus(
                    sellId = sellId,
                    status = status
                )

                val updatedList =
                    _getsellstate.value.sellList.map {

                        if (it.id == sellId) {

                            it.copy(status = status)

                        } else {

                            it
                        }
                    }

                _getsellstate.value =
                    _getsellstate.value.copy(
                        sellList = updatedList
                    )

            } catch (e: Exception) {

                _getsellstate.value =
                    _getsellstate.value.copy(
                        error = e.message.toString()
                    )
            }
        }
    }
}

data class GellSellState(
    val isLoading: Boolean = false,
    val sellList: List<SellModel> = emptyList(),
    val error: String = ""
)