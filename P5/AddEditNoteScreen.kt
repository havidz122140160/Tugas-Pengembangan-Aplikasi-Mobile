package com.example.demop4app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demop4app.viewmodel.NotesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    noteId: Int?,
    viewModel: NotesViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Menentukan apakah dalam mode edit atau tambah baru
    val isEditMode = noteId != null
    val existingNote = if (noteId != null) viewModel.getNoteById(noteId) else null

    // State form input (State Hoisting lokal di layar)
    var title by remember { mutableStateOf(existingNote?.title ?: "") }
    var content by remember { mutableStateOf(existingNote?.content ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Edit Catatan" else "Tambah Catatan") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("⬅️", fontSize = 18.sp)
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Input Judul
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Judul Catatan") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Input Isi Konten Catatan
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Tulis sesuatu di sini...") },
                minLines = 6,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tombol Simpan
            Button(
                onClick = {
                    if (noteId != null) {
                        viewModel.updateNote(noteId, title, content)
                    } else {
                        viewModel.addNote(title, content)
                    }
                    onBack() // Kembali ke layar sebelumnya setelah sukses menyimpan
                },
                enabled = title.isNotBlank() && content.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(text = if (isEditMode) "💾 Perbarui Catatan" else "💾 Simpan Catatan", fontSize = 16.sp)
            }
        }
    }
}
