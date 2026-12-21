# Hasil pengujian WargaHub P06

**Muhammad Zaini Arsyad · 240104040057 · TI24B**<br>
16 Desember 2026 WITA, waktu pada emulator ditampilkan dalam UTC.<br>
Commit pengujian awal M01–M28 `b643089e25732102380688fcab5695f613f31668`.<br>
APK awal debug 1.0 (1) · `WargaHubP06_Muhammad_Zaini_Arsyad_240104040057_debug.apk` · 18.795.735 byte.<br>
SHA-256 `ab050e3f2d94e29eb4f94161ad7da6a5fd4524b84965fb16e9cd69c7d2a19c62`.

## Lingkup dan keputusan

**Kandidat MVP lokal.** Semua 28 skenario lulus dalam lingkup yang dicatat. Sebanyak 15 tes JVM lulus, ditambah 4 tes UI yang masing-masing lulus pada kedua emulator. Pada [uji teman](uji-teman.md), Nurkholis berhasil membuat, mencari dan membuka laporan ID 7. Ia memberi nilai 5/5 untuk kemudahan dan 5/5 untuk aplikasi. Tidak ada kendala atau permintaan perubahan desain. Tidak ada klaim verifikasi pada ponsel fisik atau seluruh versi Android.

Perangkat utama adalah Pixel 7 virtual Android 17 (API 37, P06_Zaini37). M22 dan satu putaran tes UI menggunakan Pixel 4 virtual Android 11 (API 30, P06_Zaini30). Pengujian mencakup orientasi potret, lanskap, skala huruf 100%, 130% dan 140%. Build memakai Windows, Temurin JDK 17.0.19, Gradle 8.13, AGP 8.13.1, Kotlin 2.2.21, compileSdk serta targetSdk 36, minSdk 26 dan Build Tools 36.0.0.

## APK yang disertakan setelah pembaruan akun

APK debug 1.0 (1) · 18.944.322 byte · SHA-256 `2f7bac5734d1d5c70f4f69b0a5971d034e64ea6d6559d711b8a81066a6d82315`.

Setelah sesi Nurkholis, ketiga akun memakai [email dan sandi khusus proyek Zaini](../README.md#akun-demo). Bukti M01–M28 dan uji teman merekam versi sebelum perubahan tersebut. Build APK aplikasi dan APK pengujian berhasil, 15 tes JVM lulus, dan lint mencatat 0 kesalahan serta 3 peringatan. Pemasangan dengan `adb install -r` di API 37 mempertahankan ID 1, 3, 4 dan 7. Login Nadia berhasil dan [beranda](../screenshots/Verifikasi_ID7.png) serta rincian menampilkan UJI-NURKHOLIS-01 dengan ID 7 dan status BARU. Rangkaian lengkap M01–M28 dan tes instrumentasi tidak diulang setelah pergantian akun.

## Metode dan hasil otomatis pengujian awal

| Pemeriksaan | Hasil | Cakupan |
|---|---|---|
| assembleDebug dan assembleDebugAndroidTest | Berhasil | APK aplikasi, APK tes, skema Room v1 |
| PolicyAndValidationTest | 5/5 lulus | Peran, batas isi dan verifikasi akun |
| RepositoryTest | 6/6 lulus | CRUD, kegagalan akses, konsistensi setelah buka ulang |
| ComposeHostTest | 4/4 lulus | Empat alur UI pada JVM |
| NavigationUiTest, API 30 | 4/4 lulus dalam 26,336 detik | Login salah, empat tab dan logout, CRUD dan validasi |
| NavigationUiTest, API 37 | 4/4 lulus dalam 27,942 detik | Suite yang sama pada Android 17 |
| lintDebug | 0 kesalahan, 3 peringatan | Target SDK, versi core-ktx dan UseKtx |

M01–M15 dijalankan melalui tindakan antarmuka Compose pada emulator memakai [skrip pengambilan bukti](../tools/evidence/Evidence.kt). Tiga rangkaian start, change dan roles lulus satu per satu. Selebihnya memakai ADB, UI Automator, pengaturan Android, TalkBack, pemeriksaan data lokal dan tes kebijakan. Pengujian aplikasi melalui emulator dikendalikan dari komputer. [Bukti teknis](bukti-uji.txt) memisahkan hasil akhir dari kegagalan awal. [Catatan debugging](debugging.md) memuat langkah perbaikan.

Data P06-A-001, P06-A-002 dan P06-B-001 dimasukkan melalui formulir pada perangkat yang sama. ID 4 dibuat pada M19, diikuti perubahan kanal di M21, pengaturan M18 dan Force stop melalui Info aplikasi di M17. Tidak dilakukan Clear storage atau uninstall untuk membuktikan persistensi. M24 dan M27 berbagi percobaan ID 5. Basis data RepositoryTest terpisah dari data demonstrasi.

## Matriks pengujian

| ID | Kondisi | Tindakan | Harapan | Hasil aktual | Status | Bukti |
|---|---|---|---|---|---|---|
| <a id="m01"></a>M01 | Depan dan privasi | Buka aplikasi tanpa sesi, baca privasi, tutup dan tekan Mulai. | Login dapat dibuka tanpa paksaan izin. | Panel privasi menjelaskan simulasi lokal. Tombol Mulai menuju formulir login tanpa permintaan izin. | Lulus | [depan](../screenshots/M01_depan.png) · [privasi](../screenshots/M01_privasi.png) |
| <a id="m02"></a>M02 | Login ditolak | Masukkan email Nadia dengan sandi uji yang salah. | Pesan umum, beranda tidak terbuka. | Pesan meminta pemeriksaan email atau sandi. Pemeriksaan home_title memastikan halaman terlindungi tidak ada. | Lulus | [ditolak](../screenshots/M02_ditolak.png) · [login](../screenshots/M02_login.png) · [log dan tes](bukti-uji.txt) |
| <a id="m03"></a>M03 | Login diterima | Masuk dengan kredensial Nadia. | Identitas dan tab sesuai. | Halo, Nadia disertai empat tab. Gambar pertama menangkap fase memuat. Gambar ringkasan diambil saat login berikutnya setelah ID 1 selesai. | Lulus | [beranda](../screenshots/M03_beranda.png) · [ringkasan](../screenshots/M03_ringkasan.png) · [M04](#m04) |
| <a id="m04"></a>M04 | Navigasi | Buka Layanan, panduan, Akun, Beranda, dan Laporan. | Tab dan dialog mudah dibuka serta ditutup. | Panduan dapat ditutup. Tab tampil satu kali dan identitas akun sesuai. | Lulus | [akun](../screenshots/M04_akun.png) · [layanan](../screenshots/M04_layanan.png) · [panduan](../screenshots/M04_panduan.png) · [M03](#m03) · [M05](#m05) |
| <a id="m05"></a>M05 | Basis data kosong | Buka tab Laporan sebelum membuat data. | Aksi tambah tersedia dan kondisi kosong berbeda dari gagal. | Pesan Belum ada laporan beserta tombol Tambah Laporan muncul. | Lulus | [kosong](../screenshots/M05_kosong.png) |
| <a id="m06"></a>M06 | Batas formulir | Kirim Abcd, tanpa kategori, lokasi AB dan deskripsi 1234567890123456789. | Keempat isian ditolak tanpa menambah data. | Pesan validasi muncul. Masukan dipertahankan dan pembacaan Repository menghasilkan daftar kosong. | Lulus | [validasi](../screenshots/M06_validasi.png) · [log dan tes](bukti-uji.txt) |
| <a id="m07"></a>M07 | Dua laporan baru | Nadia mengisi P06-A-001 di Gang Melati dan P06-A-002 di Blok Cempaka, kategori Jalan. | Setiap formulir menghasilkan ID sendiri. | Room menghasilkan ID 1 dan 2. Urutan daftar 2 lalu 1. | Lulus | [dua](../screenshots/M07_dua.png) · [form](../screenshots/M07_form.png) |
| <a id="m08"></a>M08 | Pencarian | Gunakan Melati dan filter BARU lalu reset. | Hanya laporan yang cocok muncul. Reset memulihkan daftar. | ID 1 terlihat sendiri. ID 2 dan 1 kembali setelah reset. | Lulus | [filter](../screenshots/M08_filter.png) · [reset](../screenshots/M08_reset.png) |
| <a id="m09"></a>M09 | Ubah isi | Buka ID 1, ubah judul menjadi P06-A-001 revisi dan simpan. | ID dan waktu tetap, jumlah dua. | ID 1 tetap memakai createdAt 1797401803876. Judul di rincian berubah dan jumlah tetap dua. | Lulus | [awal](../screenshots/M09_awal.png) · [ubah](../screenshots/M09_ubah.png) · [log dan tes](bukti-uji.txt) |
| <a id="m10"></a>M10 | Batal hapus | Pilih Hapus laporan untuk ID 2 dan batalkan. | Dua laporan bertahan. | Rincian ID 2 tetap tampil dan pemeriksaan jumlah menghasilkan dua. | Lulus | [batal](../screenshots/M10_batal.png) · [dialog](../screenshots/M10_dialog.png) · [M09](#m09) · [M11](#m11) |
| <a id="m11"></a>M11 | Konfirmasi hapus | Tampilkan kembali dialog ID 2 lalu setujui. | ID 2 hilang saja. | Aplikasi kembali ke daftar dengan satu baris ID 1. | Lulus | [hapus](../screenshots/M11_hapus.png) |
| <a id="m12"></a>M12 | Pergantian warga | Keluar dari Nadia dan buat P06-B-001 di Taman Biru sebagai Raka. | Raka tidak bisa mengakses data Nadia. | Raka awalnya tidak memiliki laporan, lalu hanya melihat ID 3. RepositoryTest menolak get, forEdit, save dan delete terhadap laporan warga lain. | Lulus | [kosong](../screenshots/M12_kosong.png) · [raka](../screenshots/M12_raka.png) · [M13](#m13) · [log dan tes](bukti-uji.txt) |
| <a id="m13"></a>M13 | Hak petugas | Masuk sebagai petugas dan periksa daftar serta uji tulis langsung. | Baca semua tanpa mengubah isi. | Petugas membaca ID 3 dan 1. Repository menolak tambah, ubah dan hapus oleh petugas serta advance oleh warga. | Lulus | [petugas](../screenshots/M13_petugas.png) · [log dan tes](bukti-uji.txt) |
| <a id="m14"></a>M14 | Tahap tindak lanjut | Majukan status ID 1 dua kali sebagai petugas. | Urutan maju dan berhenti saat selesai. | BARU → DIPROSES → SELESAI. Tombol status hilang pada tahap akhir. Pemanggilan berikutnya ditolak Repository. | Lulus | [baru](../screenshots/M14_baru.png) · [proses](../screenshots/M14_proses.png) · [selesai](../screenshots/M14_selesai.png) · [log dan tes](bukti-uji.txt) |
| <a id="m15"></a>M15 | Pemilik setelah diproses | Nadia masuk dan membuka ID 1. | Dapat dibaca, tidak bisa diubah atau dihapus. | Saat SELESAI, tidak ada aksi ubah dan hapus. Repository menolak kedua aksi sejak DIPROSES dalam tes terpisah. | Lulus | [nadia](../screenshots/M15_nadia.png) · [M14](#m14) · [log dan tes](bukti-uji.txt) |
| <a id="m16"></a>M16 | Keluar | Logout, tekan Back dan jalankan aplikasi kembali. | Sesi lama tidak tersedia. | Sesudah logout dan pada peluncuran berikutnya, halaman awal meminta pengguna masuk. | Lulus | [buka](../screenshots/M16_buka.png) · [keluar](../screenshots/M16_keluar.png) · [log dan tes](bukti-uji.txt) |
| <a id="m17"></a>M17 | Force stop | Selesai menyimpan dan mengatur preferensi, pilih Force stop pada Info aplikasi, buka lagi dan login Nadia. | Autentikasi baru, data dan preferensi tetap. | PID berhenti. Login kembali menampilkan ID 1 SELESAI dan ID 4 BARU dalam tema gelap, urutan lama dahulu. | Lulus | [buka](../screenshots/M17_buka.png) · [pulih](../screenshots/M17_pulih.png) · [M18](#m18) |
| <a id="m18"></a>M18 | Tema dan urutan | Aktifkan tema gelap dan matikan urutan terbaru, putar lalu buka ulang. | Tema dan pilihan urutan pulih. | Daftar menampilkan ID 1 sebelum 4, tetap gelap setelah rotasi dan buka ulang. | Lulus | [pilihan](../screenshots/M18_pilihan.png) · [rotasi](../screenshots/M18_rotasi.png) · [urutan](../screenshots/M18_urutan.png) · [M17](#m17) |
| <a id="m19"></a>M19 | Tunda dan tolak | API 37, pilih Nanti lalu tolak izin Android dan buat P06-A-003 di Sektor Anggrek. | Penolakan tidak menghentikan laporan. | Pemberitahuan nonaktif. Laporan Drainase ID 4 berhasil dibuat dan dibaca. | Lulus | [alasan](../screenshots/M19_alasan.png) · [ditolak](../screenshots/M19_ditolak.png) · [izin](../screenshots/M19_izin.png) · [laporan](../screenshots/M19_laporan.png) · [log dan tes](bukti-uji.txt) |
| <a id="m20"></a>M20 | Izinkan | Setujui permintaan izin dan pilih Uji notifikasi. | Muncul pemberitahuan tanpa data laporan. | Panel menampilkan pesan umum tentang operasi lokal. Tidak ada nama pemilik atau isi laporan. | Lulus | [aktif](../screenshots/M20_aktif.png) · [notifikasi](../screenshots/M20_notifikasi.png) |
| <a id="m21"></a>M21 | Blokir kanal | Blokir Bukti simpan lokal di setelan dan kembali ke Akun. | Kondisi berubah tanpa mematikan fungsi inti. | Notifikasi sistem belum aktif muncul di Akun. Operasi ID 5 tetap berhasil. | Lulus | [blok](../screenshots/M21_blok.png) · [kembali](../screenshots/M21_kembali.png) · [M24](#m24) · [M27](#m27) |
| <a id="m22"></a>M22 | Android 11 | Pada API 30, aktifkan opsi, pilih Lanjutkan dan uji. | Pesan mengikuti izin global dan kanal. | Tanpa dialog izin runtime, muncul pesan Operasi lokal selesai. Buka aplikasi untuk memeriksa. | Lulus | [notifikasi api30](../screenshots/M22_notifikasi_api30.png) · [pilihan api30](../screenshots/M22_pilihan_api30.png) |
| <a id="m23"></a>M23 | Draf dan keyboard | Isi P06-DRAF-01, Lampu, Block Dahlia. Putar layar, gunakan huruf 140% dan keyboard. | Draf bertahan, kontrol terjangkau. | Setelah kembali ke potret, isian tetap lengkap. Form dapat digulir sampai ke tombol simpan saat keyboard tampil. | Lulus | [besar](../screenshots/M23_besar.png) · [keyboard](../screenshots/M23_keyboard.png) · [landscape](../screenshots/M23_landscape.png) |
| <a id="m24"></a>M24 | Ketukan ganda | Ketuk cepat dua kali pada simpan, persetujuan hapus dan perubahan status. | Operasi tidak menghasilkan data ganda. | ID 5 dibuat satu kali lalu dihapus satu kali. ID 4 berubah satu tahap menjadi DIPROSES. Saat pasti nilai busy berubah tidak diukur. | Lulus | [hapus](../screenshots/M24_hapus.png) · [simpan](../screenshots/M24_simpan.png) · [status](../screenshots/M24_status.png) · [log dan tes](bukti-uji.txt) |
| <a id="m25"></a>M25 | ID tidak sah | Jalankan get, forEdit dan save untuk −99 serta ID warga lain. | Akses ditolak tanpa membuat pengganti. | RepositoryTest menerima AccessDenied untuk ID negatif dan ID lintas pemilik. Tes penolakan lulus. | Lulus | [log dan tes](bukti-uji.txt) |
| <a id="m26"></a>M26 | Privasi | Baca manifest, log aplikasi, isi preferensi dan pesan notifikasi. | Izin minimum serta tidak ada sesi, sandi atau konten laporan di bukti ini. | Manifest sumber meminta POST_NOTIFICATIONS dan menonaktifkan backup. Tiga preferensi berupa boolean. Log bertag aplikasi berisi kode peristiwa. Pesan umum. | Lulus | [M20](#m20) · [log dan tes](bukti-uji.txt) |
| <a id="m27"></a>M27 | Tanpa internet | Aktifkan mode pesawat sebelum masuk, buka empat tab, lakukan CRUD dan lanjutkan status lewat petugas. | Fungsi utama tersedia luring. | Nadia membuat, membaca, mengubah dan menghapus ID 5. Petugas memajukan ID 4. Tidak ada jaringan utama saat percobaan. | Lulus | [Akun](../screenshots/M27_Akun.png) · [beranda](../screenshots/M27_beranda.png) · [Laporan](../screenshots/M27_Laporan.png) · [Layanan](../screenshots/M27_Layanan.png) · [ubah](../screenshots/M27_ubah.png) · [M24](#m24) |
| <a id="m28"></a>M28 | Aksesibilitas | Aktifkan TalkBack, baca label dan urutan fokus. Periksa kedua tema dan skala teks besar. | Label, status, dan fokus dapat dikenali. | Teks ucapan dan kotak fokus TalkBack menunjukkan kontrol serta urutan tab. Laporan, Layanan dan Akun terbaca sebagai tab 2–4. Kartu ID 4 membacakan DIPROSES. Tema terang, tema gelap serta teks besar diperiksa pada emulator. | Lulus | [akun](../screenshots/M28_akun.png) · [beranda](../screenshots/M28_beranda.png) · [fokus besar](../screenshots/M28_fokus_besar.png) · [kartu](../screenshots/M28_kartu.png) · [laporan](../screenshots/M28_laporan.png) · [layanan](../screenshots/M28_layanan.png) · [status](../screenshots/M28_status.png) · [tombol](../screenshots/M28_tombol.png) · [M23](#m23) |

## Mengulangi pengujian secara terpisah

Gunakan emulator uji khusus. Hindari menjalankan rangkaian pembuatan bukti pada perangkat yang berisi laporan yang harus dipertahankan. Skrip mengandalkan urutan data dan menghapus laporan uji kedua setelah konfirmasi.

Untuk suite reguler, jalankan perintah berikut setelah aplikasi debug dipasang. SERIAL diisi dengan ID perangkat dari adb devices.

```powershell
.\gradlew.bat assembleDebugAndroidTest
adb -s SERIAL install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb -s SERIAL shell am instrument -w -e class id.antasari.p06.wargahub.NavigationUiTest id.antasari.p06.wargahub.test/androidx.test.runner.AndroidJUnitRunner
```

Untuk mengulang pengambilan bukti M01–M15, gunakan instalasi terpisah yang belum memiliki laporan. Tambahkan driver Compose hanya pada APK tes dengan skrip Gradle berikut. Nama metode dijalankan berurutan pada emulator yang sama. Skrip menyimpan PNG di direktori files privat aplikasi debug.

```powershell
.\gradlew.bat -I tools/evidence.gradle assembleDebugAndroidTest
adb -s SERIAL install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
foreach ($step in 'start','change','roles') {
    adb -s SERIAL shell am instrument -w -e class "id.antasari.p06.wargahub.Evidence#$step" id.antasari.p06.wargahub.test/androidx.test.runner.AndroidJUnitRunner
}
adb -s SERIAL shell run-as id.antasari.p06.wargahub ls files
```

Driver tambahan tidak disertakan pada APK aplikasi dan tidak dijalankan oleh suite reguler. Bukti pengaturan sistem, notifikasi dan TalkBack diperoleh dari sesi ADB terpisah.
