package com.example.flownixmobile.data.repository

import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.remote.ApiService
import retrofit2.HttpException

class PumpRepository(
    private val apiService: ApiService
) {
    suspend fun getPumps(): List<PumpDto> {
        return apiService.getPumps()
    }

    suspend fun turnPumpOn(id: String) {
        val response = apiService.turnPumpOn(id)
        if (!response.isSuccessful) {
            throw HttpException(response)
        }
    }

    suspend fun turnPumpOff(id: String) {
        val response = apiService.turnPumpOff(id)
        if (!response.isSuccessful) {
            throw HttpException(response)
        }
    }
}
