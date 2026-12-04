package com.example.askly.data.viewmodel

import androidx.lifecycle.ViewModel
import com.example.askly.data.repository.AuthRepository

class AuthViewModel (
    private val repository: AuthRepository
) : ViewModel() {

    fun registration (
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.registrationFunc(name, email, password) { success, result ->
            onResult(success, result)
        }
    }

    fun login (
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.loginFunc(email, password) { success, result ->
            onResult(success, result)
        }
    }

    fun logout() {
        repository.logoutFunc()
    }

    fun isLogin(): Boolean {
        return repository.isLogin()
    }

    fun getLoginUser(): String? {
        return repository.getLoginUser()
    }

    fun getLoginUsername(): String? {
        return repository.getLoginUsername()
    }

    suspend fun ensureSession(): String? {
        return repository.ensureSignedIn()
    }

    fun googleLogin(
        idToken: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.googleLoginFunc(idToken) { success, result ->
            onResult(success, result)
        }
    }
}