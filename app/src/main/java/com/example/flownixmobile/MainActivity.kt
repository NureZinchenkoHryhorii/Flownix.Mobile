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
import com.example.flownixmobile.data.repository.HomeRepository
import com.example.flownixmobile.data.repository.PumpRepository
import com.example.flownixmobile.ui.navigation.AppNavigation
import com.example.flownixmobile.ui.theme.FlownixMobileTheme
import com.example.flownixmobile.viewmodel.HomeViewModel
import com.example.flownixmobile.viewmodel.LoginViewModel
import com.example.flownixmobile.viewmodel.PumpsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlownixMobileTheme {
                val dependencies = remember {
                    val tokenDataStore = TokenDataStore(applicationContext)
                    val apiService = NetworkModule.createApiService(tokenDataStore)
                    val loginViewModelFactory = LoginViewModel.Factory(
                        AuthRepository(apiService, tokenDataStore)
                    )
                    val homeViewModelFactory = HomeViewModel.Factory(
                        HomeRepository(apiService)
                    )
                    val pumpsViewModelFactory = PumpsViewModel.Factory(
                        PumpRepository(apiService)
                    )
                    Triple(loginViewModelFactory, homeViewModelFactory, pumpsViewModelFactory)
                }
                AppNavigation(
                    loginViewModelFactory = dependencies.first,
                    homeViewModelFactory = dependencies.second,
                    pumpsViewModelFactory = dependencies.third
                )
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
