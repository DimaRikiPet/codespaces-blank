package com.example.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.app.domain.usecase.AddSleepUseCase
import com.example.app.domain.usecase.DeleteSleepUseCase
import com.example.app.domain.usecase.GetAllSleepUseCase
import com.example.app.domain.usecase.GetSleepByIdUseCase
import com.example.app.domain.usecase.UpdateSleepUseCase

class SleepViewModelFactory(
    private val addSleepUseCase: AddSleepUseCase,
    private val updateSleepUseCase: UpdateSleepUseCase,
    private val deleteSleepUseCase: DeleteSleepUseCase,
    private val getAllSleepUseCase: GetAllSleepUseCase,
    private val getSleepByIdUseCase: GetSleepByIdUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SleepViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SleepViewModel(
                addSleepUseCase,
                updateSleepUseCase,
                deleteSleepUseCase,
                getAllSleepUseCase,
                getSleepByIdUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
