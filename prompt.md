Perbarui UI/UX aplikasi MovieRo (com.moviro.app) pada tiga area berikut berdasarkan tangkapan layar dan referensi tata letak:

Catatan penting penggunaan skill:

· Cek dan gunakan skill relevan yang tersedia di environment Codex (termasuk skill UI seperti oil-ui jika sudah terpasang di workflow codex.yml, serta baca AGENTS.md, AI-POLICY.md, dan COMPOSE.md sebelum mengubah kode).

1. Halaman Beranda — Banner/Hero Suggestions (seperti tampilan "Nine to Six"):
   · Hapus tombol aksi Putar, + (Tidak Ada), dan Info dari bagian suggestions/hero di Beranda.
   · Rancang ulang tampilan suggestions/hero di Beranda agar lebih bersih, modern, dan menarik secara visual (dengan tetap menjaga keterbacaan judul/metadata ringkas).
   · Pastikan ketika area suggestions/hero di Beranda ditekan/diklik, pengguna langsung diarahkan ke halaman Detail item tersebut.
2. Halaman Pencarian (seperti tampilan pencarian "hexed"):
   · Hapus tombol mikrofon (mic) di bar pencarian.
   · Ganti posisinya dengan tombol Back (kembali) yang berfungsi navigasi mundur dengan baik.
3. Halaman Detail — Tata Letak Referensi Player + Info + Suggestion Film:
   · Ubah struktur halaman Detail agar mengikuti pola vertikal:
     · Paling atas: area Player (seperti referensi player di bagian atas).
     · Bagian tengah: Info film/serial (judul, rating/metadata, sinopsis, aksi seperti watchlist/unduh/episode/sumber yang tetap berfungsi).
     · Paling bawah: bagian Suggestion film / rekomendasi terkait yang bisa ditelusuri dan diklik untuk membuka detail item rekomendasi tersebut.

Aturan dan validasi (AGENTS.md):

· Jangan mengubah applicationId (com.moviro.app / .prerelease) atau package library com.lagradost.cloudstream3.
· Pertahankan fitur inti, dukungan Android TV / navigasi D-pad, serta pola arsitektur (MVI untuk UI Compose baru).
· Jangan menyentuh keystore, signing config, atau secret.
· Jalankan validasi yang relevan dan laporkan hasilnya (misalnya :library:jvmTest :app:testStableDebugUnitTest dan :app:assembleStableRelease :app:assemblePrereleaseRelease, tanpa menjalankan :library:checkKotlinAbi karena isu ABI LinkedList pada toolchain/JDK).