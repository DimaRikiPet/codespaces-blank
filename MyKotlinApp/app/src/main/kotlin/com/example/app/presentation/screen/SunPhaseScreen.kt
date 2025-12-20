package com.example.app.presentation.screen

import android.Manifest
import android.annotation.SuppressLint
import android.location.Location
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import java.time.LocalTime

@Composable
fun SunPhaseScreen() {
    val context = LocalContext.current
    var location by remember { mutableStateOf<Location?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var sunPhase by remember { mutableStateOf("Нажмите кнопку, чтобы получить данные") }

    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        ) {
            getLocation(fusedLocationClient, { loc ->
                location = loc
                sunPhase = calculateSunPhase(loc)
            }, { err ->
                errorMessage = err
            })
        } else {
            errorMessage = "Permission denied"
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(16.dp)) {
            Text(text = "Фаза дня (по GPS)", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))
            
            if (errorMessage != null) {
                Text(text = errorMessage!!, color = MaterialTheme.colorScheme.error)
            }
            
            Text(text = sunPhase, style = MaterialTheme.typography.bodyLarge)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = {
                requestPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }) {
                Text("Обновить данные")
            }
        }
    }
}

@SuppressLint("MissingPermission")
fun getLocation(
    fusedLocationClient: com.google.android.gms.location.FusedLocationProviderClient,
    onSuccess: (Location) -> Unit,
    onError: (String) -> Unit
) {
    fusedLocationClient.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, null)
        .addOnSuccessListener { location: Location? ->
            if (location != null) {
                onSuccess(location)
            } else {
                onError("Не удалось определить местоположение")
            }
        }
        .addOnFailureListener {
            onError(it.localizedMessage ?: "Unknown error")
        }
}

fun calculateSunPhase(location: Location): String {
    // Упрощенная логика фазы дня
    // В реальном приложении можно использовать библиотеку для расчета восхода/заката
    val hour = LocalTime.now().hour
    return when (hour) {
        in 6..11 -> "Утро"
        in 12..17 -> "День"
        in 18..22 -> "Вечер"
        else -> "Ночь"
    }
}

@Composable
fun rememberLauncherForActivityResult(
    contract: androidx.activity.result.contract.ActivityResultContract<Array<String>, Map<String, Boolean>>,
    onResult: (Map<String, Boolean>) -> Unit
): androidx.activity.result.ActivityResultLauncher<Array<String>> {
    return androidx.activity.compose.rememberLauncherForActivityResult(contract, onResult)
}
