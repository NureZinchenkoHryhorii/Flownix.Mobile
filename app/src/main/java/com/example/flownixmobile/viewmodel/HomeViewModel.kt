package com.example.flownixmobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.flownixmobile.data.model.AlertDto
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.model.WaterObjectDto
import com.example.flownixmobile.data.repository.HomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class HomeUiState(
    val isLoading: Boolean = true,
    val waterObjects: List<WaterObjectDto> = emptyList(),
    val pumps: List<PumpDto> = emptyList(),
    val alerts: List<AlertDto> = emptyList(),
    val errorMessage: String? = null
)

class HomeViewModel(
    private val homeRepository: HomeRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                homeRepository.loadHomeData()
            }.onSuccess { homeData ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        waterObjects = homeData.waterObjects,
                        pumps = homeData.pumps,
                        alerts = homeData.alerts,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.homeErrorMessage()
                    )
                }
            }
        }
    }

    private fun Throwable.homeErrorMessage(): String {
        return when (this) {
            is HttpException -> "Не вдалося завантажити дані з сервера"
            is IOException -> "Немає з'єднання з сервером. Перевірте інтернет"
            else -> "Не вдалося завантажити дані. Спробуйте ще раз"
        }
    }

    class Factory(
        private val homeRepository: HomeRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
                return HomeViewModel(homeRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
