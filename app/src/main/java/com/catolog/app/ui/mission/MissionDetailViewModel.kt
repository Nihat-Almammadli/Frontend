package com.catolog.app.ui.mission

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.data.model.Mission
import com.catolog.data.repository.MissionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class MissionDetailViewModel @Inject constructor(
    private val repository: MissionRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val missionId: String = checkNotNull(savedStateHandle["missionId"])

    val mission: StateFlow<Mission?> = repository.getMissionById(missionId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Timer: 30 minutes = 1800 seconds
    private val _timerSeconds = MutableStateFlow(1800)
    val timerSeconds: StateFlow<Int> = _timerSeconds.asStateFlow()

    private val _timerRunning = MutableStateFlow(false)
    val timerRunning: StateFlow<Boolean> = _timerRunning.asStateFlow()

    val timerExpired: StateFlow<Boolean> = _timerSeconds.map { it <= 0 }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val timerDisplay: StateFlow<String> = _timerSeconds.map { seconds ->
        val m = seconds / 60
        val s = seconds % 60
        "%02d:%02d".format(m, s)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "30:00")

    val timerProgress: StateFlow<Float> = _timerSeconds.map { it / 1800f }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1f)

    private var timerJob: Job? = null

    fun startTimer() {
        if (_timerRunning.value) return
        _timerRunning.value = true
        timerJob = viewModelScope.launch {
            while (_timerSeconds.value > 0 && isActive) {
                delay(1000)
                _timerSeconds.value--
            }
            _timerRunning.value = false
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        _timerRunning.value = false
    }

    fun completeStep(stepIndex: Int) = viewModelScope.launch {
        repository.completeMissionStep(missionId, stepIndex)
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
