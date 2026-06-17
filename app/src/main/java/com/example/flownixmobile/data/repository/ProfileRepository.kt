package com.example.flownixmobile.data.repository

import com.example.flownixmobile.data.model.ProfileDto
import com.example.flownixmobile.data.remote.ApiService

class ProfileRepository(
    private val apiService: ApiService
) {
    suspend fun getMyProfile(): ProfileDto {
        return apiService.getMyProfile()
    }
}
