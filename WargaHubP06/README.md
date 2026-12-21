# WargaHub P06

**Muhammad Zaini Arsyad · 240104040057 · TI24B**<br>
Pemrograman Mobile • Praktikum 06 • Muhayat, M.IT • 16 Desember 2026

Aplikasi Android untuk berlatih mencatat masalah lingkungan pada satu perangkat. Warga melihat laporannya sendiri, sementara petugas menindaklanjuti laporan semua warga. Akun, tempat, dan kasus yang digunakan dalam praktikum ini fiktif. Tidak ada pengiriman ke kelurahan.

[Hasil uji](docs/hasil-uji.md) · [Jejak pengujian](docs/bukti-uji.txt) · [Debugging](docs/debugging.md) · [Uji teman](docs/uji-teman.md)

## Tampilan

Ilustrasi peta pada layar depan digambar dengan Canvas di `Atlas.kt`. Jalan, jalur biru, dan penanda kuning merupakan gambar dekoratif. Aplikasi tidak mengakses GPS. Halaman beranda menampilkan jumlah dan proporsi laporan baru, diproses, dan selesai. Angka serta label menyertai warna agar informasi tetap terbaca. Kartu menempatkan ID di atas judul supaya dua kasus dengan judul serupa dapat dibedakan.

| Halaman depan | Grafik beranda | Kartu laporan |
|:---:|:---:|:---:|
| <img src="screenshots/M01_depan.png" width="210" alt="Peta ilustrasi WargaHub"> | <img src="screenshots/M03_ringkasan.png" width="210" alt="Grafik status Nadia"> | <img src="screenshots/M17_pulih.png" width="210" alt="Daftar setelah login ulang"> |

## Menjalankan proyek

Buka folder **WargaHubP06** di Android Studio dengan Gradle JDK 17 dan SDK Platform 36. Jalankan Gradle Sync. Jika menjalankan dari terminal, atur ANDROID_HOME ke folder SDK lokal. Gunakan perintah berikut di root proyek dan ganti SERIAL sesuai hasil adb devices.

```powershell
.\gradlew.bat assembleDebug assembleDebugAndroidTest testDebugUnitTest lintDebug
adb devices
adb -s SERIAL install -r app/build/outputs/apk/debug/app-debug.apk
adb -s SERIAL shell am start -n id.antasari.p06.wargahub/.MainActivity
```

Gunakan emulator khusus proyek ini. Android menganggap dua APK dengan applicationId yang sama sebagai satu aplikasi. Memasang dengan opsi -r pada perangkat yang sudah memuat proyek lain dengan ID sama dapat mengganti aplikasi tersebut dan memakai data lamanya.

| Komponen | Versi atau lokasi |
|---|---|
| Versi aplikasi | Debug 1.0 (1), id.antasari.p06.wargahub |
| Toolchain | Temurin 17, Gradle Wrapper 8.13, AGP 8.13.1, Kotlin 2.2.21, KSP 2.3.12 |
| Antarmuka | Jetpack Compose BOM 2025.10.01, Material 3, Navigation Compose 2.9.5 |
| Penyimpanan | Room 3.0.3, SQLite framework 2.7.1, [skema versi 1](app/schemas/id.antasari.p06.wargahub.data.WargaDatabase/1.json) |
| SDK | Minimum 26, compile dan target 36, Build Tools 36.0.0 |
| Perangkat | AVD P06_Zaini37 (Pixel 7) dan P06_Zaini30 (Pixel 4) |

## Akun demo

Ketiga akun demo proyek Zaini menggunakan sandi `Zaini#062026`. Gunakan akun ini hanya untuk praktikum lokal.

| Akun | Akses |
|---|---|
| nadia@zaini.local | Menambah dan melihat laporan Nadia. Mengubah dan menghapus hanya ketika BARU. |
| raka@zaini.local | Mengelola laporan Raka dengan batas yang sama. |
| petugas@zaini.local | Membaca semua laporan dan memajukan status dari BARU ke DIPROSES, kemudian SELESAI. Tidak dapat membuat, menyunting isi atau menghapus laporan. |

## Alur penggunaan

1. Baca privasi, pilih **Mulai**, lalu masuk dengan akun warga.
2. Periksa ringkasan di **Beranda**. Buat laporan dengan judul 5–100 karakter, kategori, lokasi umum 3–80 karakter dan deskripsi 20–500 karakter. Simpan dan catat ID.
3. Di **Laporan**, cari judul atau lokasi. Ikon silang membersihkan kata pencarian tanpa mengubah filter. Tombol **Reset pencarian dan filter** memulihkan seluruh daftar yang dapat diakses.
4. Buka **Layanan** untuk panduan. Gunakan **Akun** untuk mengatur tema, urutan ID, notifikasi opsional dan keluar.
5. Masuk sebagai petugas. Majukan status satu kali, kemudian masuk lagi dengan akun pembuat laporan untuk memeriksa perubahan hak akses.

## Aliran data dan privasi

**Compose → ViewModel → Repository → DAO → Room.** Form meneruskan perubahan ke FormViewModel. ViewModel menyimpan draf, menampilkan kesalahan dan mencegah operasi kedua ketika masih sibuk. ReportRepository menggunakan sesi dari AuthRepository, mengecek Policy dan memastikan isi valid. DAO membatasi penulisan sesuai ID, pemilik dan status. Room menyimpan baris di wargahub-p06.db. Flow membawa data kembali ke AppViewModel, lalu Compose menampilkan daftar dan ringkasan yang sesuai dengan akun.

**Sesi.** Kredensial demo diverifikasi secara lokal menggunakan PBKDF2. Sesi hanya ada di memori. Logout membersihkan notifikasi dan mengembalikan navigasi ke halaman depan. SharedPreferences menyimpan tema, urutan dan pilihan notifikasi untuk satu perangkat. Pengaturan ini dapat digunakan bersama oleh beberapa akun.

**Izin.** Di API 33 ke atas, permintaan POST_NOTIFICATIONS didahului penjelasan setelah pengguna mengaktifkan pilihan di Akun. Pada Android versi lebih lama, aplikasi memeriksa status sistem dan kanal. Penolakan tidak menghalangi transaksi. Isi notifikasi bersifat umum. Aplikasi tidak meminta akses kamera, lokasi, kontak, penyimpanan umum atau internet.

## Delapan refleksi teknis

1. **Autentikasi, otorisasi, dan izin Android.** Sandi memeriksa akun. Policy menentukan siapa yang boleh memajukan status. Android menentukan apakah pemberitahuan boleh ditampilkan.
2. **Sumber peran.** Peran melekat pada akun hasil verifikasi. Jika berasal dari pilihan login atau preferensi, pengguna dapat menentukan hak aksesnya sendiri.
3. **Perubahan ID pada rute.** Repository mengambil pemilik dan status dari baris yang diminta. Akses ditolak jika ID hilang atau bukan milik warga yang sedang masuk. Hanya ID 0 menandai permintaan tambah.
4. **Sandi dan draf.** Sandi menggunakan remember agar tidak dimasukkan ke state yang dipulihkan Android. Draf berada di ViewModel sehingga rotasi tidak membuang isian.
5. **Siklus hidup.** Rotasi mempertahankan draf. Logout dan penghentian proses mengakhiri sesi, sementara Room dan preferensi bertahan. Clear storage menghapus data aplikasi sehingga tidak dipakai dalam pengujian persistensi.
6. **Notifikasi dan transaksi.** Aplikasi menyimpan laporan terlebih dahulu. Menyatakan operasi gagal karena notifikasi diblokir dapat mendorong pengiriman dua kali.
7. **Konsistensi Material 3.** WargaTheme mengatur tipografi, tema terang dan gelap serta sudut 8, 12 dan 16 dp. Page, Action, ReportCard dan Brand menjaga tata letak, bentuk tombol, kartu dan identitas aplikasi di beberapa layar.
8. **Batas produksi.** Identitas demo dan pemeriksaan lokal hanya sesuai untuk latihan. Layanan nyata memerlukan verifikasi pengguna dan hak akses di server, pengamanan sesi, audit, kebijakan retensi, pemulihan data dan pengujian ponsel fisik. Penyimpanan privat tidak menjamin enkripsi.

## Keputusan

**Kandidat MVP lokal.** Build berhasil. Pada 16 Desember 2026, 28 skenario M01–M28 dan 15 tes JVM lulus. Empat tes UI lulus pada masing-masing emulator API 30 dan API 37. Tersedia 67 tangkapan layar, terdiri dari 63 bukti pengujian awal, tiga bukti uji teman dan satu bukti verifikasi akun baru. Lint mencatat 0 kesalahan dan 3 peringatan. Hasil setiap skenario tersedia dalam [matriks pengujian](docs/hasil-uji.md).

**[Uji teman bersama Nurkholis](docs/uji-teman.md).** Laporan UJI-NURKHOLIS-01 ditemukan kembali dengan ID 7 dan status BARU. Nurkholis memberi nilai 5/5 untuk kemudahan dan 5/5 untuk aplikasi. Ia tidak melaporkan kendala sehingga desain dipertahankan.

**Pembaruan akun demo.** Beberapa gambar pengujian awal menampilkan email lama. Untuk APK dalam paket ini, gunakan [akun demo](#akun-demo) di atas. Build dan 15 tes JVM lulus setelah penggantian kredensial. Login Nadia pada API 37 menampilkan kembali [laporan ID 7](screenshots/Verifikasi_ID7.png).

Proyek mengikuti Modul Praktikum 06 WargaHub dengan Jetpack Compose, khususnya implementasi pada bagian 6, evaluasi pada bagian 8 serta refleksi dan format pengumpulan pada bagian 9–10.
