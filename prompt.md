Upgrade menyeluruh pada UI/UX aplikasi **MovieRo** (`com.moviro.app` / `.prerelease`) agar tampil lebih modern, responsif saat pertama kali dimuat, proporsional, dan nyaman dilihat di layar ponsel.

### Konteks & Referensi Proyek
- Baca dan patuhi aturan di `AGENTS.md`, `AI-POLICY.md`, dan `COMPOSE.md` sebelum mengubah kode.
- Aplikasi menggunakan kombinasi XML/ViewBinding (`app/`) dan Jetpack Compose (`shared/` / `app/`).
- Pertahankan dukungan Android TV, fitur bawaan, serta kompatibilitas package library `com.lagradost.cloudstream3` dan `applicationId` (`com.moviro.app`).

---

### Daftar Perubahan UI/UX yang Harus Dikerjakan Codex

#### 1. Beranda: Skeleton Loading (Template Structure) & Baris "Sumber" Instan
- **Masalah saat ini**: Saat Beranda (`HomeFragment` / screen Beranda) pertama kali dibuka atau sedang memuat data dari ekstensi, layar hanya menampilkan *loading spinner* berputar di tengah layar, dan baris pilihan **Sumber** (`Tidak Ada`, `Acak`, `MovieBox`, `Anichin`, dll.) ikut tertahan/tidak muncul sampai proses muat selesai.
- **Perbaikan yang diminta**:
  - Ganti *full-screen loading spinner* pada awal pemuatan Beranda dengan **Skeleton / Shimmer Template Structure** yang menyerupai tata letak akhir Beranda (placeholder poster hero banner, placeholder tombol aksi, placeholder baris poster horizontal "Lanjutkan Menonton" & kategori lainnya), lalu isi secara bertahap/mulus begitu data konten tersedia.
  - **Baris "Sumber" harus dirender secara default dan instan** sejak frame pertama Beranda dibuka (tanpa menunggu *network/plugin loading* konten selesai), menggunakan daftar sumber/ekstensi yang sudah terpasang/tersedia secara lokal.

#### 2. Modernisasi Bentuk Tombol (Button) & Ikon Aplikasi
- **Masalah saat ini**: Masih banyak tombol di berbagai layar (dialog, pengaturan, player, ekstensi, detail, dll.) yang berbentuk kotak kaku (*sharp corners* / radius terlalu kecil) sehingga terlihat kuno, serta beberapa ikon masih memakai vektor lama yang kurang konsisten/tajam.
- **Perbaikan yang diminta**:
  - Standarisasi seluruh komponen tombol (`MaterialButton`, `OutlinedButton`, `FilledTonalButton`, `ImageButton`, dan tombol Compose) ke gaya **Material 3 modern** dengan sudut membulat yang harmonis (misalnya *pill/stadium shape* `50%` untuk tombol aksi utama/chip, dan `12dp–16dp` untuk tombol standar/kartu/dialog). Hindari tombol kotak tajam di seluruh aplikasi.
  - Perbarui ikon-ikon UI yang masih kaku/lawas (ikon navigasi bawah, ikon aksi di Beranda seperti `+` / `Info` / `Play`, ikon pengaturan, unduhan, ekstensi, dan kontrol pencarian) menggunakan **Material Symbols / Rounded Vector Icons** yang seragam ketebalan garisnya, bersih, dan modern.

#### 3. Halaman Pencarian: Ganti Tombol Mic Menjadi Tombol Back
- **Masalah saat ini**: Di bagian kiri atas bilah pencarian (`SearchFragment` / Search screen), terdapat tombol mikrofon (voice search) di sebelah kolom input `"Cari..."`.
- **Perbaikan yang diminta**:
  - Ubah tombol mikrofon di sisi kiri bilah pencarian menjadi **tombol Kembali (Back)** (`ic_arrow_back` / `Icons.AutoMirrored.Rounded.ArrowBack`) yang berfungsi menutup/kembali dari halaman pencarian (atau membersihkan fokus & kembali ke tab sebelumnya sesuai alur navigasi aplikasi).

#### 4. Proporsi Ukuran Elemen (Header, Tombol, Ikon, & Padding) agar Tidak Kebesaran
- **Masalah saat ini**: Beberapa elemen UI terlihat terlalu besar dan memakan ruang vertikal/horizontal secara berlebihan (contoh: header `"Beranda"` beserta lingkaran tombol search di kanan atas, tombol `"Putar"` pada hero banner, serta padding pada search bar dan bottom navigation).
- **Perbaikan yang diminta**:
  - Perkecil dan rapikan skala dimensi UI agar lebih ringkas, padat, dan proporsional untuk layar mobile:
    - **Header / Top App Bar**: Kurangi tinggi bar dan padding vertikal; buat ukuran teks judul (`"Beranda"`) lebih proporsional (sekitar `18sp–20sp` bold) dan tombol ikon kanan atas sekitar `36dp–40dp` (bukan lingkaran raksasa).
    - **Tombol Aksi & Chip**: Sesuaikan tinggi tombol utama (seperti tombol `"Putar"`) ke kisaran `38dp–42dp` dengan padding horizontal yang pas (`16dp–20dp`), serta chip `"Sumber"` ke tinggi kompak (`30dp–34dp`).
    - **Search Bar & Bottom Bar**: Buat tinggi search bar kompak (`42dp–46dp`) dengan jarak antar elemen yang seimbang, serta pastikan ukuran ikon dan tinggi *bottom navigation bar* ramping dan tidak kebesaran.

---

### Kriteria Penyelesaian & Validasi
1. Pastikan seluruh perubahan tetap kompatibel dengan mode terang (*Light*), mode gelap (*Dark*), serta tata letak Android TV.
2. Pastikan tidak ada regresi fungsi pada pemuatan sumber Beranda, pencarian, pemutaran video, maupun manajemen ekstensi.
3. Jalankan pengujian dan build untuk memverifikasi tidak ada error kompilasi maupun unit test:
   - `bash ./gradlew :library:jvmTest :app:testStableDebugUnitTest`
   - `bash ./gradlew :app:assembleStableRelease :app:assemblePrereleaseRelease`
