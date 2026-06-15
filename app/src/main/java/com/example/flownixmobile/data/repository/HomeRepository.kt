package com.example.flownixmobile.data.repository

import com.example.flownixmobile.data.model.AlertDto
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.model.WaterObjectDto
import com.example.flownixmobile.data.remote.ApiService

data class HomeData(
    val waterObjects: List<WaterObjectDto>,
    val pumps: List<PumpDto>,
    val alerts: List<AlertDto>
)

class HomeRepository(
    private val apiService: ApiService
) {
    suspend fun loadHomeData(): HomeData {
        return HomeData(
            waterObjects = apiService.getWaterObjects(),
            pumps = apiService.getPumps(),
            alerts = apiService.getAlerts()
        )
    }
}
