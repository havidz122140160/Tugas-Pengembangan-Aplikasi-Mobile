package com.example.demop4app.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.demop4app.ui.screens.NotesScreen
import com.example.demop4app.ui.screens.FavoritesScreen
import com.example.demop4app.ui.screens.ProfileScreen
import com.example.demop4app.ui.screens.NoteDetailScreen
import com.example.demop4app.ui.screens.AddEditNoteScreen
import com.example.demop4app.viewmodel.NotesViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    notesViewModel: NotesViewModel,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Notes.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        // 1. Tab Notes (Daftar Catatan)
        composable(Screen.Notes.route) {
            NotesScreen(
                viewModel = notesViewModel,
                onNoteClick = { noteId ->
                    navController.navigate(Screen.NoteDetail.createRoute(noteId))
                },
                onAddClick = {
                    navController.navigate(Screen.AddNote.route)
                }
            )
        }

        // 2. Tab Favorites
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                viewModel = notesViewModel,
                onNoteClick = { noteId ->
                    navController.navigate(Screen.NoteDetail.createRoute(noteId))
                }
            )
        }

        // 3. Tab Profile (Dari P4)
        composable(Screen.Profile.route) {
            ProfileScreen()
        }

        // 4. Layar Detail Catatan (Note Detail)
        composable(
            route = Screen.NoteDetail.route,
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
            NoteDetailScreen(
                noteId = noteId,
                viewModel = notesViewModel,
                onBack = { navController.popBackStack() },
                onEditClick = { id ->
                    navController.navigate(Screen.EditNote.createRoute(id))
                }
            )
        }

        // 5. Layar Tambah Catatan (Add Note)
        composable(Screen.AddNote.route) {
            AddEditNoteScreen(
                noteId = null,
                viewModel = notesViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // 6. Layar Edit Catatan (Edit Note)
        composable(
            route = Screen.EditNote.route,
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
            AddEditNoteScreen(
                noteId = noteId,
                viewModel = notesViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
