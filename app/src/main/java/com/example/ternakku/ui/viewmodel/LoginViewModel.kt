package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val token: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _state.value = LoginState.Error("Email dan password wajib diisi")
            return
        }
        _state.value = LoginState.Loading
        viewModelScope.launch {
            repository.login(email.trim(), password)
                .onSuccess {
                    val token = it.token
                    if (token.isNullOrBlank()) {
                        _state.value = LoginState.Error("Token tidak ditemukan dari server")
                    } else {
                        _state.value = LoginState.Success(token)
                    }
                }
                .onFailure { _state.value = LoginState.Error(it.message ?: "Login gagal") }
        }
    }

    fun resetState() { _state.value = LoginState.Idle }
}

class LoginViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = LoginViewModel(repository) as T
}