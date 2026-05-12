package com.catolog.app.ui.leaderboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.app.data.model.LeaderboardEntry
import com.catolog.app.data.repository.LeaderboardRepository
import com.catolog.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    private val repo: LeaderboardRepository
) : ViewModel() {

    private val _monthly = MutableLiveData<Resource<List<LeaderboardEntry>>>()
    val monthly: LiveData<Resource<List<LeaderboardEntry>>> = _monthly

    private val _allTime = MutableLiveData<Resource<List<LeaderboardEntry>>>()
    val allTime: LiveData<Resource<List<LeaderboardEntry>>> = _allTime

    fun loadMonthly() {
        viewModelScope.launch {
            _monthly.value = Resource.Loading
            _monthly.value = repo.getMonthlyLeaderboard()
        }
    }

    fun loadAllTime() {
        viewModelScope.launch {
            _allTime.value = Resource.Loading
            _allTime.value = repo.getAllTimeLeaderboard()
        }
    }
}
