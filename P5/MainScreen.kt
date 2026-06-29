package com.example.demop4app.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.demop4app.ui.navigation.AppNavigation
import com.example.demop4app.ui.navigation.Screen
import com.example.demop4app.viewmodel.NotesViewModel

// DATA ITEM UNTUK TAB BOTTOM NAVIGATION
data class NavigationTab(
    val route: String,
    val emojiIcon: String,
    val label: String
)

@Composable
fun MainScreen(
    notesViewModel: NotesViewModel = viewModel { NotesViewModel() },
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    // 1. Definisikan Tab Navigasi Bawah
    val tabs = listOf(
        NavigationTab(Screen.Notes.route, "📝", "Notes"),
        NavigationTab(Screen.Favorites.route, "❤️", "Favorit"),
        NavigationTab(Screen.Profile.route, "👤", "Profil")
    )

    // Ambil rute saat ini dari NavController untuk melacak tab terpilih
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            // Hanya tampilkan Bottom Navigation Bar di layar tab utama (Notes, Favorites, Profile)
            val isTabScreen = tabs.any { it.route == currentRoute }
            if (isTabScreen) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                if (currentRoute != tab.route) {
                                    navController.navigate(tab.route) {
                                        // Pindahkan ke halaman awal graf navigasi untuk mencegah tumpukan tak terbatas
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                Text(text = tab.emojiIcon, fontSize = 20.sp)
                            },
                            label = {
                                Text(text = tab.label)
                            }
                        )
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        // Hubungkan NavHost ke Scaffold
        AppNavigation(
            navController = navController,
            notesViewModel = notesViewModel,
            paddingValues = paddingValues
        )
    }
}
