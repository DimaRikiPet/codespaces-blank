package com.example.app.presentation.screen
import com.example.app.data.models.Sleep
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.error
import androidx.compose.ui.unit.dp
import kotlin.text.format
import java.time.format.DateTimeFormatter // Add this import at the top of the file
import androidx.compose.material.icons.Icons // Add this
import androidx.compose.material.icons.filled.Delete // Add this

@Composable
fun SleepListItem(
    sleep: Sleep,
    onItemClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onItemClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                // Use the existing formatter pattern
                val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm")

                // FIX: Format the LocalDateTime directly. 
                // Do not use Instant.ofEpochMilli() if the property is already LocalDateTime.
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
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}