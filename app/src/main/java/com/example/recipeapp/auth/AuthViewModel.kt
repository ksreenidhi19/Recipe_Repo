package com.example.recipeapp.auth

import androidx.lifecycle.ViewModel
import com.example.recipeapp.utils.Resource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class AuthViewModel(
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<Unit>>(Resource.Idle())
    val loginState: StateFlow<Resource<Unit>> = _loginState

    private val _registerState = MutableStateFlow<Resource<Unit>>(Resource.Idle())
    val registerState: StateFlow<Resource<Unit>> = _registerState

    private val _resetState = MutableStateFlow<Resource<Unit>>(Resource.Idle())
    val resetState: StateFlow<Resource<Unit>> = _resetState

    fun login(email: String, password: String) {
        _loginState.value = Resource.Loading()
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                _loginState.value = if (task.isSuccessful) {
                    Resource.Success(Unit)
                } else {
                    Resource.Error(task.exception?.message ?: "Login failed")
                }
            }
    }

    fun register(name: String, email: String, password: String) {
        _registerState.value = Resource.Loading()
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    updateUserProfile(name)
                    sendVerificationEmail()
                } else {
                    _registerState.value = Resource.Error(
                        task.exception?.message ?: "Registration failed"
                    )
                }
            }
    }

    fun sendPasswordReset(email: String) {
        _resetState.value = Resource.Loading()
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                _resetState.value = if (task.isSuccessful) {
                    Resource.Success(Unit)
                } else {
                    Resource.Error(task.exception?.message ?: "Reset failed")
                }
            }
    }

    private fun updateUserProfile(name: String) {
        auth.currentUser?.updateProfile(
            UserProfileChangeRequest.Builder()
                .setDisplayName(name)
                .build()
        )
    }

    private fun sendVerificationEmail() {
        auth.currentUser?.sendEmailVerification()
            ?.addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    _registerState.value = Resource.Error(
                        task.exception?.message ?: "Verification email failed"
                    )
                }
            }
    }
}