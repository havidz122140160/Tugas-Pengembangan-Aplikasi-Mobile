package com.example.demop4app.viewmodel

import androidx.lifecycle.ViewModel
import com.example.demop4app.data.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// VIEWMODEL UNTUK PENGELOLAAN DATA NOTES
class NotesViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var nextId = 1

    init {
        // Tambahkan data dummy awal agar halaman tidak kosong saat dibuka
        addMockNotes()
    }

    private fun addMockNotes() {
        _notes.value = listOf(
            Note(nextId++, "Belajar Kotlin Multiplatform", "Membaca dokumentasi resmi KMP dan mencoba membuat proyek template pertama di Android Studio.", isFavorite = true, createdAt = System.currentTimeMillis()),
            Note(nextId++, "Belanja Bulanan", "Membeli kebutuhan dapur: minyak goreng, telur, susu, buah-buahan, dan deterjen.", isFavorite = false, createdAt = System.currentTimeMillis() - 100000),
            Note(nextId++, "Ide Proyek Akhir PAM", "Membuat aplikasi pencatatan keuangan pribadi terintegrasi dengan visualisasi chart dinamis dan ekspor PDF.", isFavorite = true, createdAt = System.currentTimeMillis() - 200000)
        )
    }

    // Update query pencarian notes
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Tambah Catatan Baru
    fun addNote(title: String, content: String) {
        if (title.isBlank() || content.isBlank()) return
        _notes.update { currentList ->
            currentList + Note(
                id = nextId++,
                title = title.trim(),
                content = content.trim(),
                createdAt = System.currentTimeMillis()
            )
        }
    }

    // Edit Catatan yang Ada
    fun updateNote(id: Int, title: String, content: String) {
        if (title.isBlank() || content.isBlank()) return
        _notes.update { currentList ->
            currentList.map { note ->
                if (note.id == id) {
                    note.copy(title = title.trim(), content = content.trim())
                } else {
                    note
                }
            }
        }
    }

    // Hapus Catatan
    fun deleteNote(id: Int) {
        _notes.update { currentList ->
            currentList.filter { it.id != id }
        }
    }

    // Toggle status favorit catatan
    fun toggleFavorite(id: Int) {
        _notes.update { currentList ->
            currentList.map { note ->
                if (note.id == id) {
                    note.copy(isFavorite = !note.isFavorite)
                } else {
                    note
                }
            }
        }
    }

    // Mendapatkan objek catatan berdasarkan ID
    fun getNoteById(id: Int): Note? {
        return _notes.value.find { it.id == id }
    }
}
