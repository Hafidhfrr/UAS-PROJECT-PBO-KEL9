package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;

final class PanduanPanel extends SidebarPanel {
  PanduanPanel(TampilanKuis app) {
    super(app);
  }

  @Override
  protected void muatUlang() {
    JPanel isi = konten("Panduan permainan");
    bagian(
        isi,
        "Pilih level",
        "Mulai dari Easy Level 1. Lulus tiga level pada setiap tingkat untuk membuka tingkat"
            + " berikutnya.");
    bagian(
        isi,
        "Pilih, konfirmasi, lanjut",
        "Setiap level berisi lima soal. Pilih satu dari empat jawaban. Setelah dikonfirmasi,"
            + " jawaban terkunci. Tekan Lanjut atau Lihat hasil pada soal terakhir.");
    bagian(
        isi,
        "Kumpulkan poin",
        "Setiap jawaban benar bernilai 10 poin. Minimal tiga jawaban benar untuk lulus. Skor level"
            + " yang lulus masuk ke total satu kali. Skor tertinggi adalah 450 poin.");
    bagian(
        isi,
        "Ulangi atau akhiri",
        "Jika gagal, ulangi level tersebut atau akhiri sesi. Poin level yang sudah lulus tetap"
            + " tersimpan selama sesi. Bermain kembali memulai sesi dari nol.");
    denganSidebar(isi, TampilanKuis.Layar.PANDUAN);
  }

  private void bagian(JPanel isi, String judul, String teksPanduan) {
    JPanel card = kartu(permukaan(), 18);
    card.add(label(judul, 18, "SemiBold", aksen()), BorderLayout.NORTH);
    card.add(paragraf(teksPanduan, 15, "Regular", teks(), 34), BorderLayout.CENTER);
    tambah(isi, card, 12);
  }
}
