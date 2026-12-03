# Perbaikan Bug Pemutaran Video & Penyempurnaan Tata Letak Halaman Detail (MovieRo)

Perbaiki implementasi halaman Detail ponsel pada aplikasi **MovieRo** (`com.moviro.app`). Pada build terbaru (hasil iterasi sebelumnya pada `fragment_result.xml`, `ResultFragmentPhone.kt`, `ResultViewModel2.kt`, dan `ResultTrailerPlayer.kt`), masih ditemukan dua masalah kritis yang terlihat langsung di aplikasi:

1. **Bug Kritis — Video Tidak Bisa Diputar Sama Sekali:**
   - Saat menekan tombol **Putar Film** (baik di area kotak player bagian atas maupun tombol besar **Putar Film** di bagian Info) atau memilih episode, pemutar video (`ResultTrailerPlayer` / player tertanam) tidak memulai pemutaran video sama sekali (tetap diam di tampilan kotak hitam dengan tombol `▶ Putar Film` atau gagal memuat stream).
2. **Tampilan & Tata Letak Belum Sesuai Ekspektasi:**
   - Area atas masih menampilkan kotak kosong/gelap dengan tombol overlay `▶ Putar Film` dan masih terdapat duplikasi tombol besar `▶ Putar Film` di bagian tengah (di atas tombol `Unduh`), sementara bagian **Saran Film / Rekomendasi** di bagian bawah tidak terlihat atau tidak ter-render dengan benar pada layar ponsel.
   - Komponen kontrol player (play/pause, seekbar/durasi, fullscreen/orientasi, tombol ganti mirror/server, indikator loading/buffer, dan pesan error yang jelas jika gagal) belum tampil proporsional di area player bagian atas.

---

## Target Perbaikan Wajib

### 1. Perbaiki Alur Pemutaran Video End-to-End (Root Cause Fix)
Telusuri alur lengkap dari klik tombol Play / pemilihan Episode hingga ExoPlayer / `ResultTrailerPlayer` memutar video di `ResultFragmentPhone.kt`, `ResultViewModel2.kt`, dan `ResultTrailerPlayer.kt`:
- **Periksa Lifecycle & Inisialisasi Player:** Pastikan instance ExoPlayer / player tertanam (`ResultTrailerPlayer` atau player view di `fragment_result.xml`) benar-benar diinisialisasi, terikat ke `PlayerView` / `SurfaceView` yang visible, memiliki `playWhenReady = true`, dan dipanggil `.prepare()` serta `.play()` saat URL stream berhasil didapatkan.
- **Periksa Link Extractor & Header HTTP:** Pastikan hasil resolusi link dari `ResultViewModel2.kt` (misalnya `ExtractorLink` dengan `url`, `referer`, `headers`, `quality`, dan tipe M3U8/HLS atau MP4) diteruskan secara utuh ke `MediaItem` / `MediaSource` milik player (jangan hilangkan `referer` atau `User-Agent` karena sumber seperti LK21, Anichin, atau MovieBox akan menolak pemutaran tanpa header yang sesuai).
- **Sinkronisasi Tombol Play & Auto-Load:**
  - Ketika pengguna menekan tombol **Putar Film** (di area player atas) atau memilih episode, segera tampilkan indikator loading (`ProgressBar` + status "Memuat stream...") di atas player, jalankan ekstraksi link di `ResultViewModel2`, dan langsung mulai pemutaran begitu link valid pertama tersedia.
  - Pastikan semua link hasil ekstraksi disimpan ke daftar mirror/server player sehingga pengguna bisa berpindah server jika link pertama bermasalah.
  - Tangani error ExoPlayer (`onPlayerError`) secara eksplisit: otomatis coba link mirror berikutnya jika tersedia, atau tampilkan pesan error singkat beserta tombol **Coba Lagi** / **Buka di Player Penuh** jika semua link gagal.

### 2. Rapikan Susunan 3 Bagian Halaman Detail Ponsel (`fragment_result.xml` & `ResultFragmentPhone.kt`)
Pastikan tata letak halaman Detail ponsel mengikuti struktur 3 bagian yang bersih tanpa elemen duplikat:
1. **Bagian Atas — Embedded Player (16:9 / proporsional di atas):**
   - Menempati posisi paling atas di bawah top bar navigasi (tombol kembali, cast, favorit/love, share, browser, cari).
   - Saat idle (sebelum diputar), tampilkan backdrop/poster film dengan tombol play terpusat yang jelas; saat memuat, tampilkan loading spinner; saat memutar, tampilkan video beserta kontrol player lengkap (Play/Pause, SeekBar + waktu berjalan/total, tombol Fullscreen/rotasi layar, serta pemilih kualitas/mirror).
2. **Bagian Tengah — Info & Aksi (Rapi & Tanpa Duplikasi):**
   - Tampilkan **Judul** (`Whalefall`, dll.), badge/metadata (**Sumber aktif**, **Tipe**, **Tahun**, **Rating**), dan **Sinopsis** yang ringkas/dapat diperluas.
   - Tampilkan baris **Sumber** (`LK21`, `Anichin`, `MovieBox`, dll.) dan **Genre** (`Adventure`, `Drama`, `Thriller`, dll.).
   - Hapus tombol besar duplikat **Putar Film** di bagian tengah jika player di atas sudah menjadi pusat kontrol pemutaran (atau ubah fungsinya agar langsung men-scroll ke atas dan memicu pemutaran pada embedded player, bukan tombol mati), serta pertahankan tombol **Unduh** dan daftar **Episode** (untuk series/anime) yang rapi dan responsif.
3. **Bagian Bawah — Saran Film / Rekomendasi:**
   - Pastikan recycler/grid **Saran Film / Rekomendasi** di bawah bagian Info ter-inflate, terikat ke adapter/data `recommendations` di `ResultFragmentPhone.kt`, dan dapat di-scroll dengan mulus.

### 3. Pemeriksaan Kompatibilitas & Regresi
- Pastikan mode **Fullscreen** dari embedded player bekerja mulus (mengubah orientasi ke landscape dan memperluas tampilan video penuh layar, lalu kembali normal saat keluar fullscreen tanpa mereset progres tontonan).
- Pastikan dukungan **Android TV / D-pad** (`ResultFragmentTv` / layout TV) tetap utuh dan tidak rusak.

---

## Aturan & Validasi Wajib (`AGENTS.md`)

- **Dilarang** mengubah `applicationId` (`com.moviro.app` / `.prerelease`), nama package library `com.lagradost.cloudstream3`, versi dependency di `gradle/libs.versions.toml`, maupun konfigurasi signing/keystore/secret.
- Ikuti aturan di `AGENTS.md`, `AI-POLICY.md`, dan `COMPOSE.md`.
- Jalankan verifikasi build dan unit test berikut menggunakan Gradle Wrapper:
  ```bash
  bash ./gradlew :library:jvmTest :app:testStableDebugUnitTest :app:assembleStableRelease :app:assemblePrereleaseRelease
  ```
  *(Hindari menjalankan `:library:checkKotlinAbi` jika tidak mengubah API publik library).*
- Setelah selesai, laporkan secara rinci:
  1. Penyebab utama (*root cause*) mengapa video sebelumnya tidak bisa diputar dan bagaimana perbaikannya.
  2. Daftar file yang diubah beserta ringkasan perubahan pada masing-masing file untuk susunan **Player -> Info & Aksi -> Saran Film**.
  3. Hasil eksekusi perintah Gradle di atas.
