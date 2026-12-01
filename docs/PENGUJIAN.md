# Hasil pengujian QuisIn

**Tanggal pengujian** 30 November 2026 (WIB)  
**Lingkungan** Linux Debian 13 x86-64, desktop virtual X11 1280 × 900, Eclipse Temurin JDK 27.0.1.1+4, Maven Wrapper 3.3.4, Maven 3.9.11, FlatLaf 3.6.2.  
**Build** `./mvnw clean verify` berhasil dan diulang menggunakan mode Maven offline setelah dependensi tersedia. Kompilasi memakai `--release 17`. Berkas class aplikasi memiliki major version 61.

## Hasil

Sebanyak **14 kasus JUnit** dijalankan dengan **0 gagal, 0 error, 0 dilewati**. Sebelas kasus memeriksa model dan aturan permainan, termasuk enam nilai batas untuk jumlah jawaban benar. Tiga kasus mengoperasikan kontrol Swing nyata pada Event Dispatch Thread, termasuk tombol, pilihan, dan dialog. Satu alur Swing mencakup seluruh 18 skenario Black Box di bawah. Jumlah kasus JUnit dan jumlah skenario laporan menggunakan satuan penghitungan yang berbeda.

| No. | Skenario dan tindakan | Hasil aktual | Status |
|---|---|---|---|
| 1 | Tekan Mulai bermain dengan nama kosong. | Pesan validasi 1–30 karakter muncul pada form. | Lulus |
| 2 | Masukkan nama Nara dan mulai. | Dashboard menampilkan sapaan untuk Nara. | Lulus |
| 3 | Buka soal lalu periksa kontrol sebelum memilih. | Konfirmasi dan Lanjut nonaktif. | Lulus |
| 4 | Pilih jawaban yang sesuai kunci dan konfirmasi. | Umpan balik benar muncul. Skor percobaan bertambah 10. | Lulus |
| 5 | Pilih pengecoh dan konfirmasi. | Kunci jawaban tampil. Uji nilai batas mengonfirmasi jawaban salah menghasilkan 0 poin. | Lulus |
| 6 | Coba konfirmasi dua kali dan ubah pilihan yang terkunci. | Jawaban awal bertahan, satu jawaban benar menghasilkan 10 poin. | Lulus |
| 7 | Selesaikan lima soal dengan tiga benar. | Hasil menunjukkan lulus dan 30 poin. Level berikutnya dapat dimainkan. | Lulus |
| 8 | Selesaikan Easy 1 dengan dua benar. | Hasil gagal menampilkan skor percobaan 20 dan total 0. | Lulus |
| 9 | Tekan Coba lagi pada level gagal. | Kembali ke soal 1, pilihan kosong, jumlah benar dan skor percobaan kembali nol. | Lulus |
| 10 | Selesaikan semua level hingga Hard 3. | Ringkasan menyatakan seluruh level selesai dan menampilkan 9/9 level. | Lulus |
| 11 | Periksa Easy 2 dan Medium 1 di dashboard awal. | Tombol terkunci. Percobaan memulai level terkunci dari logika permainan juga ditolak. | Lulus |
| 12 | Lulus Easy 3 dan kembali ke dashboard. | Medium 1 dapat dipilih. | Lulus |
| 13 | Lulus Medium 3 dan kembali ke dashboard. | Hard 1 dapat dipilih. | Lulus |
| 14 | Ganti tema sesudah memilih, kemudian sesudah konfirmasi. | Pilihan, umpan balik, nomor soal, dan status Lanjut bertahan. | Lulus |
| 15 | Tekan Bermain kembali dan mulai sesi baru. | Total menjadi 0, dan Easy 1 dapat dimainkan lagi. | Lulus |
| 16 | Jawab benar pada 45 soal di sembilan level. | Ringkasan akhir menampilkan 450/450 poin. | Lulus |
| 17 | Lulus satu level, lanjut ke level berikutnya lalu gagal atau ulangi. | Total tetap berasal dari kelulusan yang sah. Level selesai terkunci untuk dimainkan ulang. Contoh uji logika menghasilkan 40 → 40 → 90. | Lulus |
| 18 | Akhiri dari hasil gagal atau konfirmasikan Keluar di tengah kuis. | Ringkasan menampilkan “Permainan diakhiri”. Setelah satu level lulus, jumlahnya 1/9. Percobaan pertama yang dihentikan menampilkan 0/9 dan 0 poin. | Lulus |

Uji tambahan untuk navigasi dashboard memeriksa pilihan yang belum dan sudah dikonfirmasi, penggunaan kedua tombol untuk melanjutkan level, pengulangan setelah gagal, serta skor setelah kembali dari ringkasan. Pada sesi dengan sembilan level lulus, dashboard menampilkan 450 poin dan dapat membuka kembali ringkasan akhir.

## Bukti dan cara mengulang

- `src/test/java/com/quisin/logic/GameKuisTest.java` menguji aturan secara terpisah dari GUI.
- `src/test/java/com/quisin/ui/AlurSwingTest.java` menjalankan kuis melalui komponen GUI. Salah satu pengujian berjalan pada ukuran jendela minimum 820 × 580 dan memeriksa tindakan membatalkan keluar, membatalkan penutupan jendela, lalu mengakhiri sesi.
- Folder `docs/tampilan/` memuat tujuh gambar hasil render komponen aplikasi saat pengujian aktual. Pengujian ulang membuat gambar baru di `target/bukti-gui/`. Isi soal dan posisi opsi dapat berbeda karena diacak.
- Perintah pengulangan pada Windows adalah `.\mvnw.cmd clean verify` dari folder yang memuat `pom.xml`. Ringkasan JUnit tersedia di `target/surefire-reports/`. Pada sistem tanpa display grafis, ketiga tes Swing ditandai dilewati.
- JAR distribusi diluncurkan sebagai proses Java tersendiri dari folder kosong menggunakan JDK 27, tanpa source, Maven, atau aset eksternal. Saat uji ini, pengaturan proxy jaringan JVM diarahkan ke port lokal yang tidak melayani permintaan.
- Pratinjau dan pengujian dilakukan pada Linux. Pengoperasian VS Code dan tampilan asli Windows, hasil suara melalui speaker fisik, serta eksekusi langsung pada runtime Java 17 masih belum diuji. Target bytecode dan kompilasi Java 17 telah diperiksa. Beberapa komponen internal Maven 3.9.11 mencetak peringatan deprekasi pada JDK 27 selama build. Build dan seluruh tes tetap berhasil.
