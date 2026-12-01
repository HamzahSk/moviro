Perbaiki kegagalan sistemik saat mengunduh dan memuat SELURUH ekstensi/plugin di aplikasi MovieRo (ErrorLoadingException: Unable to load plugin ... di AndroidRepositoryManager.kt:235), termasuk bug tampilan/status yang menampilkan ekstensi seolah-olah sudah terunduh padahal gagal dimuat.

Fakta penting:

· Bug pada tampilan "Terunduh" menipu: secara aktual hampir/seluruh ekstensi mengalami error yang sama seperti Anichin (com.lagradost.cloudstream3.ErrorLoadingException: Unable to load plugin ... pada AndroidRepositoryManager.kt:235).
· Aplikasi utama sudah direbrand ke com.moviro.app (dan .prerelease), sementara package library compatibility com.lagradost.cloudstream3 dipertahankan.

Aturan dan batasan mutlak:

1. JANGAN mengubah applicationId atau namespace aplikasi utama (com.moviro.app / com.moviro.app.prerelease).
2. JANGAN mengubah package library compatibility (com.lagradost.cloudstream3) yang dipakai oleh plugin.
3. JANGAN mewajibkan perubahan pada file ekstensi/repository eksternal (.cs3 / plugins.json).

Tugas untuk Codex:

1. Telusuri AndroidRepositoryManager.kt (terutama sekitar baris 235) beserta class terkait pengunduhan, penyimpanan file .cs3, pembacaan manifest/metadata plugin, dan classloader/instansiasi plugin.
2. Cari tahu penyebab utama mengapa SEMUA plugin gagal di-load setelah rebrand ke com.moviro.app (misalnya: pengecekan package name aplikasi, signature/manifest/metadata di dalam .cs3, PathClassLoader/DexClassLoader parent/context, atau pemanggilan class/resource yang mengacu ke package aplikasi lama).
3. Buat mekanisme kompatibilitas otomatis di dalam aplikasi agar ekstensi bawaan ekosistem CloudStream3 tetap bisa diunduh dan di-load secara otomatis di atas package com.moviro.app tanpa mengubah package aplikasi maupun file ekstensi.
4. Perbaiki juga bug status/tampilan unduhan/plugin agar ekstensi yang gagal diunduh atau gagal di-load TIDAK ditandai atau dihitung sebagai "Terunduh" (dan tampilkan pesan error asli/penyebabnya dengan jelas).
5. Tambahkan unit test untuk memverifikasi alur pemuatan plugin & akurasi status gagal/terunduh.
6. Jalankan validasi:
   · bash ./gradlew :library:jvmTest :app:testStableDebugUnitTest
   · bash ./gradlew :app:assembleStableRelease :app:assemblePrereleaseRelease
     (Hindari :library:checkKotlinAbi karena isu ABI LinkedList pada toolchain/JDK).