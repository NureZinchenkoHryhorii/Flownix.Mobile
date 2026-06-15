package com.example.flownixmobile.ui.screens.pumps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.viewmodel.PumpsUiState

@Composable
fun PumpsScreen(
    uiState: PumpsUiState,
    onBackClick: () -> Unit,
    onTurnOnClick: (PumpDto) -> Unit,
    onTurnOffClick: (PumpDto) -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Насоси",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            when {
                uiState.isLoading -> Text(
                    text = "Завантаження...",
                    style = MaterialTheme.typography.bodyLarge
                )

                uiState.errorMessage != null && uiState.pumps.isEmpty() -> Text(
                    text = uiState.errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )

                uiState.pumps.isEmpty() -> Text(
                    text = "Поки немає даних",
                    style = MaterialTheme.typography.bodyLarge
                )

                else -> {
                    uiState.errorMessage?.let { message ->
                        Text(
                            text = message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    uiState.pumps.forEach { pump ->
                        PumpCard(
                            pump = pump,
                            isActionLoading = uiState.actionPumpId == pump.id,
                            onTurnOnClick = { onTurnOnClick(pump) },
                            onTurnOffClick = { onTurnOffClick(pump) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedButton(onClick = onBackClick) {
                Text("Назад")
            }
        }
    }
}

@Composable
private fun PumpCard(
    pump: PumpDto,
    isActionLoading: Boolean,
    onTurnOnClick: () -> Unit,
    onTurnOffClick: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = pump.name ?: "Без назви",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Статус: ${pumpStatusLabel(pump.status)}",
                style = MaterialTheme.typography.bodyMedium
            )
            pump.lastUpdated?.let { lastUpdated ->
                Text(
                    text = "Останнє оновлення: $lastUpdated",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            when (pump.status) {
                0 -> Button(
                    onClick = onTurnOnClick,
                    enabled = !isActionLoading
                ) {
                    Text(if (isActionLoading) "Завантаження..." else "Увімкнути")
                }

                1 -> Button(
                    onClick = onTurnOffClick,
                    enabled = !isActionLoading
                ) {
                    Text(if (isActionLoading) "Завантаження..." else "Вимкнути")
                }
            }
        }
    }
}

private fun pumpStatusLabel(status: Int): String {
    return when (status) {
        0 -> "Вимкнено"
        1 -> "Увімкнено"
        2 -> "Помилка"
        else -> "Невідомий статус"
    }
}
