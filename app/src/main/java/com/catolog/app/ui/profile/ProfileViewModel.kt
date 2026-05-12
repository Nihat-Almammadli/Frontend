package com.catolog.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.app.data.model.User
import com.catolog.app.data.repository.AuthRepository
import com.catolog.app.data.repository.ProfileRepository
import com.catolog.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepo: ProfileRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _profile = MutableLiveData<Resource<User>>()
    val profile: LiveData<Resource<User>> = _profile

    private val _updateState = MutableLiveData<Resource<User>>()
    val updateState: LiveData<Resource<User>> = _updateState

    private val _logoutState = MutableLiveData<Boolean>()
    val logoutState: LiveData<Boolean> = _logoutState

    fun loadMyProfile() {
        viewModelScope.launch {
            _profile.value = Resource.Loading
            _profile.value = profileRepo.getMyProfile()
        }
    }

    fun updateProfile(displayName: String, photo: MultipartBody.Part? = null) {
        viewModelScope.launch {
            _updateState.value = Resource.Loading
            _updateState.value = profileRepo.updateProfile(displayName, photo)
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepo.logout()
            _logoutState.value = true
        }
    }

    fun followUser(userId: Long) {
        viewModelScope.launch { profileRepo.followUser(userId) }
    }

    fun unfollowUser(userId: Long) {
        viewModelScope.launch { profileRepo.unfollowUser(userId) }
    }
}
