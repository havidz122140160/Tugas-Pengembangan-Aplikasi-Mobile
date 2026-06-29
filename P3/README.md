# Tugas Praktikum - Pertemuan 3 (P3)
## Mata Kuliah: Pengembangan Aplikasi Mobile (PAM)

Repositori ini berisi penyelesaian tugas praktikum untuk **Pertemuan 3 (P3)** mengenai topik **Compose Multiplatform Basics**.

---

## 📂 Struktur Berkas P3

Berkas pengerjaan diposisikan di dalam folder proyek Gradle utama untuk memudahkan kompilasi dan manajemen dependensi di Android Studio:

* **Tugas Halaman Profil**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/ProfileScreen.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/ui/ProfileScreen.kt)

---

## 🛠️ Deskripsi Fitur & Penyelesaian ("My Profile App")

Aplikasi **"My Profile App"** dibangun menggunakan UI Toolkit Jetpack Compose Multiplatform dengan fitur dan arsitektur sebagai berikut:

### 1. Tata Letak & Komponen (Layout & UI Components)
* **`Column`**: Mengatur komponen profil secara vertikal dari atas ke bawah.
* **`Row`**: Menyusun ikon dan teks detail informasi secara horizontal.
* **`Box`**: Mengatur tata letak tumpuk (*stack*) untuk membuat foto profil lingkaran dengan gradien latar belakang.
* **`Card`**: Digunakan sebagai pembungkus utama (`ProfileCard`) dan pembungkus item informasi (`InfoItem`) untuk memberikan efek bayangan (*elevation*) dan batas membulat (*rounded corners*).
* **`Text`**, **`Button`**, **`Icon`**: Menggunakan komponen UI bawaan Material 3 untuk menampilkan data teks terformat, tombol interaktif, dan simbol visual (Email, Phone, Place).

### 2. Tiga Composable Reusable (Minimal 3)
* **`ProfileHeader`**: Composable modular untuk menampilkan foto profil lingkaran (circular avatar), nama pengguna, dan peran/pekerjaan.
* **`InfoItem`**: Composable modular untuk menampilkan baris detail informasi (Email, No. Telepon, dan Lokasi) yang menerima parameter ikon, label, dan nilainya.
* **`ProfileCard`**: Composable modular bertindak sebagai *custom container wrapper* dengan desain *rounded corner* dan elevasi tertentu.

### 3. Fitur Detil: Animasi Transisi Halus
* Menerapkan **`AnimatedVisibility`** dengan kombinasi efek `fadeIn() + expandVertically()` untuk masuk dan `fadeOut() + shrinkVertically()` untuk keluar.
* User dapat menekan tombol **"Tampilkan Bio / Sembunyikan Bio"** untuk melihat/menyembunyikan bagian deskripsi diri dengan animasi transisi yang sangat halus.

---

### 📱 Dokumentasi Tampilan Aplikasi

#### 1. Kondisi Bio Tampilkan (Expanded)
![Profile Expanded](profile_expanded.png)

#### 2. Kondisi Bio Sembunyi (Collapsed)
![Profile Collapsed](profile_collapsed.png)

---
## 🚀 Cara Menampilkan Halaman Profil di Android Studio

Agar Android Studio memicu dan menampilkan halaman profil ini saat aplikasi dijalankan:

1. Buka berkas [**`App.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/App.kt).
2. Ganti pemanggilan fungsi layar utama pada baris ke-31 dari:
   ```kotlin
   TodoScreen()
   ```
   Menjadi:
   ```kotlin
   ProfileScreen()
   ```
   *(Jangan lupa untuk melakukan import: `import com.example.demop4app.ui.ProfileScreen`)*
3. Klik tombol **Run/Play** hijau di Android Studio untuk mengompilasi dan menjalankannya pada emulator Android atau perangkat fisik.
