package com.Amir.onlineshop.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Amir.onlineshop.data.local.User
import com.Amir.onlineshop.repository.LoginRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: LoginRepository
) : ViewModel() {

    private val _stateLogin = MutableStateFlow<Boolean>(false)
    val stateLogin: StateFlow<Boolean> = _stateLogin

    private val _stateRegister = MutableStateFlow<Boolean>(false)
    val stateRegister: StateFlow<Boolean> = _stateRegister

    private val _loginMessage = MutableSharedFlow<String>()
    val loginMessage: SharedFlow<String> = _loginMessage

    val isLoggedIn = repository.isLoggedIn()
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun onLoginSuccess(){
        viewModelScope.launch {
            repository.setLoggedIn(true)
        }
    }

    suspend fun splashDelay() {
        delay(2000)
    }

    fun register(user: String, pass: String) {
        viewModelScope.launch {
            if (user.isNotBlank() && pass.isNotBlank())
                repository.setUserData(User(user, pass))
            _stateRegister.value = true
        }
    }

    fun login(user: String, pass: String) {
        viewModelScope.launch {
            _stateLogin.value = repository.userDataValidation(User(user, pass))
            _loginMessage.emit(
                if (_stateLogin.value) "خوش آمدید " else "اطلاعات وارد شده اشتباه است "
            )
        }
    }
}