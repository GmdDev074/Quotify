package com.zatswahm.quotify.data.repository

import com.zatswahm.quotify.data.local.AppPreferences
import com.zatswahm.quotify.data.local.AppPreferencesDataSource
import com.zatswahm.quotify.data.local.LocalQuotesProvider
import com.zatswahm.quotify.model.Quote
import com.zatswahm.quotify.model.QuoteCategory
import com.zatswahm.quotify.model.SelfNote
import com.zatswahm.quotify.model.ThemeMode
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class AppRepository(
    private val preferencesDataSource: AppPreferencesDataSource,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    val appState: Flow<AppPreferences> = preferencesDataSource.data

    fun onboardingFlow(): Flow<Boolean> = preferencesDataSource.onboardingStatus()

    fun savedQuotesFlow(): Flow<List<Quote>> = appState.map { it.savedQuotes }

    fun dislikedIdsFlow(): Flow<Set<String>> = appState.map { it.dislikedQuoteIds.toSet() }

    fun selfNotesFlow(): Flow<List<SelfNote>> = appState.map { it.selfNotes }

    fun themeModeFlow(): Flow<ThemeMode> = appState.map { it.themeMode }

    suspend fun fetchCategories(): Result<List<QuoteCategory>> = withContext(ioDispatcher) {
        runCatching { LocalQuotesProvider.categories }
    }

    suspend fun fetchQuotesForCategory(
        categoryTag: String
    ): Result<List<Quote>> = withContext(ioDispatcher) {
        runCatching {
            val disliked = appState.first().dislikedQuoteIds.toSet()
            LocalQuotesProvider.quotesForCategory(categoryTag)
                .filterNot { disliked.contains(it.id) }
        }
    }

    suspend fun likeQuote(quote: Quote) = updatePreferences {
        val updatedSaved = it.savedQuotes
            .filterNot { saved -> saved.id == quote.id }
            .toMutableList()
        updatedSaved.add(0, quote)
        it.copy(
            savedQuotes = updatedSaved,
            dislikedQuoteIds = it.dislikedQuoteIds.filterNot { id -> id == quote.id }
        )
    }

    suspend fun removeSavedQuote(quoteId: String) = updatePreferences {
        it.copy(savedQuotes = it.savedQuotes.filterNot { quote -> quote.id == quoteId })
    }

    suspend fun dislikeQuote(quote: Quote) = updatePreferences {
        val updatedDisliked = it.dislikedQuoteIds.toMutableSet().apply { add(quote.id) }
        it.copy(
            dislikedQuoteIds = updatedDisliked.toList(),
            savedQuotes = it.savedQuotes.filterNot { saved -> saved.id == quote.id }
        )
    }

    suspend fun completeOnboarding() = updatePreferences { it.copy(onboardingCompleted = true) }

    suspend fun addSelfNote(note: SelfNote) = updatePreferences {
        it.copy(selfNotes = (listOf(note) + it.selfNotes).distinctBy(SelfNote::id))
    }

    suspend fun deleteSelfNote(noteId: String) = updatePreferences {
        it.copy(selfNotes = it.selfNotes.filterNot { note -> note.id == noteId })
    }

    fun defaultCategories(): List<QuoteCategory> = LocalQuotesProvider.categories

    suspend fun setThemeMode(themeMode: ThemeMode) = updatePreferences {
        it.copy(themeMode = themeMode)
    }

    private suspend fun updatePreferences(
        transform: (AppPreferences) -> AppPreferences
    ) = withContext(ioDispatcher) {
        preferencesDataSource.update(transform)
    }
}

