package com.example.notestaskapplication.ui.features.notes

import android.content.Context
import com.example.notestaskapplication.R
import com.example.notestaskapplication.core.base.BaseViewModel
import com.example.notestaskapplication.data.local.model.NotesLocalModel
import com.example.notestaskapplication.data.local.repo.NotesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import java.util.Date
import javax.inject.Inject
import kotlin.random.Random


@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NotesRepository,
    @param:ApplicationContext val context: Context
) : BaseViewModel() {

    private var _state = MutableStateFlow(NotesState())
    val state: StateFlow<NotesState> = _state.asStateFlow()


    fun loadAllNotes() {
        safeLaunch(dispatcher = Dispatchers.IO) {
            val notes = repository.getAllNotes()

            if (notes.isEmpty()) {
                showEmptyState()
            }else{
                hideEmptyState()
            }

            withContext(Dispatchers.Main) {
                _state.update {
                    it.copy(
                        noteList = notes
                    )
                }
            }
        }
    }

    fun setNoteData(id: Int?){
        val note = repository.getNoteById(id?:0)
        _state.update {
            it.copy(
                selectedNote = note
            )
        }
    }
    fun addNotes(
        name: String,
        description: String,
    ) {
        safeLaunch {

            if (name.isBlank()) {
                showError(
                    title = context.getString(R.string.str_generic_error), msg = context.getString(
                        R.string.str_note_title_validation
                    )
                )
                return@safeLaunch
            }

            if (description.isEmpty()) {
                showError(
                    title = context.getString(R.string.str_generic_error), msg = context.getString(
                        R.string.str_note_desc_validation
                    )
                )
                return@safeLaunch
            }

            val noteModel = NotesLocalModel(
                id = Random.nextInt(1,2000000),
                title = name,
                description = description,
                date = Date().toString(),
            )

            repository.insertNote(noteModel)
            showUiMessage(context.getString(R.string.str_note_added_message))
            _state.update {
                it.copy(
                    onNoteAdded = true
                )
            }

            loadAllNotes()
        }
    }


    fun selectNote(note: NotesLocalModel?) {
        _state.update {
            it.copy(
                selectedNote = note,
            )
        }
    }



    fun updateNote(note: NotesLocalModel?) {
        safeLaunch {
            if (note?.title?.isEmpty() == true) {
                showError(
                    context.getString(R.string.str_note_error_title),
                    context.getString(R.string.str_note_title_validation)
                )
                hideLoading()
                return@safeLaunch
            }

            if (note?.description?.isBlank() == true) {
                showError(
                    title = context.getString(R.string.str_generic_error), msg = context.getString(
                        R.string.str_note_desc_validation
                    )
                )
                return@safeLaunch
            }

            repository.updateNote(note)
            showUiMessage(context.getString(R.string.str_note_updated_successfully))
            loadAllNotes()
            withContext(Dispatchers.Main) {
                _state.update {
                    it.copy(
                        selectedNote = null,
                        onNoteAdded = true
                    )
                }
            }
        }
    }

    fun deleteNote(id: Int?) {
        safeLaunch {
            repository.deleteNote(id?:0)
            loadAllNotes()
            showUiMessage(context.getString(R.string.str_note_deleted_successfully))
        }
    }

    fun resetNoteAddedState() {
        _state.update {
            it.copy(onNoteAdded = false, selectedNote = null)
        }
    }
}