package com.example.app.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.app.data.models.Sleep
import com.example.app.presentation.viewmodel.SleepViewModel
import java.time.Instant
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SleepEditScreen(
    viewModel: SleepViewModel,
    sleepId: Int?,
    onNavigateBack: () -> Unit
) {
    var startTime by remember { mutableStateOf(java.time.LocalDateTime.now().minusHours(8)) }
    var endTime by remember { mutableStateOf(java.time.LocalDateTime.now()) }
    var quality by remember { mutableStateOf(3f) }
    var notes by remember { mutableStateOf("") }

    // Load existing sleep data if editing
    LaunchedEffect(sleepId) {
        if (sleepId != null) {
            val sleep = viewModel.getSleepById(sleepId)
            if (sleep != null) {
                startTime = sleep.startTime
                endTime = sleep.endTime
                quality = sleep.quality.toFloat()
                notes = sleep.notes
            }
        }
    }

    val showStartDatePicker = remember { mutableStateOf(false) }
    val showStartTimePicker = remember { mutableStateOf(false) }
    val showEndDatePicker = remember { mutableStateOf(false) }
    val showEndTimePicker = remember { mutableStateOf(false) }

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
            val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")

            Text("Время начала сна", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                Button(onClick = { showStartDatePicker.value = true }) {
                    Text(startTime.toLocalDate().toString())
                }
                Button(onClick = { showStartTimePicker.value = true }) {
                    Text(startTime.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text("Время конца сна", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                Button(onClick = { showEndDatePicker.value = true }) {
                    Text(endTime.toLocalDate().toString())
                }
                Button(onClick = { showEndTimePicker.value = true }) {
                    Text(endTime.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text("Качество сна: ${quality.toInt()}/5", style = MaterialTheme.typography.bodyLarge)
            Slider(value = quality, onValueChange = { quality = it }, valueRange = 1f..5f, steps = 3)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Заметки") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(24.dp))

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

    if (showStartDatePicker.value) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = startTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis <= Instant.now().toEpochMilli()
                }
            }
        )
        DatePickerDialog(
            onDismissRequest = { showStartDatePicker.value = false },
            confirmButton = {
                Button(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val localDate = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate()
                        startTime = java.time.LocalDateTime.of(localDate, startTime.toLocalTime())
                    }
                    showStartDatePicker.value = false
                }) { Text("OK") }
            }
        ) {
            DatePicker(
                state = datePickerState
            )
        }
    }

    if (showStartTimePicker.value) {
        TimePickerDialog(show = showStartTimePicker, onTimeSelected = { time -> startTime = java.time.LocalDateTime.of(startTime.toLocalDate(), time) })
    }

    if (showEndDatePicker.value) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = endTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    // Check if the selected date is after the start time
                    return utcTimeMillis >= startTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                }
            }
        )
        DatePickerDialog(
            onDismissRequest = { showEndDatePicker.value = false },
            confirmButton = {
                Button(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val localDate = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate()
                        endTime = java.time.LocalDateTime.of(localDate, endTime.toLocalTime())
                    }
                    showEndDatePicker.value = false
                }) { Text("OK") }
            }
        ) {
            DatePicker(
                state = datePickerState
            )
        }
    }

    if (showEndTimePicker.value) {
        TimePickerDialog(show = showEndTimePicker, onTimeSelected = { time -> endTime = java.time.LocalDateTime.of(endTime.toLocalDate(), time) })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerDialog(show: MutableState<Boolean>, onTimeSelected: (LocalTime) -> Unit) {
    val time = LocalTime.now()
    val timePickerState = rememberTimePickerState(initialHour = time.hour, initialMinute = time.minute)

    if (show.value) {
        AlertDialog(
            onDismissRequest = { show.value = false },
            title = { Text(text = "Select Time") },
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                Button(onClick = {
                    onTimeSelected(LocalTime.of(timePickerState.hour, timePickerState.minute))
                    show.value = false
                }) {
                    Text("OK")
                }
            }
        )
    }
}
