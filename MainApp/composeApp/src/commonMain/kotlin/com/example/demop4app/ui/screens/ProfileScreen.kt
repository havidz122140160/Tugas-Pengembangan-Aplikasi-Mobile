package com.example.demop4app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demop4app.data.model.ProfileUiState
import com.example.demop4app.viewmodel.ProfileViewModel

// ==========================================
// 1. REUSABLE COMPOSABLE: ProfileHeader
// ==========================================
@Composable
fun ProfileHeader(
    name: String,
    role: String,
    initials: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        // Foto profil melingkar dengan gradien warna linear premium
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary,
                            MaterialTheme.colorScheme.tertiary
                        )
                    )
                )
                .border(2.dp, Color.White, CircleShape)
        ) {
            Text(
                text = initials,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Teks Nama
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(2.dp))

        // Peran / Title
        Text(
            text = role,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Medium
        )
    }
}

// ==========================================
// 2. REUSABLE COMPOSABLE: InfoItem
// ==========================================
@Composable
fun InfoItem(
    iconEmoji: String,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(14.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = iconEmoji,
                fontSize = 20.sp,
                modifier = Modifier.size(28.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// ==========================================
// 3. REUSABLE COMPOSABLE: ProfileCard (Wrapper)
// ==========================================
@Composable
fun ProfileCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(20.dp)
        ) {
            content()
        }
    }
}

// ==========================================
// SCREEN UTAMA: ProfileScreen (Menerapkan MVVM)
// ==========================================
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = viewModel { ProfileViewModel() }
) {
    // 1. Meng-observe StateFlow dari ViewModel secara reaktif
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    // State internal untuk collapse/expand bio di view
    var isBioVisible by remember { mutableStateOf(true) }

    // 2. Skema Warna Dinamis (Dark Mode Toggle)
    val customColorScheme = if (uiState.isDarkMode) {
        darkColorScheme(
            primary = Color(0xFFD0BCFF),
            secondary = Color(0xFFCCC2DC),
            tertiary = Color(0xFFEFB8C8),
            background = Color(0xFF121212),
            surface = Color(0xFF1E1E1E),
            onBackground = Color(0xFFE6E1E5),
            onSurface = Color(0xFFE6E1E5)
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF6750A4),
            secondary = Color(0xFF625B71),
            tertiary = Color(0xFF7D5260),
            background = Color(0xFFF6F5FA),
            surface = Color(0xFFFFFFFF),
            onBackground = Color(0xFF1C1B1F),
            onSurface = Color(0xFF1C1B1F)
        )
    }

    // Terapkan Tema Dinamis
    MaterialTheme(colorScheme = customColorScheme) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Bagian Top Bar & Mode Gelap Switch
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Profil Saya",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                // 3. Fitur Dark Mode Toggle (Switch terikat ke ViewModel)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (uiState.isDarkMode) "🌙 Gelap" else "☀️ Terang",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Switch(
                        checked = uiState.isDarkMode,
                        onCheckedChange = { viewModel.toggleDarkMode() }
                    )
                }
            }

            // Kartu Profil Utama
            ProfileCard {
                if (uiState.isEditing) {
                    // ==========================================
                    // EDIT MODE: Menampilkan Form Edit Profile
                    // ==========================================
                    Text(
                        text = "Edit Profil",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Form Nama (State Hoisting)
                    OutlinedTextField(
                        value = uiState.tempName,
                        onValueChange = { viewModel.updateTempName(it) },
                        label = { Text("Nama Lengkap") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Form Bio (State Hoisting)
                    OutlinedTextField(
                        value = uiState.tempBio,
                        onValueChange = { viewModel.updateTempBio(it) },
                        label = { Text("Bio / Deskripsi Diri") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Tombol Aksi Simpan & Batal
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.setEditing(false) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Batal")
                        }

                        Button(
                            onClick = { viewModel.saveProfile() },
                            enabled = uiState.tempName.isNotBlank() && uiState.tempBio.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Simpan")
                        }
                    }

                } else {
                    // ==========================================
                    // DISPLAY MODE: Menampilkan Informasi Profil
                    // ==========================================
                    
                    // Ambil inisial nama pertama dan terakhir
                    val words = uiState.name.trim().split(" ")
                    val initials = if (words.size >= 2) {
                        "${words[0].firstOrNull() ?: ""}${words[1].firstOrNull() ?: ""}"
                    } else {
                        "${uiState.name.firstOrNull() ?: ""}"
                    }.uppercase()

                    // Header Profil
                    ProfileHeader(
                        name = uiState.name,
                        role = "Mobile App Developer",
                        initials = initials
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Baris Tombol Edit & Tombol Bio
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Tombol masuk ke mode edit (terikat ke ViewModel)
                        OutlinedButton(
                            onClick = { viewModel.setEditing(true) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(text = "✏️ Edit Profil")
                        }

                        // Tombol Toggle Tampilan Bio
                        Button(
                            onClick = { isBioVisible = !isBioVisible },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(text = if (isBioVisible) "👁️ Tutup Bio" else "👁️ Buka Bio")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Animasi Transisi Tampilan Bio
                    AnimatedVisibility(
                        visible = isBioVisible,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = uiState.bio,
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(16.dp))

                    // Daftar Informasi Kontak Pribadi
                    InfoItem(
                        iconEmoji = "📧",
                        label = "Alamat Email",
                        value = uiState.email
                    )

                    InfoItem(
                        iconEmoji = "📞",
                        label = "Nomor Telepon",
                        value = uiState.phone
                    )

                    InfoItem(
                        iconEmoji = "📍",
                        label = "Lokasi",
                        value = uiState.location
                    )
                }
            }
        }
    }
}
