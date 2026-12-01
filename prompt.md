Sebelum menerapkan perubahan UI apa pun, baca dan ikuti skill oil-ui yang terpasang di workflow Codex ini, serta AGENTS.md, AI-POLICY.md, dan COMPOSE.md di repositori. Adaptasikan panduan oil-ui secara bersih ke Jetpack Compose, Material 3, dan konvensi MVI/proyek yang ada, sambil tetap mempertahankan dukungan Android TV dan fitur yang sudah ada (seperti download, bookmarks/status, history, casting, dan source/provider switching).

Tujuan: Tingkatkan UI/UX menjadi antarmuka dark "chill vibes" yang lebih bersih, ringan, dan modern dengan proporsi lebih rapat dan ruang napas yang lebih lega.

1. Skill, Proporsi & Bentuk ("border/bezel" & bentuk boxy):

· Terapkan design system oil-ui secara setia.
· Rapatkan border yang kebesaran, margin luar, padding card/chip/button, serta tinggi floating/bottom nav/pill sedikit agar ruang layar lebih terpakai dan tidak terlalu berat secara visual.
· Ganti bentuk yang terlalu boxy/kaku dengan corner radius Material 3 yang halus dan modern (misalnya pill/chip, card, dan action control yang lebih lembut) sambil menjaga hierarki visual tetap tegas dan santai.

2. Navigasi & Header Home:

· Hapus item Search khusus dari bottom navigation bar.
· Pindahkan akses Search ke header atas di layar Home.

3. Redesign Layar Search:

· Redesign layar Search agar terlihat modern, bukan kuno/boxy: search input bar yang lebih bersih, filter chip yang dipoles ("Movie", "Seri TV", "Anime", "Drama Asia"), baris riwayat pencarian terbaru yang lebih bersih dengan divider/spacing halus, dan aksi "Hapus riwayat" yang rapi.

4. Layout Layar Library:

· Pertahankan tab filter status ("Sedang Ditonton", "Selesai", "Ditunda", "Dihentikan", "Ingin Ditonton", dll.) di dekat bagian atas area konten Library (di bawah area atas, bukan dipaksakan ke header yang sempit), ringkas dan mudah dipindai secara horizontal.
· Perhalus poster card dan floating/action control (seperti "Urutkan") agar terasa lebih ringan dan sesuai dengan radius serta spacing yang diperbarui.

5. Upgrade Halaman Detail:

· Upgrade layar Detail (tampilan 3 Body Problem) untuk layout yang lebih bersih dan modern serta estetika dark yang chill:
  · Tempatkan tombol/pill source-switcher horizontal dalam satu baris rapi tepat di bawah banner/header agar switching source (misalnya Idlix dan source lainnya) mudah dan langsung terlihat.
  · Poles metadata, sinopsis, genre chip, primary play CTA, kontrol sort/download episode, episode list card, dan status action pill ("Sedang Ditonton") dengan spacing lebih baik, bobot visual lebih ringan, dan sudut yang lebih halus.

6. Pembersihan Kode & Performa / Higiene Ukuran APK:

· Hapus kode UI mati/tidak terpakai, wrapper redundan, dan pola UI berat yang menambah bloat atau memperlambat rendering/build size.
· JANGAN hapus kode fitur fungsional (seperti download manager, playback/extractor, watch status, atau provider logic). Sederhanakan komposisi UI yang berat saja.
· Ikuti aturan AGENTS.md: jaga perubahan tetap sesuai request ini, jangan ubah package name, application ID, atau versi dependency tanpa alasan perlu, jaga commonMain Kotlin Multiplatform tetap bebas dari API khusus Android, dan jangan sentuh/commit secret atau keystore.
· Jalankan Gradle check/test yang relevan sesuai AGENTS.md dan laporkan perintah persis yang dijalankan beserta hasilnya.