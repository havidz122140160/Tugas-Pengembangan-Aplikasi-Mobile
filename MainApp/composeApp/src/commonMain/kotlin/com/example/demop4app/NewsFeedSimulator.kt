package com.example.demop4app

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// ==================================================
// DATA MODEL BERITA
// ==================================================
data class NewsP2(
    val id: Int,
    val title: String,
    val category: String,
    val content: String
)

// ==================================================
// 1. FLOW SIMULASI PRODUSEN BERITA (EMIT TIAP 2 DETIK)
// ==================================================
fun newsProviderFlowP2(): Flow<NewsP2> = flow {
    val mockNewsList = listOf(
        NewsP2(1, "Kotlin Multiplatform 2.0 Dirilis Secara Stabil", "Teknologi", "Kotlin Multiplatform (KMP) versi 2.0 membawa peningkatan kecepatan kompilasi dan dukungan penuh bagi Compose Multiplatform di iOS."),
        NewsP2(2, "Timnas Indonesia Meraih Kemenangan Spektakuler", "Olahraga", "Timnas Indonesia sukses menaklukkan lawan dengan skor 3-2 dalam laga sengit kualifikasi zona Asia."),
        NewsP2(3, "Inflasi Menurun, Saham Finansial Melonjak", "Bisnis", "Laporan ekonomi triwulan menunjukkan penurunan inflasi yang signifikan, memicu antusiasme investor di bursa saham."),
        NewsP2(4, "Android Studio memperkenalkan Fitur Gemini AI Code Assistant", "Teknologi", "Fitur terbaru Android Studio kini terintegrasi langsung dengan model Gemini untuk refactoring kode secara cerdas."),
        NewsP2(5, "Pecahkan Rekor Dunia Marathon Baru", "Olahraga", "Seorang pelari marathon internasional berhasil memecahkan rekor dunia sebelumnya dengan selisih waktu 15 detik."),
        NewsP2(6, "Rencana Sukuk Negara Ritel SR020 Diluncurkan", "Bisnis", "Pemerintah kembali meluncurkan Surat Berharga Negara Ritel dengan kupon tetap untuk mendukung pendanaan infrastruktur."),
        NewsP2(7, "Compose Multiplatform untuk Web Memasuki Fase Beta", "Teknologi", "Pengembangan UI deklaratif web kini semakin matang dengan rilis terbaru Jetpack Compose Web yang mendukung Canvas rendering.")
    )

    for (news in mockNewsList) {
        delay(2000) // Pemicu berita baru muncul setiap 2 detik
        emit(news)
    }
}

// ==================================================
// SIMULATOR FEED BERITA (NEWS FEED SIMULATOR)
// ==================================================
class NewsFeedSimulatorP2 {
    // 4. StateFlow untuk menyimpan jumlah berita yang sudah dibaca
    private val _readNewsCount = MutableStateFlow(0)
    val readNewsCount: StateFlow<Int> = _readNewsCount.asStateFlow()

    // Scope untuk menjalankan coroutine async pengambil detail berita
    private val coroutineScope = CoroutineScope(Dispatchers.Default + Job())

    // 5. Coroutines untuk mengambil detail berita secara async (non-blocking)
    fun readNewsDetailAsync(news: NewsP2) {
        coroutineScope.launch {
            println("\n[Coroutine Async] --> Mulai memuat detail berita ID: ${news.id}...")
            delay(1500) // Simulasi loading detail berita asinkron (misal mengambil dari server/database)
            
            println("==================================================")
            println("DETAIL BERITA (ID: ${news.id})")
            println("Judul    : ${news.title}")
            println("Kategori : ${news.category}")
            println("Konten   : ${news.content}")
            println("==================================================")
            
            // Perbarui StateFlow jumlah berita yang sudah dibaca
            _readNewsCount.value += 1
            println("[StateFlow Update] Jumlah berita yang sudah dibaca: ${_readNewsCount.value}\n")
        }
    }

    // Menjalankan simulator
    fun start(targetCategory: String) = runBlocking {
        println("=== MEMULAI SIMULATOR FEED BERITA ===")
        println("Penyaringan Kategori: $targetCategory")
        println("Memantau berita baru...")
        println("==================================================")

        // Melacak StateFlow di coroutine background
        val jobStateObserver = launch {
            readNewsCount.collect { count ->
                // Bereaksi ketika state jumlah berita dibaca berubah
                if (count > 0) {
                    println("[Collector StateFlow] Notifikasi: Anda telah membaca $count berita.")
                }
            }
        }

        // Memproses stream berita (Flow)
        newsProviderFlowP2()
            // 2. Filter berita berdasarkan kategori tertentu (misal: "Teknologi")
            .filter { news ->
                news.category.equals(targetCategory, ignoreCase = true)
            }
            // 3. Transform data menjadi format tampilan (String) menggunakan map
            .map { news ->
                news to "[${news.category.uppercase()}] ${news.title} (ID: ${news.id})"
            }
            .collect { (news, formattedText) ->
                println("\n[Flow Emission] Berita Baru Masuk:")
                println(formattedText)
                
                // Memicu pembacaan detail berita secara asinkron (non-blocking)
                readNewsDetailAsync(news)
            }

        // Memberikan delay kecil untuk memastikan coroutine detail berita yang terakhir selesai dicetak
        delay(2000)
        
        // Batalkan job pemantauan StateFlow
        jobStateObserver.cancel()
        println("=== SIMULASI SELESAI ===")
        println("Total Akhir Berita Dibaca: ${readNewsCount.value}")
    }
}

// Menggunakan nama main spesifik agar tidak konflik dengan main lain
fun mainNewsFeedSimulator() {
    val simulator = NewsFeedSimulatorP2()
    // Menjalankan simulator dengan memfilter kategori "Teknologi"
    simulator.start("Teknologi")
}
