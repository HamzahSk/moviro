Sebelum melakukan perubahan, baca AGENTS.md, AI-POLICY.md, dan COMPOSE.md di repositori. Jaga perubahan tetap ketat sesuai request ini, ikuti konvensi Kotlin, dan jangan mengubah versi dependency, secret, keystore, atau file build/signing tanpa alasan perlu.

Tujuan: Rebrand aplikasi menjadi MovieRo dengan package com.moviro.app, hapus resource gambar yang tidak terpakai, dan pangkas bahasa UI aplikasi yang tidak terpakai sambil mempertahankan semua bahasa extension dan subtitle.

1. Rebrand Nama & Package Aplikasi (MovieRo / com.moviro.app):

· Ubah nama aplikasi yang ditampilkan menjadi MovieRo di manifest, string/resource, UI Compose/XML, notifikasi, dan metadata aplikasi di mana pun sesuai.
· Ubah package / namespace / applicationId aplikasi menjadi com.moviro.app (dan perbarui path package Kotlin/Android, import, AndroidManifest.xml, build.gradle.kts / gradle/libs.versions.toml / flavor suffix jika berlaku agar semuanya tetap compile dan konsisten).
· Audit semua referensi di app/, shared/, library/ (jika berlaku), test, dan config agar tidak ada yang rusak akibat import package/class atau atribut manifest yang basi. Catatan: di AGENTS.md sebelumnya disebutkan com.lagradost.cloudstream3 sebagai ID lama, jadi perbarui dengan bersih ke com.moviro.app (dan perbarui AGENTS.md / docs hanya jika sesuai dan jelas selaras dengan package/nama baru).

2. Hapus Resource Gambar yang Tidak Terpakai (res):

· Periksa res/drawable*, res/mipmap*, dan resource gambar lain di seluruh modul.
· Hapus file image/drawable/mipmap yang tidak direferensikan oleh kode, layout/drawable/menu/navigation XML, manifest, atau resource Compose.
· Periksa ulang penggunaan dinamis getIdentifier atau reflection sebelum menghapus aset apa pun agar ikon aktif, aset splash/branding, dan drawable UI tidak pernah rusak.

3. Pangkas Bahasa UI Aplikasi yang Tidak Terpakai (Pertahankan Semua Bahasa Extension & Subtitle):

· Bersihkan folder string/resource lokal (values-*) yang tidak terpakai untuk antarmuka aplikasi itu sendiri agar aplikasi hanya menyimpan bahasa UI yang diperlukan (misalnya default/English dan Indonesian—verifikasi dulu folder values-* yang ada dan pertahankan yang diperlukan untuk UI aplikasi tanpa merusak resource fallback default).
· KRITIS: JANGAN hapus atau batasi bahasa yang digunakan untuk extension/provider atau subtitle—semua bahasa extension dan subtitle harus tetap tersedia ("all languages").

4. Verifikasi & Pelaporan:

· Jalankan Gradle build, lint, dan unit/ABI check yang relevan (./gradlew ...) sesuai AGENTS.md dan laporkan perintah persis yang dijalankan beserta hasil pass/fail atau blocker environment/SDK apa pun.