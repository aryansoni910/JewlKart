package com.example.goldapp.Presentation.User.UserProfile.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.UseCase.GetUserBYdata
import com.example.goldapp.Domain.UseCase.LogoutUseCase
import com.example.goldapp.Domain.UseCase.UpdateUserdataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetUserDataViewModel(
    private val getUserBYdata: GetUserBYdata, private val logoutUseCase: LogoutUseCase,
    private val updateUserdataUseCase: UpdateUserdataUseCase
) : ViewModel() {
    private val _userdataState = MutableStateFlow(GetUserdataState())
    val userdataState = _userdataState.asStateFlow()

    private val _updateuserstate = MutableStateFlow(UpdateUserState())
    val updateuserstate = _updateuserstate.asStateFlow()


    fun getuserdata() {
        viewModelScope.launch {
            _userdataState.value = GetUserdataState(loading = true)
            try {
                val result = getUserBYdata.getUserbydata()
                _userdataState.value = GetUserdataState(
                    loading = false,
                    success = result
                )
            } catch (e: Exception) {
                _userdataState.value = GetUserdataState(
                    loading = false,
                    error = e.message
                )
            }
        }
    }

    fun updateuser(userinfo: Userinfo){
        viewModelScope.launch {
            _updateuserstate.value = UpdateUserState(loading = true)
           try {
               val result = updateUserdataUseCase.updateuser(userinfo)
               _updateuserstate.value = UpdateUserState(
                   loading = false,
                   success = result.toString()
               )
           }
           catch (e:Exception){
               _updateuserstate.value = UpdateUserState(
                   loading = false,
                   error = e.message
               )
           }
           }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase.logout()
        }
    }


}

data class GetUserdataState(
    val loading: Boolean = false,
    val success: Userinfo? = null,
    val error: String? = null
)

data class UpdateUserState(
    val loading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)