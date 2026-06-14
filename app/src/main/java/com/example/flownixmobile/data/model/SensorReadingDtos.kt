package com.example.flownixmobile.data.model

data class SensorReadingDto(
    val id: String?,
    val sensorId: String?,
    val value: Double,
    val recordedAt: String?
)

data class CreateSensorReadingDto(
    val sensorId: String?,
    val value: Double
)
