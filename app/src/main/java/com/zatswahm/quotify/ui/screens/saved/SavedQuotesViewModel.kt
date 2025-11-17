package com.zatswahm.quotify.ui.screens.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zatswahm.quotify.data.repository.AppRepository
import com.zatswahm.quotify.model.Quote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class SavedQuotesUiState(
    val quotes: List<Quote> = emptyList()
)

class SavedQuotesViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SavedQuotesUiState())
    val uiState: StateFlow<SavedQuotesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.savedQuotesFlow().collectLatest { quotes ->
                _uiState.value = SavedQuotesUiState(quotes = quotes)
            }
        }
    }

    fun unlikeQuote(quoteId: String) {
        viewModelScope.launch {
            repository.removeSavedQuote(quoteId)
        }
    }
}

