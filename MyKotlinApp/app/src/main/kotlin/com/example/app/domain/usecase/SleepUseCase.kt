package com.example.app.domain.usecase

import com.example.app.data.models.Sleep
import com.example.app.data.repository.SleepRepository

class AddSleepUseCase(private val repository: SleepRepository) {
    suspend operator fun invoke(sleep: Sleep) {
        repository.insertSleep(sleep)
    }
}

class UpdateSleepUseCase(private val repository: SleepRepository) {
    suspend operator fun invoke(sleep: Sleep) {
        repository.updateSleep(sleep)
    }
}

class DeleteSleepUseCase(private val repository: SleepRepository) {
    suspend operator fun invoke(id: Int) {
        repository.deleteSleepById(id)
    }
}

class GetAllSleepUseCase(private val repository: SleepRepository) {
    operator fun invoke() = repository.allSleep
}

class GetSleepByIdUseCase(private val repository: SleepRepository) {
    suspend operator fun invoke(id: Int): Sleep? {
        return repository.getSleepById(id)
    }
}
