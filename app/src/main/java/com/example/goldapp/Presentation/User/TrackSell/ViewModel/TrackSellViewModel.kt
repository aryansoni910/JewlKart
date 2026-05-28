package com.example.goldapp.Presentation.User.TrackSell.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.UseCase.trackSellGoldUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackSellViewModel(private val trackSellGoldUseCase: trackSellGoldUseCase): ViewModel() {

    private val _tracksell = MutableStateFlow(TrackSellState())
    val tracksell = _tracksell.asStateFlow()

    fun tracksell(){
        viewModelScope.launch {
            _tracksell.value = _tracksell.value.copy(loading = true)
            try {
                val sellList = trackSellGoldUseCase.getUserSellGold()
                _tracksell.value = _tracksell.value.copy(loading = false, data = sellList)
            } catch (e: Exception) {
                _tracksell.value = _tracksell.value.copy(loading = false, error = e.message)
            }
        }
    }
}
data class TrackSellState(

    val loading: Boolean = false,

    val data: List<SellModel> = emptyList(),

    val error: String? = null
)