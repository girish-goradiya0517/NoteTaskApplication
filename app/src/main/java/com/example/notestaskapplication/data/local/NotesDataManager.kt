package com.example.notestaskapplication.data.local

import com.example.notestaskapplication.data.local.model.NotesLocalModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

object NotesDataManager {
    val _notes : MutableList<NotesLocalModel?> = mutableListOf()
    val notes = _notes.toList()

    fun addNote(note: NotesLocalModel) {
        _notes.add(note)
    }

    fun updateNote(note: NotesLocalModel?){
        val noteList = _notes.toMutableList()
        val index = noteList.indexOfFirst(
            { it?.id == note?.id }
        )
        _notes[index] = note
    }

    fun deleteNote(id: Int){
        _notes.removeIf { it?.id == id }
    }

    fun getNoteById(id: Int): NotesLocalModel?{
        return _notes.find { it?.id == id }
    }

    fun getAllNotes():List<NotesLocalModel?>{
        return _notes.toList()
    }
    fun getNoteByQuery(query: String) : List<NotesLocalModel?>{
       return _notes.filter { it?.title?.contains(query) == true }
    }

    fun getNotesByDate(date: String) : List<NotesLocalModel?>{
        return _notes.filter { it?.date == date }
    }
}

