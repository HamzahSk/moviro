# Perbaikan Bug Streaming Stuck ("Loading stream...") & Error Download ("Error occurred when writing to the file...") di MovieRo

Perbaiki dua bug utama pada aplikasi **MovieRo** (`com.moviro.app`) yang terlihat di halaman detail film/media:

1. **Streaming muter terus / stuck di `"Loading stream..."`:**
   - Saat pengguna membuka halaman detail atau menekan **Putar Film**, player tertanam (`ResultTrailerPlayer` / alur pemutaran di `ResultFragmentPhone` & `ResultViewModel2`) sering tertahan di status `"Loading stream..."` dan tidak kunjung memutar video padahal sumber/link streaming tersedia.
2. **Fitur Unduh gagal dengan pesan error:**
   - Saat menekan tombol **Unduh**, muncul pesan error:
     `"Error occurred when writing to the file. Try setting a new download directory."`

---

## Langkah Investigasi & Perbaikan Wajib

1. **Telusuri & Perbaiki Bug Streaming (`Loading stream...`):**
   - Periksa alur ekstraksi stream, pemuatan link/mirror, state loading/error, serta integrasi player di `ResultTrailerPlayer.kt`, `ResultFragmentPhone.kt`, `ResultViewModel2.kt`, dan komponen pemutar terkait.
   - Pastikan indikator `"Loading stream..."` tidak menggantung selamanya saat ekstraksi gagal, timeout, kosong, atau saat pindah mirror/sumber (seperti LK21 / Anichin / MovieBox).
   - Pastikan fallback mirror otomatis berjalan dengan baik, status error/kosong ditangani jelas jika semua sumber gagal, dan pemutaran berjalan lancar saat link valid ditemukan.

2. **Telusuri & Perbaiki Bug Download (`Error occurred when writing to the file. Try setting a new download directory.`):**
   - Cari asal pesan `"Error occurred when writing to the file. Try setting a new download directory."` (dan string terkaitnya) di seluruh codebase.
   - Periksa penanganan direktori unduhan, izin penyimpanan / SAF (`Uri` / `DocumentFile` / `File` / `MediaStore` / scoped storage), inisialisasi folder default bila direktori belum diatur atau tidak dapat ditulis, serta fallback direktori yang valid di Android.
   - Pastikan pengguna tidak langsung gagal mengunduh akibat direktori tujuan belum terkonfigurasi atau tidak bisa ditulis—tangani inisialisasi/fallback direktori dengan aman dan beri pesan error yang informatif jika memang gagal menulis file.

3. **Jaga Aturan Proyek & UI (`AGENTS.md`):**
   - Ikuti aturan pada `AGENTS.md`: jangan ubah `applicationId` (`com.moviro.app`), package `com.lagradost.cloudstream3`, versi dependency, atau konfigurasi signing/keystore.
   - Pertahankan tata letak halaman detail yang sudah ada (player di bagian atas, info & aksi, tombol Putar Film & Unduh, serta saran film).

4. **Wajib Jalankan Validasi & Laporkan Hasil:**
   - Jalankan pemeriksaan dan build yang relevan menggunakan Gradle Wrapper (`bash ./gradlew ...`), misalnya:
     ```bash
     bash ./gradlew :app:compileStableDebugKotlin :app:testStableDebugUnitTest :app:assembleStableRelease
     ```
   - Perbaiki seluruh error kompilasi atau tes yang muncul hingga lulus.
   - Laporkan file yang diubah, akar masalah kedua bug, solusi yang diterapkan, serta perintah Gradle yang dijalankan beserta hasilnya.
