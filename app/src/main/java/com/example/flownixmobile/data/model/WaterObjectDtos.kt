package com.example.flownixmobile.data.model

data class WaterObjectDto(
    val id: String?,
    val name: String?,
    val type: Int,
    val location: String?,
    val maxVolume: Double,
    val currentVolume: Double,
    val isActive: Boolean
)

data class CreateWaterObjectDto(
    val name: String?,
    val type: Int,
    val location: String?,
    val maxVolume: Double,
    val currentVolume: Double,
    val isActive: Boolean
)

data class UpdateWaterObjectDto(
    val name: String?,
    val type: Int,
    val location: String?,
    val maxVolume: Double?,
    val currentVolume: Double?,
    val isActive: Boolean?
)
