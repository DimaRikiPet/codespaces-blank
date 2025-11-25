package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.app.data.repository.SleepRepository
import com.example.app.domain.usecase.AddSleepUseCase
import com.example.app.domain.usecase.DeleteSleepUseCase
import com.example.app.domain.usecase.GetAllSleepUseCase
import com.example.app.domain.usecase.GetSleepByIdUseCase
import com.example.app.domain.usecase.UpdateSleepUseCase
import com.example.app.presentation.navigation.AppNavigation
import com.example.app.presentation.theme.MyKotlinAppTheme
import com.example.app.presentation.viewmodel.SleepViewModel
import com.example.app.presentation.viewmodel.SleepViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyKotlinAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Инициализация зависимостей
                    val app = application as SleepTrackerApp
                    val database = app.database
                    val sleepDao = database.sleepDao()
                    val repository = SleepRepository(sleepDao)

                    // Создание use cases
                    val addSleepUseCase = AddSleepUseCase(repository)
                    val updateSleepUseCase = UpdateSleepUseCase(repository)
                    val deleteSleepUseCase = DeleteSleepUseCase(repository)
                    val getAllSleepUseCase = GetAllSleepUseCase(repository)
                    val getSleepByIdUseCase = GetSleepByIdUseCase(repository)

                    // Создание ViewModel
                    val viewModel = ViewModelProvider(
                        this,
                        SleepViewModelFactory(
                            addSleepUseCase,
                            updateSleepUseCase,
                            deleteSleepUseCase,
                            getAllSleepUseCase,
                            getSleepByIdUseCase
                        )
                    ).get(SleepViewModel::class.java)

                    // Навигация
                    val navController = rememberNavController()
                    AppNavigation(navController, viewModel)
                }
            }
        }
    }
}
