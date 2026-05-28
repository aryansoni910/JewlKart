package com.example.goldapp.Presentation.User.GetCustomDesign.ViewMOdel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.UseCase.getUserCustomDesignUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserCustomDesignViewModel(
    private val getUserCustomDesignUseCase: getUserCustomDesignUseCase
) : ViewModel() {

    private val _designState =
        MutableStateFlow(GetUserCustomDesignState())

    val designState =
        _designState.asStateFlow()

    init {

        getUserCustomDesign()

    }

    fun getUserCustomDesign() {

        viewModelScope.launch {

            _designState.value =
                _designState.value.copy(
                    loading = true,
                    error = ""
                )

            try {

                val response =
                    getUserCustomDesignUseCase.getUserCustomDesign()

                println("DESIGN RESPONSE = $response")

                _designState.value =
                    _designState.value.copy(
                        loading = false,
                        data = response
                    )

            } catch (e: Exception) {

                e.printStackTrace()

                _designState.value =
                    _designState.value.copy(
                        loading = false,
                        error = e.message ?: "Unknown Error"
                    )
            }
        }
    }
}

data class GetUserCustomDesignState(

    val loading: Boolean = false,

    val data: List<UserCustomDesign> = emptyList(),

    val error: String = ""
)