package com.example.flownixmobile.data.repository

import com.example.flownixmobile.data.local.TokenDataStore
import com.example.flownixmobile.data.model.AuthResponseDto
import com.example.flownixmobile.data.model.LoginDto
import com.example.flownixmobile.data.model.RefreshTokenDto
import com.example.flownixmobile.data.remote.ApiService

class AuthRepository(
    private val apiService: ApiService,
    private val tokenDataStore: TokenDataStore
) {
    suspend fun login(email: String, password: String): AuthResponseDto {
        val response = apiService.login(LoginDto(email = email, password = password))
        require(!response.accessToken.isNullOrBlank()) { "Access token is missing" }
        require(!response.refreshToken.isNullOrBlank()) { "Refresh token is missing" }
        tokenDataStore.saveTokens(response.accessToken, response.refreshToken)
        return response
    }

    suspend fun refreshToken(accessToken: String?, refreshToken: String?): AuthResponseDto {
        val response = apiService.refreshToken(
            RefreshTokenDto(
                accessToken = accessToken,
                refreshToken = refreshToken
            )
        )
        tokenDataStore.saveTokens(response.accessToken, response.refreshToken)
        return response
    }

    suspend fun logout() {
        tokenDataStore.clearTokens()
    }
}
