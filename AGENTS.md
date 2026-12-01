# Panduan agen untuk MovieRo

## Struktur proyek

- Aplikasi media Android berbasis Kotlin; nama root Gradle `MovieRo`.
- `app/`: aplikasi Android, player, UI XML/ViewBinding dan Compose, serta integrasi Android/TV. Application ID stable: `com.moviro.app`.
- `library/`: API provider/extension, extractor, jaringan, dan model Kotlin Multiplatform. Perubahan API harus mempertahankan kompatibilitas biner extension; package API `com.lagradost.cloudstream3` tetap dipertahankan.
- `shared/`: UI Compose dan state/preference bersama; gunakan dependency yang kompatibel dengan Kotlin Multiplatform di `commonMain`.
- `docs/`: konfigurasi dokumentasi Dokka.
- `desktopApp/`: modul opsional, hanya disertakan jika direktorinya tersedia.
- `gradle/libs.versions.toml`: sumber versi dependency, SDK, toolchain, dan aplikasi. Jangan menyalin versi ke banyak tempat.

## Aturan kontribusi

- Baca `AI-POLICY.md` dan `COMPOSE.md` sebelum mengubah kode. Nyatakan penggunaan AI pada PR/issue dan jalankan pemeriksaan yang relevan sebelum membuat PR.
- Ikuti gaya Kotlin resmi dan pola kode terdekat. Batasi perubahan pada permintaan pengguna; jangan mengubah package, application ID, versi, atau dependency tanpa kebutuhan.
- UI Compose baru mengikuti MVI: state immutable dan callback event. Pertahankan fitur serta dukungan Android TV selama migrasi.
- Jangan memasukkan API khusus Java/Android ke `commonMain`. Gunakan source set platform untuk implementasi khusus.
- Tandai API baru yang belum stabil dengan anotasi `@Prerelease` atau `@InternalAPI` sesuai kontrak library; jangan menghapus pemeriksaan ABI untuk melewati kegagalan.
- Jangan commit keystore, password, token, `local.properties`, APK, atau output build. Jangan mencetak secret maupun base64 keystore ke log.

## Build dan pemeriksaan

Gunakan Gradle Wrapper (`bash ./gradlew` jika bit executable tidak tersedia). Versi wrapper ada di `gradle/wrapper/gradle-wrapper.properties`. CI Android baru memasang JDK 17 dan 21, menjalankan Gradle dengan 21, dan mempertahankan toolchain aplikasi 17. Instal platform Android sesuai `compileSdk` di version catalog.

```bash
# Build lokal tanpa signing, satu APK gabungan seperti konfigurasi upstream.
bash ./gradlew :app:assembleStableRelease :app:assemblePrereleaseRelease

# APK per ABI dan universal untuk kedua flavor.
bash ./gradlew :app:assembleStableRelease :app:assemblePrereleaseRelease \
  -PandroidAbiSplits=true --no-configuration-cache

# Pemeriksaan sesuai area perubahan; pemeriksaan ABI penting untuk API library.
bash ./gradlew :app:testPrereleaseDebugUnitTest :library:jvmTest
bash ./gradlew :library:checkKotlinAbi
bash ./gradlew lint check

# Memerlukan emulator/perangkat Android.
bash ./gradlew :app:connectedPrereleaseDebugAndroidTest
```

Laporkan perintah yang benar-benar dijalankan dan hasilnya. Jika SDK, jaringan, dependency, atau perangkat menghalangi validasi, jelaskan batasannya; jangan menyatakan build sukses tanpa bukti.

## Workflow APK Android

`.github/workflows/android-build.yml` berjalan saat push ke `main`/`master`, tag `v*`, atau melalui **Actions → Android release APKs → Run workflow**. Perubahan Markdown saja pada push dilewati. Tidak bergantung pada GitHub App/keystore upstream dan tidak berjalan pada kode pull request yang tidak dipercaya.

Tambahkan empat repository secret di **Settings → Secrets and variables → Actions**:

| Secret | Isi |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | Seluruh file keystore JKS/PKCS12 yang di-encode base64. |
| `ANDROID_KEY_ALIAS` | Alias private key yang ada di keystore. |
| `ANDROID_KEYSTORE_PASSWORD` | Password keystore. |
| `ANDROID_KEY_PASSWORD` | Password private key pada alias tersebut. |

Contoh membuat nilai base64 di Linux: `base64 -w 0 release.jks > /tmp/release-keystore.base64`. Salin isinya ke secret melalui saluran privat, lalu hapus file sementara. Jangan commit file tersebut.

Keempat secret wajib diisi; workflow gagal bila ada yang kosong atau signing/verifikasi gagal. Gunakan key yang sama untuk pembaruan aplikasi; key berbeda tidak dapat memperbarui instalasi dengan application ID yang sama. Simpan cadangan keystore dan password di luar repository.

Matrix membangun flavor `stable` dan `prerelease` dengan build type `release`. Prerelease memakai suffix application ID `.prerelease` dan versi `-PRE`. Setiap flavor mengunggah APK **arm64-v8a**, **armeabi-v7a**, **x86**, **x86_64**, dan **universal**, ditambah `SHA256SUMS`, sebagai artifact Actions. Nama APK mengikuti `moviro-<flavor>-<abi>-release.apk`. Artifact tersedia pada halaman run; workflow ini tidak mempublikasikan GitHub Release secara otomatis.

ABI split diaktifkan hanya dengan `-PandroidAbiSplits=true` agar workflow upstream yang mengharapkan satu APK tetap kompatibel. Workflow baru membangun APK unsigned lalu menjalankan `zipalign`, `apksigner sign`, verifikasi signature, dan pemeriksaan alignment untuk setiap APK. Keystore hanya didekode di direktori sementara runner dan dihapus dengan `trap`; secret signing tidak diteruskan ke Gradle. Jangan menambahkan fallback debug key atau upload APK unsigned.

Secret integrasi opsional yang dibaca build: `SIMKL_CLIENT_ID`, `SIMKL_CLIENT_SECRET`, `TRAKT_CLIENT_ID`, `MDL_API_KEY`, `MAL_KEY`, dan `ANILIST_KEY`. Fitur integrasi terkait memerlukan konfigurasi valid. Workflow lama `prerelease.yml` dan `build_to_archive.yml` tetap memakai mekanisme signing upstream yang terpisah.
