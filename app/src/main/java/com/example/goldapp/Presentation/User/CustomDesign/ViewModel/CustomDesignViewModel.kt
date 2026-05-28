package com.example.goldapp.Presentation.User.CustomDesign.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Repo.Repo
import com.example.goldapp.Domain.UseCase.UserCustomDesignUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CustomDesignViewModel(private val userCustomDesignUseCase: UserCustomDesignUseCase) :
    ViewModel() {
    private val _customDesignState = MutableStateFlow(CustomDesignState())
    val customDesignState = _customDesignState.asStateFlow()

    fun insertDesign(userCustomDesign: UserCustomDesign , context: Context) {
        viewModelScope.launch {
            _customDesignState.value = CustomDesignState(loading = true)

            try {
                userCustomDesignUseCase.insertDesign(userCustomDesign , context)
                _customDesignState.value = CustomDesignState(
                    success = "Design inserted successfully",
                    loading = false
                )
            } catch (e: Exception) {
                _customDesignState.value = CustomDesignState(error = e.message, loading = false)
            }
        }
    }
}

data class CustomDesignState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)
