package com.zatswahm.quotify

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.zatswahm.quotify.data.repository.AppRepository
import com.zatswahm.quotify.ui.screens.onboarding.OnboardingViewModel
import com.zatswahm.quotify.ui.screens.saved.SavedQuotesViewModel
import com.zatswahm.quotify.ui.screens.selfnotes.SelfNotesViewModel
import com.zatswahm.quotify.ui.screens.splash.SplashViewModel
import com.zatswahm.quotify.ui.screens.quotes.QuotesViewModel

class AppViewModelFactory(
    private val repository: AppRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(SplashViewModel::class.java) ->
                SplashViewModel(repository)
            modelClass.isAssignableFrom(OnboardingViewModel::class.java) ->
                OnboardingViewModel(repository)
            modelClass.isAssignableFrom(QuotesViewModel::class.java) ->
                QuotesViewModel(repository)
            modelClass.isAssignableFrom(SavedQuotesViewModel::class.java) ->
                SavedQuotesViewModel(repository)
            modelClass.isAssignableFrom(SelfNotesViewModel::class.java) ->
                SelfNotesViewModel(repository)
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        } as T
    }
}

