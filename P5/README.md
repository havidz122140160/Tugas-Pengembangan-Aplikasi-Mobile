# Tugas Praktikum - Pertemuan 5 (P5)
## Mata Kuliah: Pengembangan Aplikasi Mobile (PAM)

Repositori ini berisi penyelesaian tugas praktikum untuk **Pertemuan 5 (P5)** mengenai topik **Navigasi Antar Layar**.

---

* **Nama**: HAVIDZ RIDHO PRATAMA
* **NIM**: 122140160
* **Kelas**: RB

---

## 📂 Struktur Berkas P5 (Navigasi & Modularisasi)

Berkas pengerjaan diposisikan di dalam folder proyek Gradle utama dengan pemisahan folder yang rapi sesuai standar praktikum:

* **Layer Model**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/data/model/Note.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/data/model/Note.kt)
  - Kelas data model `Note` untuk menampung data catatan (`id`, `title`, `content`, `isFavorite`, `createdAt`).
* **Layer ViewModel**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/viewmodel/NotesViewModel.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/viewmodel/NotesViewModel.kt)
  - Kelas `NotesViewModel` untuk memanajemen daftar catatan, manipulasi CRUD (Tambah, Edit, Hapus), pencarian catatan reaktif, dan status favorit catatan.
* **Folder `navigation/`**:
  - [**`Screen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/navigation/Screen.kt): Mengelola skema rute halaman (`sealed class Screen`).
  - [**`AppNavigation.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/navigation/AppNavigation.kt): Menyusun komponen `NavHost` dan mendefinisikan rute serta parameter (`noteId`) antar halaman secara modular.
* **Folder `screens/`**:
  - [**`MainScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/MainScreen.kt): Shell utama dengan `BottomNavigationBar` (Notes, Favorit, Profil) terintegrasi `AppNavigation`.
  - [**`NotesScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/NotesScreen.kt): Layar daftar catatan dengan kolom pencarian dan tombol FAB tambah.
  - [**`FavoritesScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/FavoritesScreen.kt): Layar penyaring khusus untuk menampilkan catatan yang ditandai favorit (❤️).
  - [**`NoteDetailScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/NoteDetailScreen.kt): Layar untuk menyajikan isi detail catatan yang dipilih berdasarkan `noteId`.
  - [**`AddEditNoteScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/AddEditNoteScreen.kt): Layar form gabungan untuk menambah baru atau memperbarui catatan yang ada.
  - [**`ProfileScreen.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/screens/ProfileScreen.kt): Halaman profil pengguna yang dinamis (dari pengerjaan P4).

---

## 🛠️ Fitur yang Diimplementasikan

1. **Bottom Navigation (3 Tab Utama)**:
   * **Notes**: Menampilkan seluruh catatan pengguna, mendukung pencarian kata kunci, dan penambahan catatan baru via FAB.
   * **Favorit**: Menampilkan catatan yang disukai saja (ditandai dengan ❤️).
   * **Profil**: Menyajikan layar profil dinamis dari tugas P4 (dukungan tema gelap/terang).
2. **Navigasi Ber-argumen (Note Detail)**:
   * Mengetuk kartu catatan akan memicu navigasi ke halaman detail dengan mengirim parameter `noteId`.
3. **Form Tambah & Edit Catatan**:
   * FAB mengarahkan ke form tambah catatan baru (`AddNote`).
   * Tombol pensil di detail mengarahkan ke form edit catatan (`EditNote`) dengan argumen `noteId`.
4. **Tombol Kembali (Back Navigation)**:
   * Menerapkan tombol kembali `popBackStack()` yang aman dan intuitif pada header layar detail, form tambah, dan form edit.

---

## 🚀 Cara Menjalankan Aplikasi di Android Studio

1. Buka Android Studio.
2. Buka proyek Gradle **`MainApp`** (`D:\User\HavidzRidho\Project\PAM\MainApp`).
3. Pastikan berkas [**`App.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/App.kt) memanggil `MainScreen()`.
4. Jalankan aplikasi pada emulator atau perangkat Android fisik.

---

## 📸 Dokumentasi Hasil Pengerjaan (Tangkapan Layar)

Silakan simpan berkas screenshot Anda di folder `P5` dengan nama berikut agar muncul otomatis:

### 1. Tab Notes (Daftar Catatan & Search Bar)
![Notes List](notes_list.png)

### 2. Tab Favorit (Daftar Catatan Favorit)
![Favorites List](favorites_list.png)

### 3. Layar Detail Catatan (Note Detail)
*Nama berkas disarankan: `note_detail.png`*
![Note Detail](note_detail.png)

### 4. Layar Tambah Catatan (Add Note Form)
![Note Add](note_add.png)

### 5. Layar Edit Catatan (Edit Note Form)
![Note Edit](note_edit.png)

---

## 📹 Video Demo
*Tautan video demo yang menunjukkan alur navigasi dari Notes -> Detail -> Edit -> Kembali, berpindah tab bottom navigation, dan menambahkan catatan baru.*

*Tautan Video:* https://drive.google.com/file/d/1R1LIp1-OEcmdrz7xXiTniy5m2BDC2W7q/view?usp=sharing
