package com.example.notestaskapplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.notestaskapplication.ui.features.notes.NotesViewModel
import com.example.notestaskapplication.ui.features.notes.addNote.AddNoteScreen
import com.example.notestaskapplication.ui.features.notes.home.DashboardScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    onFinished: () -> Unit,
) {

    val noteVm : NotesViewModel = hiltViewModel()
    NavHost(
        navController = navController,
        startDestination = Screens.HomeScreen
    ) {
        composable<Screens.HomeScreen> {
            DashboardScreen(
                notesViewModel = noteVm,
                onFinished = onFinished,
                onAddNewNote = {
                    navController.navigate(Screens.AddNoteScreen(
                        noteId = null
                    ))
                },
                onNoteEdit = { note ->
                    navController.navigate(
                        Screens.AddNoteScreen(
                            noteId = note?.id
                        )
                    )
                }
            )
        }

        composable<Screens.AddNoteScreen> {
            val id = it.toRoute<Screens.AddNoteScreen>().noteId
            AddNoteScreen(
                notesViewModel = noteVm,
                id = id,
                onNavigateToEmployeeList = {
                    navController.navigate(Screens.HomeScreen) {
                        popUpTo(Screens.HomeScreen) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}