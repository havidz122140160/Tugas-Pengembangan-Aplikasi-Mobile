package com.example.demop4app

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.system.measureTimeMillis

// ==========================================
// 1. PEMANASAN DAN NULL SAFETY (TUGAS 1)
// ==========================================
data class MahasiswaP2(val nama: String, val email: String?)

fun runTugas1() {
    val daftarMhs = listOf(
        MahasiswaP2("Budi", "budi@gmail.com"),
        MahasiswaP2("Siti", null), // Email kosong
        MahasiswaP2("Andi", "andi@yahoo.com")
    )
    println("--- DAFTAR EMAIL MAHASISWA ---")
    for (mhs in daftarMhs) {
        // TUGAS 1: Ambil panjang karakter email.
        // Jika email null, anggap panjangnya 0.
        // Menerapkan Safe Call (?.) dan Elvis Operator (?:)
        val panjangEmail = mhs.email?.length ?: 0
        println("${mhs.nama} : Panjang email = $panjangEmail")
    }
}

// ==========================================
// 2. COROUTINES (SERIAL VS CONCURRENT) (TUGAS 2)
// ==========================================
// Simulasi API call (JANGAN DIUBAH)
suspend fun getProfilP2(): String {
    delay(1000) // Pura-pura loading 1 detik
    return "Profil: Budi Santoso"
}

suspend fun getTransaksiP2(): String {
    delay(1000) // Pura-pura loading 1 detik
    return "Transaksi: [Beli Laptop, Beli Mouse]"
}

fun runTugas2() = runBlocking {
    println("--- MULAI DOWNLOAD DATA ---")
    val waktu = measureTimeMillis {
        // TUGAS 2: Ubah kode agar berjalan PARALEL (Bersamaan)
        // Menggunakan `async` dan `await`
        val profilDeferred = async { getProfilP2() }
        val transaksiDeferred = async { getTransaksiP2() }
        
        val profil = profilDeferred.await()
        val transaksi = transaksiDeferred.await()
        
        println("Hasil: $profil dan $transaksi")
    }
    println("Total Waktu: ${waktu}ms")
}

// ==========================================
// 3. KOTLIN FLOW (STREAM DATA) (TUGAS 3)
// ==========================================
// Simulasi Sensor (Producer)
fun sensorSuhuP2(): Flow<Int> = flow {
    val dataSuhu = listOf(28, 30, 36, 29, 40, 32, 45)
    for (suhu in dataSuhu) {
        delay(500) // Sensor update tiap 0.5 detik
        emit(suhu) // Kirim data
    }
}

fun runTugas3() = runBlocking {
    println("--- MONITOR SUHU AKTIF ---")
    sensorSuhuP2()
        // TUGAS 3a: Filter data. Hanya loloskan suhu > 35
        .filter { suhu -> suhu > 35 }
        // TUGAS 3b: Ubah format data jadi String "PERINGATAN! Suhu: X derajat"
        .map { suhu -> "PERINGATAN! Suhu: $suhu derajat" }
        .collect { pesan ->
            println(pesan)
        }
}

// ==========================================
// MAIN RUNNER UNTUK PENGUJIAN
// ==========================================
fun mainPraktikumCoroutines() {
    println("==========================================")
    println("MENJALANKAN TUGAS 1: Null Safety")
    println("==========================================")
    runTugas1()
    println()

    println("==========================================")
    println("MENJALANKAN TUGAS 2: Parallel Coroutines")
    println("==========================================")
    runTugas2()
    println()

    println("==========================================")
    println("MENJALANKAN TUGAS 3: Kotlin Flow Filtering & Mapping")
    println("==========================================")
    runTugas3()
    println("==========================================")
}
