package com.catolog.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.app.data.repository.AuthRepository
import com.catolog.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _authState = MutableLiveData<Resource<Unit>>()
    val authState: LiveData<Resource<Unit>> = _authState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = Resource.Loading
            _authState.value = repo.login(email, password)
        }
    }

    fun register(email: String, username: String, password: String, role: String) {
        viewModelScope.launch {
            _authState.value = Resource.Loading
            _authState.value = repo.register(email, username, password, role)
        }
    }

    fun isLoggedIn() = repo.isLoggedIn()
}
