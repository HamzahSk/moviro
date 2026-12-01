Perbaiki kegagalan kompilasi pada task :shared:compileAndroidMain akibat error Unresolved reference 'generated' dan Unresolved reference 'Res' di module :shared.

Konteks proyek:

· Aplikasi utama sudah direbrand ke com.moviro.app (dengan flavor stable dan prerelease).
· Package library com.lagradost.cloudstream3 tetap dipertahankan untuk kompatibilitas binary extension.
· File yang error saat ini berada di shared/src/commonMain/kotlin/com/lagradost/cloudstream4/... (antara lain compose/Button.kt, compose/Chip.kt, compose/ColorDialog.kt, compose/Dialog.kt, dan theme/Font.kt), serta cek juga seluruh file lain di :shared jika ada referensi serupa.

Tugas yang harus dilakukan:

1. Periksa konfigurasi Compose Multiplatform / resource generation di shared/build.gradle.kts dan gradle/libs.versions.toml (termasuk package Res / generated resources yang dihasilkan oleh Compose Multiplatform).
2. Perbarui import *.generated.* dan referensi Res di seluruh file :shared (baik commonMain, androidMain, maupun source set lain di :shared) agar sesuai dengan package resource yang benar-benar di-generate oleh :shared.
3. Pastikan tidak ada perubahan yang merusak kompatibilitas binary extension (com.lagradost.cloudstream3) maupun identitas aplikasi com.moviro.app.
4. Jalankan validasi build & unit test yang relevan, seperti:
   · bash ./gradlew :shared:compileAndroidMain :library:jvmTest :app:testStableDebugUnitTest
   · bash ./gradlew :app:assembleStableRelease :app:assemblePrereleaseRelease
     (Catatan: hindari :library:checkKotlinAbi karena isu ABI LinkedList pada toolchain/JDK).
5. Laporkan ringkasan file yang diubah serta hasil perintah validasi yang dijalankan.