package com.example.flownixmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.flownixmobile.data.local.TokenDataStore
import com.example.flownixmobile.data.remote.NetworkModule
import com.example.flownixmobile.data.repository.AuthRepository
import com.example.flownixmobile.ui.navigation.AppNavigation
import com.example.flownixmobile.ui.theme.FlownixMobileTheme
import com.example.flownixmobile.viewmodel.LoginViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlownixMobileTheme {
                val loginViewModelFactory = remember {
                    val tokenDataStore = TokenDataStore(applicationContext)
                    val apiService = NetworkModule.createApiService(tokenDataStore)
                    val authRepository = AuthRepository(apiService, tokenDataStore)
                    LoginViewModel.Factory(authRepository)
                }
                AppNavigation(loginViewModelFactory = loginViewModelFactory)
            }
        }
    }
}

@Composable
fun FlownixPreview() {
    FlownixMobileTheme {}
}

@Preview(showBackground = true)
@Composable
fun FlownixPreviewPreview() {
    FlownixPreview()
}
