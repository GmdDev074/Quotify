package com.zatswahm.quotify.ui.screens.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zatswahm.quotify.data.repository.AppRepository
import com.zatswahm.quotify.model.Quote
import com.zatswahm.quotify.model.QuoteCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class QuotesUiState(
    val categories: List<QuoteCategory> = emptyList(),
    val selectedCategory: QuoteCategory? = null,
    val quotes: List<Quote> = emptyList(),
    val likedQuoteIds: Set<String> = emptySet(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class QuotesViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuotesUiState())
    val uiState: StateFlow<QuotesUiState> = _uiState.asStateFlow()

    init {
        observeSavedQuotes()
        loadCategories()
    }

    private fun observeSavedQuotes() {
        viewModelScope.launch {
            repository.savedQuotesFlow().collectLatest { saved ->
                _uiState.value = _uiState.value.copy(
                    likedQuoteIds = saved.map { it.id }.toSet()
                )
            }
        }
    }

    fun loadCategories() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            val result = repository.fetchCategories()
            result.onSuccess { categories ->
                val previousSelection = _uiState.value.selectedCategory
                val selection = previousSelection ?: categories.firstOrNull()
                _uiState.value = _uiState.value.copy(
                    categories = categories,
                    selectedCategory = selection
                )
                selection?.let { loadQuotesForCategory(it) }
            }.onFailure { error ->
                val fallback = repository.defaultCategories()
                val selection = fallback.firstOrNull()
                _uiState.value = _uiState.value.copy(
                    categories = fallback,
                    selectedCategory = selection,
                    isLoading = false,
                    errorMessage = error.message ?: "Unable to load categories"
                )
                selection?.let { loadQuotesForCategory(it) }
            }
        }
    }

    fun onCategorySelected(category: QuoteCategory) {
        if (category == _uiState.value.selectedCategory) return
        _uiState.value = _uiState.value.copy(selectedCategory = category)
        loadQuotesForCategory(category)
    }

    fun refreshQuotes() {
        _uiState.value.selectedCategory?.let { loadQuotesForCategory(it) }
    }

    fun clearError() {
        if (_uiState.value.errorMessage != null) {
            _uiState.value = _uiState.value.copy(errorMessage = null)
        }
    }

    private fun loadQuotesForCategory(category: QuoteCategory) {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            val result = repository.fetchQuotesForCategory(category.tag)
            result.onSuccess { quotes ->
                _uiState.value = _uiState.value.copy(
                    quotes = quotes,
                    isLoading = false
                )
            }.onFailure { error ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Unable to load quotes"
                )
            }
        }
    }

    fun likeQuote(quote: Quote) {
        viewModelScope.launch {
            repository.likeQuote(quote)
        }
    }

    fun dislikeQuote(quote: Quote) {
        viewModelScope.launch {
            repository.dislikeQuote(quote)
            refreshQuotes()
        }
    }
}

