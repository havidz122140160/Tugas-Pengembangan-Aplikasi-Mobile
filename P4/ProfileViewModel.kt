package com.example.demop4app.viewmodel

import androidx.lifecycle.ViewModel
import com.example.demop4app.data.model.ProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 2. VIEWMODEL UNTUK MENGELOLA BUSINESS LOGIC & STATE (MVVM)
class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    // Mengubah status Mode Gelap (Dark/Light mode)
    fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    // Mengatur apakah user sedang masuk mode edit profil
    fun setEditing(editing: Boolean) {
        _uiState.update { currentState ->
            if (editing) {
                // Inisialisasi data sementara (temp) dengan data profil saat ini
                currentState.copy(
                    isEditing = true,
                    tempName = currentState.name,
                    tempBio = currentState.bio
                )
            } else {
                currentState.copy(isEditing = false)
            }
        }
    }

    // Mengupdate input nama sementara (State Hoisting)
    fun updateTempName(newName: String) {
        _uiState.update { it.copy(tempName = newName) }
    }

    // Mengupdate input bio sementara (State Hoisting)
    fun updateTempBio(newBio: String) {
        _uiState.update { it.copy(tempBio = newBio) }
    }

    // Menyimpan perubahan nama dan bio, lalu menutup form edit
    fun saveProfile() {
        _uiState.update { currentState ->
            // Lakukan validasi sederhana sebelum simpan
            val cleanName = currentState.tempName.trim()
            val cleanBio = currentState.tempBio.trim()
            
            if (cleanName.isNotEmpty() && cleanBio.isNotEmpty()) {
                currentState.copy(
                    name = cleanName,
                    bio = cleanBio,
                    isEditing = false
                )
            } else {
                // Jika input kosong, abaikan penyimpanan dan tutup form
                currentState.copy(isEditing = false)
            }
        }
    }
}
