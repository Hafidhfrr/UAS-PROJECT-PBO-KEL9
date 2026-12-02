# QuisIn

Game kuis pengetahuan umum untuk Project UAS Pemrograman Berorientasi Objek, Kelompok 9, Jurusan Informatika FMIPA Universitas Syiah Kuala. Aplikasi desktop ini dimainkan satu orang, menggunakan Java Swing, FlatLaf dan font Rubik. Nama, jawaban, dan skor disimpan di memori selama sesi.

## Memainkan JAR di Windows

1. Ekstrak ZIP. Buka folder **QuisIn**, yang berisi `pom.xml`, `mvnw.cmd`, dan folder `dist`.
2. Buka terminal PowerShell pada folder tersebut. Gunakan `java -version` untuk memeriksa bahwa Java yang dipakai adalah JDK 27 yang sudah terpasang.
3. Jalankan perintah berikut. JAR distribusi sudah mencakup FlatLaf, seluruh soal, font, dan efek suara sehingga dapat dimainkan offline.

```powershell
java -jar .\dist\QuisIn.jar
```

## Membuka source di Visual Studio Code

1. Pilih **File > Open Folder** dan buka folder **QuisIn** yang berisi `pom.xml`. Gunakan **Extension Pack for Java** untuk dukungan editor dan Maven.
2. Jika VS Code meminta runtime, arahkan **Java: Configure Java Runtime** ke lokasi JDK 27 Anda. Pastikan terminal menggunakan JDK yang sama dengan memeriksa hasil `.\mvnw.cmd -version`.
3. Di terminal PowerShell, bangun aplikasi dari source.

```powershell
.\mvnw.cmd clean verify
java -jar .\target\QuisIn.jar
```

Anda juga dapat membuka `src/main/java/com/quisin/Main.java` dan memilih **Run** setelah VS Code selesai mengimpor project Maven. Di Linux atau macOS, gunakan `./mvnw clean verify` dan `java -jar target/QuisIn.jar`.

Wrapper membawa konfigurasi Maven 3.9.11. Build pertama perlu internet untuk distribusi Maven, plugin, dan dependensi yang belum tersimpan. Setelah semuanya tersedia, gunakan `.\mvnw.cmd -o clean verify` untuk build offline. `maven.compiler.release=17` membatasi API standar, sintaks, dan bytecode aplikasi ke Java 17. Build dan pengujian paket ini menggunakan JDK 27.

## Cara bermain

1. Isi nama sepanjang 1–30 karakter. Tombol **Mulai bermain** membuka dashboard.
2. Mulai dari Easy Level 1. Mainkan 3 level Easy, lalu 3 Medium, lalu 3 Hard. Masing-masing berisi 5 soal dengan empat pilihan. Setiap kartu menampilkan status level beserta ikonnya.
3. Pilih jawaban lalu tekan **Konfirmasi**. Jawaban terkunci, umpan balik muncul, dan **Lanjut** membuka soal berikutnya. Di soal kelima tekan **Lihat hasil**.
4. Setiap jawaban benar bernilai 10 poin. Minimal 3 benar diperlukan untuk lulus. Poin level yang lulus tercatat satu kali. Jika gagal, **Coba lagi** mengacak ulang soal dan pilihan serta memulai percobaan dari nol. Skor level lain tetap tersimpan.
5. Kelulusan pada level ketiga Easy atau Medium membawa pemain kembali ke dashboard untuk melihat tingkat yang baru terbuka. Lulus Hard Level 3 menampilkan hasil akhir. Skor maksimum adalah 450.
6. **Keluar** selama kuis menawarkan konfirmasi untuk mengakhiri sesi dan melihat hasil sementara. **Bermain kembali** memulai sesi dengan skor nol. Menutup jendela menghapus sesi.
7. **Kembali ke dashboard** selama kuis menyimpan posisi soal dan jawaban dalam sesi. Tekan **Lanjutkan** untuk meneruskan. Dari hasil gagal atau ringkasan sesi yang diakhiri, tombol ini membuka dashboard dengan skor kelulusan sebelumnya. Level yang belum lulus dapat dimulai kembali. Setelah semua level selesai, dashboard menyediakan tombol **Lihat hasil akhir**.
8. **Pengaturan** mengendalikan tema dan suara. Tema juga dapat diganti langsung saat kuis. **Panduan** memuat aturan permainan. Efek suara menggunakan perangkat audio yang tersedia.

## Struktur project

| Lokasi | Tanggung jawab |
|---|---|
| `src/main/java/com/quisin/Main.java` | Menyiapkan tema awal dan membuka jendela di Swing Event Dispatch Thread. |
| `model/` di bawah `com/quisin` | `Pemain`, `Pertanyaan`, `Level`, dan enum `Kesulitan`. |
| `logic/` | `BankSoal` memuat dan memvalidasi soal. `GameKuis` mengelola percobaan, skor, dan transisi sesi. |
| `ui/` | `TampilanKuis`, navigasi CardLayout, halaman, ilustrasi dan komponen Swing. |
| `utils/` | `ThemeManager` mengatur warna/font. `Suara` memutar efek jawaban. |
| `src/main/resources/` | Soal berformat UTF-8, empat bobot Rubik beserta lisensinya, dua efek suara WAV. |
| `src/test/java/` | Uji unit dan alur melalui kontrol Swing. |
| `docs/` | Hasil pengujian, tujuh gambar tampilan aktual, dan lisensi. |
| `dist/QuisIn.jar` | JAR yang dapat langsung dimainkan. Build ulang menghasilkan `target/QuisIn.jar`. |

## Menjelaskan PBO kepada dosen

| Konsep | Bukti dalam source | Contoh saat demo |
|---|---|---|
| Encapsulation | `Pemain.hasilLulus` bersifat private. `catatKelulusan()` memvalidasi jumlah benar, mencatat satu hasil untuk tiap level, dan `hasil()` memberi salinan yang tidak dapat diubah. | Peroleh 40 poin, lalu gagal di level berikutnya. Total tetap 40. |
| Inheritance | `QuizPanel` dan `ResultPanel` mewarisi `HalamanBase`. `DashboardPanel` mewarisinya melalui `SidebarPanel`. | Tunjukkan perilaku tampil bersama dalam `HalamanBase.tampil()` dan sidebar bersama pada tiga panel. |
| Polymorphism | `TampilanKuis` mengakses seluruh halaman sebagai `HalamanBase`. Saat `tampil()` memanggil `muatUlang()`, Java menjalankan implementasi milik panel aktif. | Pindah dari dashboard ke kuis, lalu ke hasil. Ketiganya memakai mekanisme navigasi yang sama. |
| Abstraction | `HalamanBase` mendefinisikan kontrak abstrak `muatUlang()`. `QuizPanel` memanggil `GameKuis.konfirmasiJawaban()` tanpa menghitung skor sendiri. | Telusuri klik **Konfirmasi** dari `QuizPanel` ke logika permainan. |

**Alur yang mudah dipresentasikan.** Mulai dari `Main`, buka `TampilanKuis`, lalu telusuri `QuizPanel` → `GameKuis.konfirmasiJawaban()` → `Pertanyaan.periksa()`. Pada soal terakhir, `GameKuis.lanjutSoal()` memanggil `Pemain.catatKelulusan()` jika pemain lulus. Dashboard dan hasil akhir membaca data yang sama.

## Bank soal dan aset

`src/main/resources/data/soal.txt` berisi 45 baris soal. Kolom kelima memuat kunci dan tiga kolom berikutnya memuat pengecoh. File ini ditujukan untuk pemeliharaan. Di layar pemain, posisi jawaban diacak, dan pemeriksaan memakai isi jawaban. Sumber pengecekan untuk butir sains meliputi [NASA tentang planet](https://science.nasa.gov/solar-system/planets/), [BIPM tentang satuan dasar SI](https://www.bipm.org/en/measurement-units/si-base-units), dan [Royal Society of Chemistry tentang tungsten](https://periodic-table.rsc.org/element/74/tungsten).

Arah visual lavender dan kartu membulat mengadaptasi deskripsi referensi [YumQuiz](https://www.behance.net/gallery/247473437/Interactive-Quiz-App-Design). Ilustrasi kartu dan ikon digambar langsung dengan Java2D. Efek audio berupa nada sintetis lokal. [Rubik](https://github.com/google/fonts/tree/main/ofl/rubik) menggunakan SIL Open Font License 1.1. Empat font statis berasal dari font variabel Rubik. [FlatLaf](https://www.formdev.com/flatlaf/) dan [Maven Wrapper](https://maven.apache.org/tools/wrapper/) menggunakan Apache License 2.0. Lisensi disertakan dalam project.

Lihat [catatan pengujian](docs/PENGUJIAN.md) dan [bukti tampilan](docs/tampilan/) untuk hasil yang sudah diperiksa.
