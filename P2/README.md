# Tugas & Latihan Praktikum - Pertemuan 2 (P2)
## Mata Kuliah: Pengembangan Aplikasi Mobile (PAM)

Repositori ini berisi penyelesaian tugas dan latihan praktikum untuk **Pertemuan 2 (P2)** mengenai topik **Advanced Kotlin, Coroutines, dan Flow**.

---

 **Nama**: HAVIDZ RIDHO PRATAMA

 **NIM**: 122140160

 **Kelas**: RB

---

## 📂 Struktur Berkas P2

Berkas pengerjaan diposisikan di dalam folder proyek Gradle utama untuk memudahkan kompilasi dan manajemen dependensi di Android Studio:

* **Latihan Mandiri**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/PraktikumCoroutines.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/PraktikumCoroutines.kt)
* **Tugas Utama (News Feed Simulator)**: [`MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/NewsFeedSimulator.kt`](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonMain/kotlin/com/example/demop4app/NewsFeedSimulator.kt)

---

## 🛠️ Deskripsi Fitur & Penyelesaian

### 1. Latihan Praktikum Mandiri (`PraktikumCoroutines.kt`)
Berkas ini berisi 3 pemanasan latihan pemrograman Kotlin:
* **Tugas 1 (Pemanasan & Null Safety)**: Menerapkan penanganan nilai `null` pada property `email` objek `MahasiswaP2` secara aman menggunakan *Safe Call* (`?.`) dan *Elvis Operator* (`?:`) agar program tidak mengalami crash.
* **Tugas 2 (Coroutines paralel)**: Mengoptimalkan proses pemuatan data yang awalnya berjalan lambat secara serial (total waktu ±2 detik) menjadi berjalan secara konkuren (paralel) menggunakan `async` dan `await` (total waktu terpangkas menjadi ±1 detik).
* **Tugas 3 (Kotlin Flow)**: Mengolah aliran data sensor suhu secara real-time. Melakukan penyaringan suhu hanya yang **di atas 35°C** menggunakan operator `.filter`, kemudian mentransformasi data suhu tersebut menjadi format pesan peringatan menggunakan operator `.map`.

### 2. Tugas Utama: News Feed Simulator (`NewsFeedSimulator.kt`)
Program simulasi feed berita berbasis console yang menerapkan konsep asynchronous programming secara lengkap:
* **Simulasi Data Berita (Flow)**: Memancarkan berita baru secara berkala setiap 2 detik menggunakan `flow { ... }` dengan `delay(2000)`.
* **Penyaringan Berita (Filter)**: Melakukan penyaringan berita masuk berdasarkan kategori yang diinginkan (contoh: menyaring kategori `"Teknologi"`).
* **Transformasi Data (Map)**: Mengubah objek berita mentah menjadi string terformat `[KATEGORI] Judul Berita (ID: X)` agar mudah dibaca di console.
* **State Management (StateFlow)**: Menggunakan `MutableStateFlow` yang diekspos sebagai `StateFlow` *read-only* untuk memantau jumlah berita yang telah dibaca oleh user secara reaktif.
* **Detail Berita Asinkron (Coroutines Async)**: Ketika berita masuk, detail berita dimuat secara asinkron menggunakan coroutine scope (`coroutineScope.launch`) dengan simulasi delay loading 1.5 detik tanpa memblokir stream berita utama.

---

## 🚀 Cara Menjalankan Aplikasi di Android Studio

1. Buka Android Studio.
2. Pilih **Open** dan arahkan ke proyek Gradle **`MainApp`** (`D:\User\HavidzRidho\Project\PAM\MainApp`).
3. Tunggu hingga proses **Gradle Sync** di kanan bawah selesai sepenuhnya.
4. Buka struktur folder:
   `composeApp` -> `src` -> `commonTest` -> `kotlin` -> `com.example.demop4app` -> [**`TugasP2Test.kt`**](file:///D:/User/HavidzRidho/Project/PAM/MainApp/composeApp/src/commonTest/kotlin/com/example/demop4app/TugasP2Test.kt).
5. Klik **ikon tombol Play hijau** di sebelah kiri fungsi test yang ingin dijalankan:
   * **`testPraktikumCoroutines`** (untuk latihan mandiri)
   * **`testNewsFeedSimulator`** (untuk simulator feed berita)
6. Output hasil simulasi akan langsung dicetak pada panel **Run** di bagian bawah Android Studio.

---

## 🖥️ Hasil Output Log Console

*Silakan salin hasil log dari Android Studio dan tempel di bawah ini:*

### 1. Log Console Latihan Mandiri (`testPraktikumCoroutines`)
```text
=== MEMULAI TEST PRAKTIKUM COROUTINES (P2) ===
==========================================
MENJALANKAN TUGAS 1: Null Safety
==========================================
--- DAFTAR EMAIL MAHASISWA ---
Budi : Panjang email = 14
Siti : Panjang email = 0
Andi : Panjang email = 14

==========================================
MENJALANKAN TUGAS 2: Parallel Coroutines
==========================================
--- MULAI DOWNLOAD DATA ---
Hasil: Profil: Budi Santoso dan Transaksi: [Beli Laptop, Beli Mouse]
Total Waktu: 1054ms

==========================================
MENJALANKAN TUGAS 3: Kotlin Flow Filtering & Mapping
==========================================
--- MONITOR SUHU AKTIF ---
PERINGATAN! Suhu: 36 derajat
PERINGATAN! Suhu: 40 derajat
PERINGATAN! Suhu: 45 derajat
==========================================
=== TEST PRAKTIKUM COROUTINES SELESAI ===
```

### 2. Log Console News Feed Simulator (`testNewsFeedSimulator`)
```text
=== MEMULAI TEST NEWS FEED SIMULATOR (P2) ===
=== MEMULAI SIMULATOR FEED BERITA ===
Penyaringan Kategori: Teknologi
Memantau berita baru...
==================================================

[Flow Emission] Berita Baru Masuk:
[TEKNOLOGI] Kotlin Multiplatform 2.0 Dirilis Secara Stabil (ID: 1)

[Coroutine Async] --> Mulai memuat detail berita ID: 1...
==================================================
DETAIL BERITA (ID: 1)
Judul    : Kotlin Multiplatform 2.0 Dirilis Secara Stabil
Kategori : Teknologi
Konten   : Kotlin Multiplatform (KMP) versi 2.0 membawa peningkatan kecepatan kompilasi dan dukungan penuh bagi Compose Multiplatform di iOS.
==================================================
[Collector StateFlow] Notifikasi: Anda telah membaca 1 berita.
[StateFlow Update] Jumlah berita yang sudah dibaca: 1


[Flow Emission] Berita Baru Masuk:
[TEKNOLOGI] Android Studio memperkenalkan Fitur Gemini AI Code Assistant (ID: 4)

[Coroutine Async] --> Mulai memuat detail berita ID: 4...
==================================================
DETAIL BERITA (ID: 4)
Judul    : Android Studio memperkenalkan Fitur Gemini AI Code Assistant
Kategori : Teknologi
Konten   : Fitur terbaru Android Studio kini terintegrasi langsung dengan model Gemini untuk refactoring kode secara cerdas.
==================================================
[StateFlow Update] Jumlah berita yang sudah dibaca: 2

[Collector StateFlow] Notifikasi: Anda telah membaca 2 berita.

[Flow Emission] Berita Baru Masuk:
[TEKNOLOGI] Compose Multiplatform untuk Web Memasuki Fase Beta (ID: 7)

[Coroutine Async] --> Mulai memuat detail berita ID: 7...
==================================================
DETAIL BERITA (ID: 7)
Judul    : Compose Multiplatform untuk Web Memasuki Fase Beta
Kategori : Teknologi
Konten   : Pengembangan UI deklaratif web kini semakin matang dengan rilis terbaru Jetpack Compose Web yang mendukung Canvas rendering.
==================================================
[StateFlow Update] Jumlah berita yang sudah dibaca: 3

[Collector StateFlow] Notifikasi: Anda telah membaca 3 berita.
=== SIMULASI SELESAI ===
Total Akhir Berita Dibaca: 3
=== TEST NEWS FEED SIMULATOR SELESAI ===
```

