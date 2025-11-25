package com.example.app.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.app.data.models.Sleep
import com.example.app.presentation.viewmodel.SleepViewModel
import java.time.LocalDateTime

@Composable
fun SleepEditScreen(
    viewModel: SleepViewModel,
    sleepId: Int?,
    onNavigateBack: () -> Unit
) {
    var startTime by remember { mutableStateOf(LocalDateTime.now().minusHours(8)) }
    var endTime by remember { mutableStateOf(LocalDateTime.now()) }
    var quality by remember { mutableStateOf(3f) }
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (sleepId == null) "Добавить сон" else "Редактировать сон") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Время начала
            Text(
                text = "Время начала сна",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = startTime.toString(),
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Время конца
            Text(
                text = "Время конца сна",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = endTime.toString(),
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Качество сна
            Text(
                text = "Качество сна: ${quality.toInt()}/5",
                style = MaterialTheme.typography.bodyMedium
            )
            Slider(
                value = quality,
                onValueChange = { quality = it },
                valueRange = 1f..5f,
                steps = 3,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Заметки
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Заметки") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 4
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Кнопка сохранить
            Button(
                onClick = {
                    val sleep = Sleep(
                        id = sleepId ?: 0,
                        startTime = startTime,
                        endTime = endTime,
                        quality = quality.toInt(),
                        notes = notes
                    )
                    if (sleepId == null) {
                        viewModel.addSleep(sleep)
                    } else {
                        viewModel.updateSleep(sleep)
                    }
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (sleepId == null) "Добавить" else "Обновить")
            }
        }
    }
}
