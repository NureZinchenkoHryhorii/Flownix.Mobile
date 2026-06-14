package com.example.flownixmobile.data.model

data class SensorDto(
    val id: String?,
    val waterObjectId: String?,
    val type: Int,
    val minValue: Double,
    val maxValue: Double,
    val unit: String?,
    val isActive: Boolean
)

data class CreateSensorDto(
    val waterObjectId: String?,
    val type: Int,
    val minValue: Double,
    val maxValue: Double,
    val unit: String?,
    val isActive: Boolean
)

data class UpdateSensorDto(
    val type: Int,
    val minValue: Double?,
    val maxValue: Double?,
    val unit: String?,
    val isActive: Boolean?
)
