package com.example.flownixmobile.data.model

data class AlertDto(
    val id: String?,
    val waterObjectId: String?,
    val sensorId: String?,
    val type: Int,
    val message: String?,
    val isRead: Boolean,
    val createdAt: String?,
    val waterObjectName: String?,
    val sensorType: String?,
    val sensorUnit: String?
)
