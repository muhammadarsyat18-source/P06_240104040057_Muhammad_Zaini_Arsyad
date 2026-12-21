# Uji teman WargaHub P06

**Pemilik proyek** Muhammad Zaini Arsyad · 240104040057 · TI24B<br>
**Penguji** Nurkholis · 16 Desember 2026 · Emulator P06_Zaini37 (Pixel 7, API 37)<br>
**Hasil** Nurkholis berhasil membuat laporan, mencarinya kembali, dan membuka rincian dengan ID yang sama.

## Skenario dan hasil

Nurkholis diminta melaporkan masalah drainase di lingkungan fiktif, mencari kembali laporan tersebut, lalu memeriksa ID dan statusnya.

| Tahap | Pengamatan | Bukti |
|---|---|---|
| Mengisi formulir | Nurkholis mengisi judul UJI-NURKHOLIS-01, memilih Drainase dan memasukkan lokasi “JL,Tokyo,Gang kopi RT07”. Deskripsi menyebut saluran air di depan taman tersumbat daun sehingga air menggenang ketika hujan. | [Formulir](../screenshots/UT01_form.png) |
| Menyimpan dan mencari | Kata kunci NURKHOLIS dengan filter SEMUA menampilkan satu kartu yang cocok. Kartu memuat ID 7 dan status BARU. | [Hasil pencarian](../screenshots/UT03_cari.png) |
| Membuka rincian | Judul, kategori, lokasi dan deskripsi sesuai isian awal. ID 7 dan status BARU sama dengan yang terlihat pada kartu. | [Rincian](../screenshots/UT04_rincian.png) |

Tidak ada tangkapan layar terpisah tepat setelah menekan Simpan. Hasil pencarian dan rincian menunjukkan bahwa aplikasi menyimpan laporan tersebut.

## Umpan balik Nurkholis

Nurkholis tidak melaporkan kendala. Ia menilai desain dan tombolnya unik serta cocok dipadukan. Ia memberi nilai **5/5 untuk kemudahan penggunaan** dan **5/5 untuk aplikasi secara keseluruhan**. Tidak ada permintaan revisi atau bantuan yang dilaporkan.

Desain dan tombol dipertahankan. Tidak ada revisi antarmuka atau uji ulang oleh Nurkholis. [Catatan debugging](debugging.md) membahas pengujian internal secara terpisah.

## Pemeriksaan teknis setelah sesi

Email dan sandi demo diganti atas permintaan pemilik proyek agar berbeda dari proyek lain. Setelah APK diperbarui, login sebagai Nadia tetap menampilkan [laporan ID 7 di beranda](../screenshots/Verifikasi_ID7.png). Bukti ini berasal dari pemeriksaan teknis sesudah sesi Nurkholis.
