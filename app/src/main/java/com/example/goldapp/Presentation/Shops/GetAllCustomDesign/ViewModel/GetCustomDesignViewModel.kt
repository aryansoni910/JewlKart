package com.example.goldapp.Presentation.Shops.GetAllCustomDesign.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.UseCase.GetAllCustomDesign
import com.example.goldapp.Domain.UseCase.GetAllSellUseCase
import com.example.goldapp.Domain.UseCase.UpdateGetAllCustomDesign
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetCustomDesignViewModel(
    private val getAllCustomDesignUseCase: GetAllCustomDesign,
    private val updateGetAllCustomDesignUseCase: UpdateGetAllCustomDesign
) : ViewModel() {

    private val _getcustomstate = MutableStateFlow(GetCustomDesignState())
    val getcustomstate = _getcustomstate.asStateFlow()

    init {
        getcustom()
    }
    fun getcustom() {
        viewModelScope.launch {
            _getcustomstate.value = _getcustomstate.value.copy(isLoading = true)
            try {
                val response = getAllCustomDesignUseCase.getAllCustomDesign()
                _getcustomstate.value = _getcustomstate.value.copy(custom = response, isLoading = false)
            } catch (e: Exception) {
                _getcustomstate.value = _getcustomstate.value.copy(error = e.message.toString())
            }
        }
    }
    fun updateStatus(
        designId: String,
        status: String
    ) {

        viewModelScope.launch {

            try {

                updateGetAllCustomDesignUseCase
                    .updateCustomDesignStatus(
                        designId = designId,
                        status = status
                    )

                val updatedList =
                    _getcustomstate.value.custom.map {

                        if (it.id == designId) {

                            it.copy(status = status)

                        } else {

                            it
                        }
                    }

                _getcustomstate.value =
                    _getcustomstate.value.copy(
                        custom = updatedList
                    )

            } catch (e: Exception) {

                _getcustomstate.value =
                    _getcustomstate.value.copy(
                        error = e.message.toString()
                    )
            }
        }
    }

}

data class GetCustomDesignState(
    val isLoading: Boolean = false,
    val custom: List<UserCustomDesign> = emptyList(),
    val error: String = ""
)