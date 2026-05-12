package com.catolog.app.ui.mission

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.data.model.Mission
import com.catolog.data.model.MissionStatus
import com.catolog.data.repository.MissionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MissionViewModel @Inject constructor(
    private val repository: MissionRepository
) : ViewModel() {

    val missions: StateFlow<List<Mission>> = repository.getMissions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeMission: StateFlow<Mission?> = repository.getActiveMission()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _selectedFilter = MutableStateFlow<String?>(null)
    val selectedFilter: StateFlow<String?> = _selectedFilter.asStateFlow()

    val filteredMissions: StateFlow<List<Mission>> = combine(missions, _selectedFilter) { list, filter ->
        if (filter == null) list
        else list.filter { it.category.name == filter || it.status.name == filter }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setFilter(filter: String?) { _selectedFilter.value = filter }

    fun startMission(id: String) = viewModelScope.launch {
        repository.startMission(id)
    }

    fun getMissionById(id: String): Flow<Mission?> = repository.getMissionById(id)
}
