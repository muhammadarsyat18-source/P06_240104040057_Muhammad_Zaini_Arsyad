# Catatan debugging dan kegunaan

Muhammad Zaini Arsyad · 240104040057 · TI24B · 16 Desember 2026

[Bukti uji dan log](bukti-uji.txt) · [Matriks pengujian](hasil-uji.md)

## 1. Kesalahan batas validasi yang disengaja

**Reproduksi.** Di [Models.kt](../app/src/main/java/id/antasari/p06/wargahub/domain/Models.kt), batas judul setelah trim diubah sementara dari `5..100` ke `4..100`. Perintah berikut memeriksa aturan tersebut.

```powershell
.\gradlew.bat testDebugUnitTest --tests "*PolicyAndValidationTest.validationBoundaries"
```

**Harapan dan gejala.** Empat karakter harus ditolak. Pada versi eksperimen, tes validationBoundaries gagal dengan AssertionError di PolicyAndValidationTest.kt baris 34. Kompilasi telah selesai sebelum assertion dijalankan.

**Penyebab dan pemulihan.** Rentang Kotlin mencakup kedua batas. Empat karakter menjadi sah ketika nilai awal ditetapkan ke 4. Batas dipulihkan ke 5. Seluruh 15 tes JVM kemudian berhasil. [M06](../screenshots/M06_validasi.png) menunjukkan pesan judul minimal lima karakter. Pengujian juga memeriksa bahwa daftar tetap kosong.

## 2. Pemeriksaan kebijakan sebelum penyimpanan

Pada API 37, debugger JDB dihubungkan ke proses APK debug. Saat Nadia menyimpan P06-A-003, breakpoint di [ReportRepository.save](../app/src/main/java/id/antasari/p06/wargahub/data/ReportRepository.kt#L30) menunjukkan ID permintaan 0, pengguna warga-a dan peran WARGA. Langkah berikutnya mencapai baris 31 untuk dao.insert. Dengan demikian pemeriksaan canCreate mengizinkan operasi. Setelah dilanjutkan, [laporan Drainase memperoleh ID 4](../screenshots/M19_laporan.png) saat izin notifikasi masih ditolak.

ID permintaan 0 memilih alur tambah. ID 4 merupakan hasil penyimpanan yang digunakan untuk membuka laporan di kemudian hari. Akses penulisan tetap bergantung pada sesi dan kebijakan Repository.

## 3. Tes gagal saat membuka kartu setelah menyimpan

**Gejala.** Pada tes createEditDeleteThroughUi, data sudah tersimpan tetapi tes menunggu detail_title lebih dari 15 detik. Jejak JVM menunjuk ke ComposeHostTest.kt baris 80 dan hasil instrumentasi API 30 ke NavigationUiTest.kt baris 87 pada versi awal. Keduanya menunggu rincian setelah ketukan pertama pada kartu. Tiga tes antarmuka lain di API 30 berhasil.

**Pemeriksaan.** Mengubah cara menekan tombol simpan di JVM saja tidak menyelesaikan masalah. Pada tampilan ringkasan yang lebih tinggi, kartu pertama berada dekat bagian bawah. Ketukan bisa bertepatan dengan pesan sementara “Laporan tersimpan pada perangkat.” Saat itu tes baru menunggu hilangnya pesan sesudah mencoba membuka rincian.

**Perubahan dan verifikasi.** Kedua tes kini menunggu hilangnya pesan sebelum menggulir ke kartu, memeriksa visibilitas kartu, lalu mengetuknya. Pemeriksaan ID, judul baru dan penghapusan tetap berjalan. Batas waktu tidak ditambah. Setelah perubahan, empat tes Compose pada JVM dan keempat tes instrumentasi pada masing-masing emulator Android 11 dan 17 lulus.

## 4. Pencarian dengan satu hasil

Pada rancangan acuan, aksi reset hanya tersedia ketika tidak ada hasil. Pengguna yang masih melihat satu kartu harus menghapus teks dan membatalkan filter secara terpisah.

[ReportsScreen.kt](../app/src/main/java/id/antasari/p06/wargahub/ui/ReportsScreen.kt) kini menampilkan **Reset pencarian dan filter** setiap ada kriteria aktif. Ikon silang hanya membersihkan teks. Saat kata Melati dan filter BARU digunakan, [ID 1 menjadi satu-satunya hasil](../screenshots/M08_filter.png). Satu ketukan reset [mengembalikan kedua kartu](../screenshots/M08_reset.png) termasuk ID 2. Perubahan ini hanya menyentuh tampilan.

Temuan ini berasal dari pemeriksaan internal. [Sesi Nurkholis](uji-teman.md) mempunyai lembar pengamatan tersendiri.

## 5. Pemeriksaan teknis

Kompilasi awal komponen grafik gagal karena Status belum diimpor di Atlas.kt. Impor model domain ditambahkan sesuai paket proyek dan build berhasil. Lint melaporkan 0 kesalahan dan 3 peringatan pada pemeriksaan akhir. Target SDK dan core-ktx dipertahankan sesuai acuan. Preferences masih memakai commit di Dispatchers.IO agar hasil boolean penulisan dapat diperiksa. Peringatan tidak ditekan secara global.

Pemeriksaan tampilan menggunakan hierarki semantik Compose, UI Automator, dan tangkapan layar saat aplikasi berjalan. Tidak ada rekaman dari Android Studio Layout Inspector.
