<div align="center">

# 🎮 QuisIn

### Satu kuis, sembilan level, taklukkan setiap tantangan!

**Game Kuis Pilihan Ganda dengan Level Kesulitan**

[![Java](https://img.shields.io/badge/Java-17%20target-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Swing](https://img.shields.io/badge/Java-Swing-9087E5?style=for-the-badge)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![FlatLaf](https://img.shields.io/badge/UI-FlatLaf-A89AF4?style=for-the-badge)](https://www.formdev.com/flatlaf/)
[![Maven](https://img.shields.io/badge/Build-Maven%20Wrapper-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/wrapper/)

![Platform](https://img.shields.io/badge/Platform-Desktop-454444?style=flat-square)
![Mode](https://img.shields.io/badge/Mode-Offline%20%7C%20Single%20Player-9087E5?style=flat-square)
![Black Box](https://img.shields.io/badge/Black%20Box-20%2F20%20berhasil-238636?style=flat-square)

Project UAS Pemrograman Berorientasi Objek | Kelompok 9 | Universitas Syiah Kuala

[🎯 Tentang](#tentang-quisin) · [✨ Fitur](#fitur-utama) · [🚀 Mulai bermain](#cara-menjalankan) · [🧪 Pengujian](#pengujian) · [👥 Tim](#tim-pengembang)

</div>

---

## Tentang QuisIn

**QuisIn** adalah aplikasi kuis pengetahuan umum berbasis desktop yang dikembangkan menggunakan Java Swing dan FlatLaf. Pemain menyelesaikan level secara bertahap, mengumpulkan skor, dan membuka tantangan berikutnya. Antarmuka bernuansa lavender mendukung tema terang maupun gelap.

Aplikasi ini dikembangkan sebagai project UAS Pemrograman Berorientasi Objek untuk mempraktikkan pengelolaan objek, logika permainan, dan antarmuka desktop dalam satu aplikasi edukatif.

<div align="center">

| 🎯 Tingkat kesulitan | 🏆 Level | 📝 Pertanyaan | ⭐ Skor maksimum |
| :---: | :---: | :---: | :---: |
| **3** | **9** | **45** | **450** |

</div>

## Fitur utama

| Fitur | Deskripsi |
| --- | --- |
| 👤 Identitas pemain | Masukkan nama sebelum memulai permainan. |
| 🏠 Dashboard | Pantau skor total, navigasi, dan status level. |
| 🎯 Kuis bertingkat | Easy, Medium, dan Hard dengan tiga level pada masing-masing kesulitan. |
| 🔒 Pembukaan level | Level berikutnya terbuka setelah level sebelumnya lulus. |
| ⭐ Skor otomatis | Jawaban benar bernilai 10 poin. |
| 📊 Progres kuis | Pantau kemajuan dalam menjawab lima soal per level. |
| 🔁 Coba lagi | Ulangi level yang gagal tanpa kehilangan skor level sebelumnya. |
| 🏁 Hasil permainan | Lihat skor dan status kelulusan maupun hasil akhir. |
| 🌗 Light & Dark Mode | Ganti tema antarmuka tanpa mereset progres. |
| ↩️ Back to Dashboard | Kembali ke dashboard dan lanjutkan kuis dengan progres tersimpan selama sesi. |
| 🎮 Bermain kembali | Mulai sesi permainan baru. |

> [!NOTE]
> QuisIn dimainkan secara offline oleh satu pemain. Aplikasi tidak membutuhkan akun atau database, dan tidak menyimpan riwayat permainan secara permanen.

## Aturan permainan

| Kesulitan | Level | Jumlah soal | Skor maksimum |
| --- | :---: | :---: | ---: |
| 🟢 Easy | 1–3 | 15 | 150 |
| 🟡 Medium | 1–3 | 15 | 150 |
| 🔴 Hard | 1–3 | 15 | 150 |
| **Total** | **9** | **45** | **450** |

- Setiap level terdiri dari **5 pertanyaan**, dengan empat pilihan dan satu jawaban benar.
- Minimal **3 jawaban benar** untuk lulus satu level (30 dari 50 poin).
- Jawaban benar memperoleh **10 poin**, sedangkan jawaban salah memperoleh 0 poin.
- Skor level hanya masuk ke skor total satu kali setelah pemain lulus.
- Apabila gagal, skor percobaan tidak ditambahkan. Pemain dapat mengulang level atau mengakhiri permainan.

<details>
<summary><b>🔓 Lihat urutan pembukaan level</b></summary>

<br>

```mermaid
flowchart LR
    E1[Easy 1] --> E2[Easy 2] --> E3[Easy 3]
    E3 --> M1[Medium 1] --> M2[Medium 2] --> M3[Medium 3]
    M3 --> H1[Hard 1] --> H2[Hard 2] --> H3[Hard 3]
    H3 --> F([Hasil akhir])
    classDef easy fill:#dcfce7,stroke:#16a34a,color:#14532d
    classDef medium fill:#fef3c7,stroke:#d97706,color:#78350f
    classDef hard fill:#fee2e2,stroke:#dc2626,color:#7f1d1d
    classDef finish fill:#ede9fe,stroke:#9087e5,color:#302b48
    class E1,E2,E3 easy
    class M1,M2,M3 medium
    class H1,H2,H3 hard
    class F finish
```

Easy Level 1 terbuka sejak awal. Medium terbuka setelah ketiga level Easy lulus, dan Hard terbuka setelah ketiga level Medium lulus.

</details>

<details>
<summary><b>🧭 Lihat alur permainan</b></summary>

<br>

```mermaid
flowchart TD
    A([Mulai]) --> B[Masukkan nama]
    B --> C[Dashboard]
    C --> D[Pilih level terbuka]
    D --> E[Jawab dan konfirmasi 5 soal]
    E --> F{Minimal 3 benar?}
    F -->|Ya| G[Level lulus: tambahkan skor satu kali]
    F -->|Tidak| H[Level gagal: skor total tetap]
    G --> I{Seluruh level selesai?}
    I -->|Tidak| C
    I -->|Ya| J[Hasil akhir]
    H -->|Coba lagi| D
    H -->|Akhiri| J
    J -->|Bermain kembali| B
```

Pada halaman kuis, pemain juga dapat kembali ke dashboard dan melanjutkan progres kuis yang belum selesai dalam sesi yang sama.

</details>

## Tampilan aplikasi

| ☀️ Light Mode | 🌙 Dark Mode |
| --- | --- |
| Antarmuka terang bernuansa lavender dan putih. | Antarmuka gelap untuk pengalaman bermain yang nyaman. |

<details>
<summary><b>📸 Jelajahi halaman QuisIn</b></summary>

<br>

| Halaman | Kegunaan |
| --- | --- |
| Halaman awal | Memasukkan nama pemain dan memulai sesi. |
| Dashboard | Memilih tingkat kesulitan dan melihat skor. |
| Halaman kuis | Menjawab dan mengonfirmasi pilihan jawaban. |
| Hasil level lulus | Melihat skor dan membuka level berikutnya. |
| Hasil level gagal | Mengulang level atau mengakhiri permainan. |
| Hasil akhir | Melihat ringkasan hasil dan bermain kembali. |
| Dark Mode | Menampilkan aplikasi dengan tema gelap. |

<!-- Setelah screenshot final tersedia di repository, tambahkan gambar menggunakan path relatif yang benar, misalnya ![Dashboard QuisIn](docs/screenshots/dashboard.png). Jangan gunakan contoh path ini sebelum file gambar benar-benar tersedia. -->

</details>

## Teknologi

| Teknologi | Peran |
| --- | --- |
| Java (target Java 17) | Bahasa pemrograman dan logika aplikasi. |
| Java Swing | Toolkit antarmuka desktop. |
| FlatLaf | Look and Feel modern dengan dukungan tema terang/gelap. |
| Apache Maven | Pengelolaan dependensi dan build. |
| Maven Wrapper | Menjalankan Maven tanpa instalasi Maven global. |
| Visual Studio Code | Editor pengembangan. |

## Cara menjalankan

### Prasyarat

- Java Development Kit. Lingkungan pengembangan dilaporkan menggunakan JDK 27 dengan target kompilasi Java 17.
- Visual Studio Code (untuk membuka dan mengembangkan source code), dengan Extension Pack for Java.
- Koneksi internet pada build pertama jika Maven perlu mengunduh dependensi. Permainan tidak membutuhkan internet saat dijalankan.

### 1. Dapatkan project

Klik **Code → Download ZIP** pada repository GitHub, ekstrak ZIP, lalu buka folder yang berisi `pom.xml` menggunakan VS Code. Jika menggunakan Git, salin URL clone dari tombol **Code** pada repository dan jalankan `git clone` dengan URL tersebut.

### 2. Periksa Java

```sh
java -version
javac -version
```

### 3. Build dengan Maven Wrapper

<details open>
<summary><b>🪟 Windows — PowerShell</b></summary>

<br>

```powershell
.\mvnw.cmd clean verify
```

</details>

<details>
<summary><b>🐧 Linux</b></summary>

<br>

```bash
chmod +x mvnw
./mvnw clean verify
```

</details>

### 4. Jalankan aplikasi

Jika distribusi `dist/QuisIn.jar` sudah disertakan, jalankan dari folder utama project:

**Windows**

```powershell
java -jar .\dist\QuisIn.jar
```

**Linux**

```bash
java -jar ./dist/QuisIn.jar
```

> [!IMPORTANT]
> Perintah distribusi tersebut mengacu pada paket QuisIn yang dilaporkan pada tahap pengembangan. Pastikan `dist/QuisIn.jar`, `mvnw`, dan `mvnw.cmd` benar-benar tersedia pada versi repository yang diunduh. Jika JAR belum tersedia, gunakan konfigurasi run/build yang tercantum dalam `pom.xml` atau jalankan class utama melalui VS Code. Kompatibilitas runtime Java 17 perlu diuji secara terpisah.

<details>
<summary><b>❓ Bantuan jika aplikasi tidak berjalan</b></summary>

<br>

| Kendala | Langkah pemeriksaan |
| --- | --- |
| `java` tidak dikenali | Periksa instalasi JDK dan pengaturan PATH. |
| Maven Wrapper tidak ditemukan | Pastikan terminal berada di folder utama dan file wrapper ikut diekstrak. |
| Gagal mengunduh dependensi | Periksa koneksi internet untuk proses build pertama. |
| `Unable to access jarfile` | Periksa lokasi JAR dan nama file distribusi yang sebenarnya. |
| Antarmuka tidak tampil | Jalankan di lingkungan desktop yang mendukung GUI Java Swing. |

</details>

## Arsitektur dan OOP

QuisIn menggunakan pendekatan pemrograman berorientasi objek dengan pembagian tanggung jawab antara data, logika permainan, dan antarmuka.

| Class inti | Tanggung jawab berdasarkan laporan |
| --- | --- |
| `Pemain` | Mengelola identitas dan skor pemain. |
| `Pertanyaan` | Mengelola pertanyaan, pilihan, dan kunci jawaban. |
| `GameKuis` | Mengatur logika permainan, skor, kelulusan, dan perpindahan level. |
| `TampilanKuis` | Mengelola antarmuka, navigasi, dan interaksi pengguna. |

<details>
<summary><b>🧩 Lihat konsep pemrograman berorientasi objek</b></summary>

<br>

- **Encapsulation** — pengelolaan data melalui akses yang terkontrol.
- **Abstraction** — penyederhanaan akses terhadap logika permainan dari antarmuka.
- **Inheritance** — mekanisme pewarisan class.
- **Polymorphism** — penggunaan operasi yang sama dengan perilaku sesuai objek.

Contoh pewarisan dan overriding aktual perlu dicocokkan dengan source code sebelum dijadikan klaim implementasi spesifik.

</details>

## Pengujian

Pengujian manual menggunakan metode **Black Box Testing** dengan mengamati keluaran aplikasi dari sudut pandang pengguna.

<div align="center">

![Keberhasilan pengujian](https://img.shields.io/badge/Keberhasilan-100%25-238636?style=for-the-badge)

| Total skenario | Berhasil | Gagal |
| :---: | :---: | :---: |
| **20** | **20** | **0** |

</div>

Hasil di atas berdasarkan konfirmasi pengujian manual tim pengembang, bukan hasil eksekusi ulang oleh penyusun README.

<details>
<summary><b>✅ Lihat semua 20 skenario Black Box</b></summary>

<br>

| No. | Skenario | Status |
| :---: | --- | :---: |
| 1 | Validasi nama kosong | ✅ |
| 2 | Nama pemain valid | ✅ |
| 3 | Konfirmasi tanpa memilih jawaban | ✅ |
| 4 | Jawaban benar | ✅ |
| 5 | Jawaban salah | ✅ |
| 6 | Konfirmasi jawaban dua kali | ✅ |
| 7 | Lulus dengan minimal tiga jawaban benar | ✅ |
| 8 | Gagal dengan kurang dari tiga jawaban benar | ✅ |
| 9 | Mengulang level | ✅ |
| 10 | Menyelesaikan seluruh level | ✅ |
| 11 | Mencegah akses level terkunci | ✅ |
| 12 | Membuka Medium setelah Easy selesai | ✅ |
| 13 | Membuka Hard setelah Medium selesai | ✅ |
| 14 | Mengganti tema tanpa mereset progres | ✅ |
| 15 | Bermain kembali | ✅ |
| 16 | Mencapai skor maksimum 450 poin | ✅ |
| 17 | Skor level lulus ditambahkan satu kali | ✅ |
| 18 | Mengakhiri permainan lebih awal | ✅ |
| 19 | Kembali ke dashboard | ✅ |
| 20 | Melanjutkan kuis dengan progres tersimpan | ✅ |

</details>

## Pengembangan selanjutnya

- [ ] Menambah variasi pertanyaan.
- [ ] Menambahkan opsi timer.
- [ ] Mengembangkan leaderboard.
- [ ] Menambahkan penyimpanan riwayat permainan.

## Tim pengembang

**Kelompok 9 : Project UAS Pemrograman Berorientasi Objek**

| No. | Nama anggota | NIM |
| :---: | --- | --- |
| 1 | Muhammad Isyraq Akramin | 250810701100053 |
| 2 | Tiara Balqis | 250810701100074 |
| 3 | M. Hafidh Farras | 250810701100098 |
| 4 | Farras Arthada Siregar | 250810701100111 |

**Dosen pengampu:** Maulyanda, S.Tr.Kom., M.Kom.  
**Program studi:** Informatika  
**Fakultas:** Matematika dan Ilmu Pengetahuan Alam  
**Universitas:** Universitas Syiah Kuala  
**Tahun:** 2026

## Referensi dan apresiasi

- [Java Swing](https://docs.oracle.com/javase/tutorial/uiswing/)
- [FlatLaf](https://www.formdev.com/flatlaf/)
- [Apache Maven](https://maven.apache.org/)
- [Maven Wrapper](https://maven.apache.org/wrapper/)

---

<div align="center">

**QuisIn · Belajar sambil bermain, satu level pada satu waktu.**

Dikembangkan untuk Project UAS PBO | Universitas Syiah Kuala

[⬆ Kembali ke atas](#-quisin)

</div>
