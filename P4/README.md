# Tugas Praktikum - Pertemuan 4 (P4)
## Mata Kuliah: Pengembangan Aplikasi Mobile (PAM)

Repositori ini berisi penyelesaian tugas praktikum untuk **Pertemuan 4 (P4)** mengenai topik **State Management dan MVVM**.

---

* **Nama**: HAVIDZ RIDHO PRATAMA
* **NIM**: 122140160
* **Kelas**: RB

---

## 📂 Struktur Berkas P4 (Arsitektur MVVM)

Berkas pengerjaan diposisikan di dalam folder proyek Gradle utama dengan pemisahan layer yang jelas sesuai standar arsitektur Clean & MVVM:

* **Layer Data (Model)**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/data/model/ProfileUiState.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/data/model/ProfileUiState.kt)
  - Data class imutabel `ProfileUiState` untuk menampung seluruh kondisi data antarmuka pengguna (nama, bio, email, telepon, lokasi, status mode gelap, data edit sementara, dan status mode pengeditan).
* **Layer ViewModel**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/viewmodel/ProfileViewModel.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/viewmodel/ProfileViewModel.kt)
  - Kelas `ProfileViewModel` yang mewarisi `androidx.lifecycle.ViewModel`. Mengelola business logic utama, memperbarui `StateFlow` secara aman via `MutableStateFlow.update`, serta memisahkan logika UI dari siklus hidup layar (*lifecycle-aware*).
* **Layer View (UI)**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/ProfileScreen.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/ProfileScreen.kt)
  - Merepresentasikan tata letak antarmuka pengguna yang reaktif. Menggunakan fungsi `collectAsStateWithLifecycle()` untuk mengobservasi perubahan state dari ViewModel dan menggambarkan ulang komponen (Recomposition) secara otomatis saat state berubah.

---

## 🛠️ Fitur yang Diimplementasikan

### 1. Implementasi Pola MVVM & StateFlow
Semua data antarmuka tidak disimpan secara lokal di dalam variabel Composable, melainkan dipusatkan di dalam `ProfileViewModel` dalam bentuk stream data `StateFlow`. UI hanya membaca (*observe*) dan memancarkan aksi (*event*) ke ViewModel.

### 2. Fitur Edit Profil (State Hoisting & Form Input)
* Tombol **"✏️ Edit Profil"** akan memicu transisi layar dari mode tampilan menjadi mode form pengeditan.
* Menyediakan kolom input `OutlinedTextField` untuk mengubah **Nama Lengkap** dan **Bio**.
* Menerapkan prinsip **State Hoisting**: Input teks diikat pada data *temporary* (`tempName` dan `tempBio`) yang dikelola di ViewModel, dan nilai masukan dikirim ke atas (*events flow up*) ke ViewModel setiap kali karakter berubah.
* Tombol **"Simpan"** akan memperbarui data resmi profil di ViewModel dan menutup form. Tombol **"Batal"** akan membatalkan perubahan dan menutup form secara aman.

### 3. Fitur Dark Mode Toggle (Tema Gelap/Terang Dinamis)
* Menyediakan komponen `Switch` di kanan atas layar untuk mengubah tema warna.
* Status tema disimpan di dalam `ProfileViewModel`.
* Warna latar belakang dan kartu profil berubah secara dinamis menggunakan perbandingan skema warna `darkColorScheme(...)` dan `lightColorScheme(...)` dari Material 3.

---

## 🚀 Cara Menjalankan Halaman Profil (P4) di Android Studio

1. Buka Android Studio.
2. Buka proyek Gradle **`MainApp`** (`D:\User\HavidzRidho\Project\PAM\MainApp`).
3. Buka berkas [**`App.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/App.kt) di dalam folder `commonMain/kotlin/com/example/demop4app/`.
4. Pastikan baris ke-31 memanggil Composable `ProfileScreen()`:
   ```kotlin
   ProfileScreen()
   ```
   *(Pastikan impor berkas `import com.example.demop4app.ui.ProfileScreen` sudah ditambahkan)*
5. Jalankan aplikasi pada emulator atau HP fisik.
6. Uji fitur berganti tema (Dark Mode) dan edit profil menggunakan form yang disediakan.

---

## 📸 Bukti Hasil Pengerjaan (Tangkapan Layar)

Silakan simpan berkas screenshot Anda di folder `P4` dengan nama berkas berikut agar otomatis muncul pada dokumentasi ini:

### 1. Tampilan Layar Profil - Mode Terang (Light Mode)
![Profile Light Mode](profile_light.png)

### 2. Tampilan Layar Profil - Mode Gelap (Dark Mode)
![Profile Dark Mode](profile_dark.png)

### 3. Tampilan Layar Profil Sebelum Diedit (Initial Display)
![Profile Before Edit](profile_light.png)

### 4. Tampilan Form Pengeditan Profil (Edit Mode)
![Profile Edit Form](profile_edit_mode.png)

### 5. Tampilan Layar Profil Setelah Diedit (Updated Display)
![Profile After Edit](profile_after_edit.png)
