package com.example.notestaskapplication.ui.features.notes.addNote


import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.crudoperationtask.core.ui.CommonUiStateHandler
import com.example.notestaskapplication.R
import com.example.notestaskapplication.ui.features.notes.NotesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteScreen(
    id: Int? = null,
    notesViewModel: NotesViewModel = hiltViewModel(),
    onNavigateToEmployeeList: () -> Unit,
) {

    val state by notesViewModel.state.collectAsState()

    val note = state.selectedNote
    val name = rememberSaveable { mutableStateOf(note?.title ?: "") }
    val description = rememberSaveable { mutableStateOf(note?.description ?: "") }

    val baseState by notesViewModel.baseState.collectAsState()

    LaunchedEffect(Unit) {
        Log.d("TAG","NoteID : $id")
        notesViewModel.setNoteData(id)
    }

    LaunchedEffect(
        state.onNoteAdded
    ) {
        if (state.onNoteAdded) {
            name.value = ""
            notesViewModel.resetNoteAddedState()
            onNavigateToEmployeeList()
        }
    }
    CommonUiStateHandler(
        viewModel = notesViewModel,
        baseState = baseState,
        onDismissError = notesViewModel::dismissError,
    )

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        onNavigateToEmployeeList()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Drawer Icon")
                    }
                },
                title = {
                    Text(
                        text = stringResource(R.string.str_add_note),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        }
    ) { paddingValues ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(paddingValues)
        ) {


            OutlinedTextField(
                value = name.value,
                onValueChange = { name.value = it },
                label = { Text(stringResource(R.string.str_note_name)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = description.value,
                onValueChange = { description.value = it },
                label = { Text(stringResource(R.string.str_note_desc)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (note == null) {
                        notesViewModel.addNotes(
                            name = name.value,
                            description = description.value
                        )
                    } else {
                        val newNote  = note.copy(
                            title = name.value,
                            description = description.value,
                        )
                        notesViewModel.updateNote(
                            note = newNote
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                if (note == null) {
                    Text(text = stringResource(R.string.str_add_note))
                } else {
                    Text(text = stringResource(R.string.str_update_note))
                }
            }

        }
    }
}