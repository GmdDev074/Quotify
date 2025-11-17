package com.zatswahm.quotify.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zatswahm.quotify.data.repository.AppRepository
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val repository: AppRepository
) : ViewModel() {

    fun markCompleted() {
        viewModelScope.launch {
            repository.completeOnboarding()
        }
    }
}

