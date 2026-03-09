package com.example.notestaskapplication.domain.repository

import com.example.notestaskapplication.data.local.NotesDataManager
import com.example.notestaskapplication.data.local.model.NotesLocalModel
import com.example.notestaskapplication.data.local.repo.NotesRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotesRepositoryImp @Inject constructor(

) : NotesRepository {

    val noteManager = NotesDataManager


    override fun getAllNotes(): List<NotesLocalModel?> {
        return noteManager.getAllNotes()
    }

    override fun getNoteById(id: Int): NotesLocalModel? {
        return noteManager.getNoteById(id)
    }

    override suspend fun filterNotes(query: String): List<NotesLocalModel?> {
        return noteManager.getNoteByQuery(query)
    }

    override suspend fun filterNotesByDate(date: String): List<NotesLocalModel?> {
        return noteManager.getNotesByDate(date)
    }

    override suspend fun insertNote(notesLocalModel: NotesLocalModel) {
        noteManager.addNote(notesLocalModel)
    }

    override suspend fun deleteNote(id: Int) {
        noteManager.deleteNote(id)
    }

    override suspend fun updateNote(notesLocalModel: NotesLocalModel?) {
        noteManager.updateNote(notesLocalModel)
    }
}