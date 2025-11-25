package com.example.app.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.app.data.models.Sleep
import com.example.app.presentation.viewmodel.SleepViewModel
import java.time.format.DateTimeFormatter

@Composable
fun SleepListScreen(
    viewModel: SleepViewModel,
    onAddClick: () -> Unit,
    onItemClick: (Int) -> Unit
) {
    val allSleep = viewModel.allSleep.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Мой сон") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Filled.Add, contentDescription = "Добавить сон")
            }
        }
    ) { paddingValues ->
        if (allSleep.value.isEmpty()) {
            EmptyState(modifier = Modifier.padding(paddingValues))
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(allSleep.value) { sleep ->
                    SleepListItem(
                        sleep = sleep,
                        onItemClick = { onItemClick(sleep.id) },
                        onDeleteClick = { viewModel.deleteSleep(sleep.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun SleepListItem(
    sleep: Sleep,
    onItemClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
                Text(
                    text = "Начало: ${sleep.startTime.format(formatter)}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Конец: ${sleep.endTime.format(formatter)}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Качество: ${sleep.quality}/5",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onDeleteClick) {
                Icon(Icons.Filled.Delete, contentDescription = "Удалить")
            }
        }
    }
}

@Composable
fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Нет данных о сне",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Нажмите кнопку '+' чтобы добавить новый период сна",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
