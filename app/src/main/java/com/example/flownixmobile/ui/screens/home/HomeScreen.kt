package com.example.flownixmobile.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flownixmobile.data.model.AlertDto
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.model.WaterObjectDto
import com.example.flownixmobile.viewmodel.HomeUiState

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onPumpsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Головна",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            when {
                uiState.isLoading -> Text(
                    text = "Завантаження...",
                    style = MaterialTheme.typography.bodyLarge
                )

                uiState.errorMessage != null -> Text(
                    text = uiState.errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )

                else -> {
                    WaterObjectsSection(waterObjects = uiState.waterObjects)
                    Spacer(modifier = Modifier.height(16.dp))
                    PumpsSection(pumps = uiState.pumps)
                    Spacer(modifier = Modifier.height(16.dp))
                    AlertsSection(alerts = uiState.alerts)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onPumpsClick) {
                Text("Насоси")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onProfileClick) {
                Text("Профіль")
            }
        }
    }
}

@Composable
private fun WaterObjectsSection(waterObjects: List<WaterObjectDto>) {
    HomeSection(title = "Водні обʼєкти") {
        if (waterObjects.isEmpty()) {
            EmptyText()
        } else {
            waterObjects.forEach { waterObject ->
                WaterObjectCard(waterObject = waterObject)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun WaterObjectCard(waterObject: WaterObjectDto) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = waterObject.name ?: "Без назви",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = waterObjectTypeLabel(waterObject.type),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = waterObject.location ?: "Локацію не вказано",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "${waterObject.currentVolume} / ${waterObject.maxVolume}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = if (waterObject.isActive) "Активний" else "Неактивний",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun PumpsSection(pumps: List<PumpDto>) {
    HomeSection(title = "Насоси") {
        if (pumps.isEmpty()) {
            EmptyText()
        } else {
            pumps.forEach { pump ->
                PumpCard(pump = pump)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun PumpCard(pump: PumpDto) {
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
        }
    }
}

@Composable
private fun AlertsSection(alerts: List<AlertDto>) {
    HomeSection(title = "Сповіщення") {
        if (alerts.isEmpty()) {
            EmptyText()
        } else {
            alerts.forEach { alert ->
                AlertCard(alert = alert)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun AlertCard(alert: AlertDto) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = alert.message ?: alertTypeLabel(alert.type),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            alert.waterObjectName?.let { waterObjectName ->
                Text(
                    text = waterObjectName,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if (!alert.sensorType.isNullOrBlank() || !alert.sensorUnit.isNullOrBlank()) {
                Text(
                    text = listOfNotNull(alert.sensorType, alert.sensorUnit).joinToString(" "),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            alert.createdAt?.let { createdAt ->
                Text(
                    text = createdAt,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Text(
                text = if (alert.isRead) "Прочитане" else "Непрочитане",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun HomeSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        content()
    }
}

@Composable
private fun EmptyText() {
    Text(
        text = "Поки немає даних",
        style = MaterialTheme.typography.bodyMedium
    )
}

private fun waterObjectTypeLabel(type: Int): String {
    return when (type) {
        0 -> "Басейн"
        1 -> "Фонтан"
        else -> "Невідомий тип"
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

private fun alertTypeLabel(type: Int): String {
    return when (type) {
        0 -> "Попередження"
        1 -> "Критичне сповіщення"
        else -> "Сповіщення"
    }
}
