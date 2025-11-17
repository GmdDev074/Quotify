package com.zatswahm.quotify.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zatswahm.quotify.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SplashUiState(
    val isReady: Boolean = false,
    val showOnboarding: Boolean = true
)

class SplashViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.onboardingFlow()
                .collect { completed ->
                    _uiState.value = SplashUiState(
                        isReady = true,
                        showOnboarding = !completed
                    )
                }
        }
    }
}

