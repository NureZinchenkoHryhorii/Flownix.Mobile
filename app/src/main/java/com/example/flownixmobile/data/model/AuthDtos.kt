package com.example.flownixmobile.data.model

data class LoginDto(
    val email: String?,
    val password: String?
)

data class RegisterDto(
    val user: UserCreateDto?
)

data class RefreshTokenDto(
    val accessToken: String?,
    val refreshToken: String?
)

data class AuthResponseDto(
    val accessToken: String?,
    val refreshToken: String?,
    val expiresAt: String?,
    val user: UserInfoDto?
)

data class UserInfoDto(
    val id: String?,
    val role: Int
)

data class UserCreateDto(
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val phoneNumber: String?,
    val role: Int,
    val passwordHash: String?
)
