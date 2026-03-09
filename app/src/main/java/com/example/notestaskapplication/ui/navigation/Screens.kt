package com.example.notestaskapplication.ui.navigation

import kotlinx.serialization.Serializable

sealed interface Screens {

    @Serializable
    data object HomeScreen : Screens

    @Serializable data class AddNoteScreen(
        val noteId:Int? = null
    ): Screens

}