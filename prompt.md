Perbaiki struktur halaman Detail di aplikasi MovieRo (com.moviro.app) karena pada build terbaru tampilan halaman Detail masih mempertahankan tata letak lama (banner gambar di atas, deskripsi, tombol Putar Film & Unduh di bawah) dan belum menempatkan Player di bagian paling atas sesuai referensi tata letak.

Fokus perbaikan halaman Detail (ponsel):
1. Paling atas — Embedded/Top Player:
   - Letakkan komponen Player langsung di bagian paling atas halaman Detail (menggantikan posisi banner gambar statis di atas), lengkap dengan kontrol dasar/aksi player (play/pause, seek/durasi, fullscreen/orientasi, episode/sumber jika tersedia) dan integrasi pemutaran media yang benar-benar berfungsi.
   - Pastikan ketika membuka halaman Detail atau memilih episode/sumber, player di bagian atas siap/memuat stream atau fallback yang aman tanpa crash jika stream belum tersedia.
2. Bagian tengah — Info & Aksi:
   - Di bawah area Player, tampilkan Info item (judul, rating/tahun/metadata, sinopsis ringkas, pemilih sumber/episode jika relevan, serta tombol aksi seperti watchlist/bookmark, share, unduh) dengan tata letak yang rapi dan proporsional.
3. Bagian bawah — Suggestion Film:
   - Di bawah bagian Info, tampilkan daftar Suggestion film / rekomendasi terkait yang dapat digulir dan diklik untuk membuka halaman Detail item rekomendasi tersebut.
4. Periksa fragment/activity/layout yang benar:
   - Telusuri seluruh implementasi halaman Detail (ResultFragment / detail layout XML atau Compose) agar perubahan benar-benar diterapkan pada screen Detail yang aktif dipakai di aplikasi.

Aturan & Validasi (AGENTS.md):
- Jangan mengubah applicationId (com.moviro.app / .prerelease) atau package library com.lagradost.cloudstream3.
- Pertahankan fitur yang sudah ada (pemilihan sumber, episode, bookmark/watchlist, unduh) serta dukungan TV/D-pad.
- Jangan menyentuh keystore, signing config, atau secret.
- Jalankan :library:jvmTest, :app:testStableDebugUnitTest, :app:assembleStableRelease, dan :app:assemblePrereleaseRelease (hindari :library:checkKotlinAbi), lalu jelaskan secara spesifik file mana yang diubah dan bagaimana susunan 3 bagian (Player -> Info -> Suggestion Film) dibentuk.
