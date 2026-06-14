package com.example.flownixmobile.data.remote

import com.example.flownixmobile.data.local.TokenDataStore
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthorizationInterceptor(
    private val tokenDataStore: TokenDataStore
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath

        if (path in publicPaths) {
            return chain.proceed(request)
        }

        val accessToken = runBlocking {
            tokenDataStore.accessToken.firstOrNull()
        }

        val authorizedRequest = if (accessToken.isNullOrBlank()) {
            request
        } else {
            request.newBuilder()
                .header("Authorization", "Bearer $accessToken")
                .build()
        }

        return chain.proceed(authorizedRequest)
    }

    private companion object {
        val publicPaths = setOf(
            "/",
            "/health",
            "/api/Auth/Login",
            "/api/Auth/Register",
            "/api/Auth/RefreshToken"
        )
    }
}
