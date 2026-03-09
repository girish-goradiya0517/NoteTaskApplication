package com.example.notestaskapplication.ui.features.notes

import com.example.notestaskapplication.data.local.model.NotesLocalModel

data class NotesState(
    val title: String = "",
    val description: String = "",

    val noteList: List<NotesLocalModel?> = emptyList(),
    val showEmptyState: Boolean = false,
    val selectedNote: NotesLocalModel? = null,
    val onNoteAdded: Boolean = false,

)
