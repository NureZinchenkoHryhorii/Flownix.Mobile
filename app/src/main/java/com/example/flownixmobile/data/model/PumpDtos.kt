package com.example.flownixmobile.data.model

data class PumpDto(
    val id: String?,
    val waterObjectId: String?,
    val name: String?,
    val status: Int,
    val lastUpdated: String?
)

data class CreatePumpDto(
    val waterObjectId: String?,
    val name: String?
)

data class UpdatePumpDto(
    val name: String?,
    val waterObjectId: String?,
    val status: Int
)
