package com.example.flownixmobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.flownixmobile.data.model.PumpDto
import com.example.flownixmobile.data.repository.PumpRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class PumpsUiState(
    val isLoading: Boolean = true,
    val pumps: List<PumpDto> = emptyList(),
    val errorMessage: String? = null,
    val actionPumpId: String? = null
)

class PumpsViewModel(
    private val pumpRepository: PumpRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(PumpsUiState())
    val uiState: StateFlow<PumpsUiState> = _uiState.asStateFlow()

    init {
        loadPumps()
    }

    fun loadPumps() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                pumpRepository.getPumps()
            }.onSuccess { pumps ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        pumps = pumps,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.loadErrorMessage()
                    )
                }
            }
        }
    }

    fun turnPumpOn(pump: PumpDto) {
        val pumpId = pump.id
        if (pumpId.isNullOrBlank()) {
            _uiState.update { it.copy(errorMessage = "Не вдалося знайти насос") }
            return
        }

        runPumpAction(pumpId) {
            pumpRepository.turnPumpOn(pumpId)
        }
    }

    fun turnPumpOff(pump: PumpDto) {
        val pumpId = pump.id
        if (pumpId.isNullOrBlank()) {
            _uiState.update { it.copy(errorMessage = "Не вдалося знайти насос") }
            return
        }

        runPumpAction(pumpId) {
            pumpRepository.turnPumpOff(pumpId)
        }
    }

    private fun runPumpAction(
        pumpId: String,
        action: suspend () -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(actionPumpId = pumpId, errorMessage = null) }
            runCatching {
                action()
                pumpRepository.getPumps()
            }.onSuccess { pumps ->
                _uiState.update {
                    it.copy(
                        pumps = pumps,
                        actionPumpId = null,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        actionPumpId = null,
                        errorMessage = throwable.actionErrorMessage()
                    )
                }
            }
        }
    }

    private fun Throwable.loadErrorMessage(): String {
        return when (this) {
            is HttpException -> "Не вдалося завантажити насоси"
            is IOException -> "Немає з'єднання з сервером. Перевірте інтернет"
            else -> "Не вдалося завантажити насоси. Спробуйте ще раз"
        }
    }

    private fun Throwable.actionErrorMessage(): String {
        return when (this) {
            is HttpException -> "Не вдалося змінити стан насоса"
            is IOException -> "Немає з'єднання з сервером. Перевірте інтернет"
            else -> "Не вдалося змінити стан насоса. Спробуйте ще раз"
        }
    }

    class Factory(
        private val pumpRepository: PumpRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PumpsViewModel::class.java)) {
                return PumpsViewModel(pumpRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
