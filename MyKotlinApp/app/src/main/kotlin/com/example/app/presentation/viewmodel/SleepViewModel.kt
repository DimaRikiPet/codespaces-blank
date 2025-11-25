package com.example.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.models.Sleep
import com.example.app.domain.usecase.AddSleepUseCase
import com.example.app.domain.usecase.DeleteSleepUseCase
import com.example.app.domain.usecase.GetAllSleepUseCase
import com.example.app.domain.usecase.GetSleepByIdUseCase
import com.example.app.domain.usecase.UpdateSleepUseCase
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SleepViewModel(
    private val addSleepUseCase: AddSleepUseCase,
    private val updateSleepUseCase: UpdateSleepUseCase,
    private val deleteSleepUseCase: DeleteSleepUseCase,
    private val getAllSleepUseCase: GetAllSleepUseCase,
    private val getSleepByIdUseCase: GetSleepByIdUseCase
) : ViewModel() {

    val allSleep: StateFlow<List<Sleep>> = getAllSleepUseCase()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    fun addSleep(sleep: Sleep) {
        viewModelScope.launch {
            addSleepUseCase(sleep)
        }
    }

    fun updateSleep(sleep: Sleep) {
        viewModelScope.launch {
            updateSleepUseCase(sleep)
        }
    }

    fun deleteSleep(id: Int) {
        viewModelScope.launch {
            deleteSleepUseCase(id)
        }
    }

    suspend fun getSleepById(id: Int): Sleep? {
        return getSleepByIdUseCase(id)
    }
}
