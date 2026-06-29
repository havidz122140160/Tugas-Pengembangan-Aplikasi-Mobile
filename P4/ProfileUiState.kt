package com.example.demop4app.data.model

// 1. DATA CLASS UNTUK REPRESENTASI STATE UI PROFIL (MVVM)
data class ProfileUiState(
    val name: String = "Havidz Ridho",
    val bio: String = "Hai, saya adalah mahasiswa Teknik Informatika angkatan 2022, saat ini saya sedang belajar Pengembangan Aplikasi Mobile dengan Kotlin dan Jetpack Compose.",
    val email: String = "havidz.122140160@student.itera.ac.id",
    val phone: String = "+62 812-3456-7890",
    val location: String = "Bandar Lampung, Indonesia",
    val isDarkMode: Boolean = false,
    
    // State pembantu untuk proses pengeditan data (temporary fields)
    val tempName: String = "",
    val tempBio: String = "",
    val isEditing: Boolean = false
)
