package com.zatswahm.quotify.data.local

import com.zatswahm.quotify.model.Quote
import com.zatswahm.quotify.model.SelfNote
import com.zatswahm.quotify.model.ThemeMode
import kotlinx.serialization.Serializable

@Serializable
data class AppPreferences(
    val onboardingCompleted: Boolean = false,
    val savedQuotes: List<Quote> = emptyList(),
    val dislikedQuoteIds: List<String> = emptyList(),
    val selfNotes: List<SelfNote> = emptyList(),
    val themeMode: ThemeMode = ThemeMode.SYSTEM
)

