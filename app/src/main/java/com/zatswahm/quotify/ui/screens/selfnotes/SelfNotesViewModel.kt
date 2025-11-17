package com.zatswahm.quotify.ui.screens.selfnotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zatswahm.quotify.data.repository.AppRepository
import com.zatswahm.quotify.model.SelfNote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.UUID

data class SelfNotesUiState(
    val notes: List<SelfNote> = emptyList()
)

class SelfNotesViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SelfNotesUiState())
    val uiState: StateFlow<SelfNotesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.selfNotesFlow().collectLatest { notes ->
                _uiState.value = SelfNotesUiState(notes = notes)
            }
        }
    }

    fun addNote(title: String, body: String) {
        if (title.isBlank() && body.isBlank()) return
        val note = SelfNote(
            id = UUID.randomUUID().toString(),
            title = title.ifBlank { "Untitled" },
            body = body
        )
        viewModelScope.launch {
            repository.addSelfNote(note)
        }
    }

    fun deleteNote(noteId: String) {
        viewModelScope.launch {
            repository.deleteSelfNote(noteId)
        }
    }
}

