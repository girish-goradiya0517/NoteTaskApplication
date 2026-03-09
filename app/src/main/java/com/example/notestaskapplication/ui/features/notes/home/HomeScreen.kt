package com.example.notestaskapplication.ui.features.notes.home

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NoteAdd
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.crudoperationtask.core.ui.CommonUiStateHandler
import com.example.notestaskapplication.R
import com.example.notestaskapplication.data.local.model.NotesLocalModel
import com.example.notestaskapplication.ui.components.CommonDialog
import com.example.notestaskapplication.ui.components.EmptyState
import com.example.notestaskapplication.ui.features.notes.NotesViewModel
import kotlinx.coroutines.launch
import kotlin.random.Random


data class NavigationItems(
    val title: String,
)

val items = listOf(
    NavigationItems(
        title = "Add Department"
    ),
    NavigationItems(
        title = "Add Employee"
    ),
    NavigationItems(
        title = "Employee Details"
    ),
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onFinished: () -> Unit,
    notesViewModel: NotesViewModel = hiltViewModel(),
    onAddNewNote: () -> Unit = {},
    onNoteEdit: (NotesLocalModel?) -> Unit = {},
) {

    val baseState by notesViewModel.baseState.collectAsState()
    val noteState by notesViewModel.state.collectAsState()
    val context = LocalContext.current

    val showDeleteDialog = remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        notesViewModel.loadAllNotes()
    }


    BackHandler {
        onFinished()
    }


    CommonDialog(
        show = showDeleteDialog.value,
        title = "Delete Note",
        message = "Are you sure you want to delete?",
        onDismiss = {
            showDeleteDialog.value = false
        },
        onPositiveClick = {
            notesViewModel.deleteNote(id = noteState.selectedNote?.id)
            showDeleteDialog.value = false
        },
    )

    val scope = rememberCoroutineScope()



    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Notes",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddNewNote
            ) {
                Icon(Icons.AutoMirrored.Filled.NoteAdd, contentDescription = "Note Icon")
            }
        }
    ) { paddingValues ->

        CommonUiStateHandler(
            viewModel = notesViewModel,
            baseState = baseState,
            onDismissError = notesViewModel::dismissError
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when {
                    baseState.showEmptyState -> {
                        EmptyState(
                            iconResourceId = R.drawable.ic_empty_note,
                            title = stringResource(R.string.str_no_data),
                            message = stringResource(R.string.str_no_note)
                        )
                    }

                    noteState.noteList.isNotEmpty() -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth().padding(10.dp)
                        ) {

                            items(noteState.noteList) { note ->
                                val dismissState = rememberSwipeToDismissBoxState(
                                    initialValue = SwipeToDismissBoxValue.Settled,
                                    positionalThreshold = { it * .25f }
                                )
                                LaunchedEffect(dismissState.currentValue) {
                                    when (dismissState.currentValue) {
                                        SwipeToDismissBoxValue.EndToStart -> {
                                            showDeleteDialog.value = true
                                            dismissState.reset()
                                        }
                                        SwipeToDismissBoxValue.StartToEnd -> {
                                            dismissState.reset()
                                        }
                                        else -> { /* No action needed */ }
                                    }
                                }

                                SwipeToDismissBox(
                                    enableDismissFromStartToEnd = true,
                                    state = dismissState,
                                    backgroundContent = {
                                        when (dismissState.dismissDirection) {
                                            SwipeToDismissBoxValue.StartToEnd -> {

                                            }

                                            SwipeToDismissBoxValue.EndToStart -> {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "Remove item",
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .background(Color.Red)
                                                        .wrapContentSize(Alignment.CenterEnd)
                                                        .padding(12.dp)
                                                        .clickable(enabled = true, onClick = {
                                                            showDeleteDialog.value = true
                                                            scope.launch {
                                                                dismissState.reset()
                                                                dismissState.dismiss(SwipeToDismissBoxValue.Settled)
                                                            }
                                                        })
                                                    ,
                                                    tint = Color.White
                                                )
                                            }

                                            SwipeToDismissBoxValue.Settled -> {}
                                        }
                                    },
                                ) {
                                    NoteItem(
                                        item = note,
                                        onEdit = {
                                            onNoteEdit(note)
                                            notesViewModel.selectNote(note)
                                        },
                                    )
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun NoteItem(
    item: NotesLocalModel?,
    onEdit: (NotesLocalModel?) -> Unit,

    ) {
    val color = remember {
        mutableStateOf(randomColor())
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .clickable(enabled = true, onClick = {
                onEdit(item)
            }),
        colors = CardDefaults.cardColors(
            containerColor = color.value
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = MaterialTheme.shapes.medium
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.padding(13.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = item?.title ?: "",
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = item?.description ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        textAlign = TextAlign.Left,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth(0.4f)
                    )
                }
            }
        }
    }
}

fun randomColor(alpha: Int = 255) = Color(
    Random.nextInt(256),
    Random.nextInt(256),
    Random.nextInt(256),
    alpha = alpha
)