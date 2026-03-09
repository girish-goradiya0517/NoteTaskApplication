package com.example.notestaskapplication.data.local.repo

import com.example.notestaskapplication.data.local.model.NotesLocalModel

interface NotesRepository {

    fun getAllNotes(): List<NotesLocalModel?>


     fun getNoteById(id: Int): NotesLocalModel?

    suspend fun filterNotes(query: String): List<NotesLocalModel?>

    suspend fun filterNotesByDate(date: String): List<NotesLocalModel?>


    suspend fun insertNote(notesLocalModel: NotesLocalModel)

    suspend fun deleteNote(id: Int)

    suspend fun updateNote(notesLocalModel: NotesLocalModel?)
}