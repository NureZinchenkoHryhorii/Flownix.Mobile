package com.example.flownixmobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.flownixmobile.data.model.ProfileDto
import com.example.flownixmobile.data.repository.ProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class ProfileUiState(
    val isLoading: Boolean = true,
    val profile: ProfileDto? = null,
    val errorMessage: String? = null
)

class ProfileViewModel(
    private val profileRepository: ProfileRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                profileRepository.getMyProfile()
            }.onSuccess { profile ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        profile = profile,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.profileErrorMessage()
                    )
                }
            }
        }
    }

    private fun Throwable.profileErrorMessage(): String {
        return when (this) {
            is HttpException -> "Не вдалося завантажити профіль"
            is IOException -> "Немає з'єднання з сервером. Перевірте інтернет"
            else -> "Не вдалося завантажити профіль. Спробуйте ще раз"
        }
    }

    class Factory(
        private val profileRepository: ProfileRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
                return ProfileViewModel(profileRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
