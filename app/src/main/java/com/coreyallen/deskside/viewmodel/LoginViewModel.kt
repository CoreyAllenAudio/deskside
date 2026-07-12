package com.coreyallen.deskside.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _username = MutableStateFlow(savedStateHandle["username"] ?: "")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _password = MutableStateFlow(savedStateHandle["password"] ?: "")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _errorText = MutableStateFlow<String?>(null)
    val errorText: StateFlow<String?> = _errorText.asStateFlow()

    fun setUsername(value: String) {
        _username.value = value
        savedStateHandle["username"] = value
    }

    fun setPassword(value: String) {
        _password.value = value
        savedStateHandle["password"] = value
    }

    fun login(onSuccess: () -> Unit) {
        val user = username.value.trim()
        val pass = password.value

        if (user.isBlank() || pass.isBlank()) {
            _errorText.value = "Username and password are required."
            return
        }
        onSuccess()
    }
}