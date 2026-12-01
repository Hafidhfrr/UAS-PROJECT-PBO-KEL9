package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import com.quisin.logic.GameKuis;
import com.quisin.model.*;
import java.awt.*;
import javax.swing.*;

final class ResultPanel extends HalamanBase {
  ResultPanel(TampilanKuis app) {
    super(app);
  }

  @Override
  protected void muatUlang() {
    add(kepala(app::gantiTema), BorderLayout.NORTH);
    JPanel body = kolom();
    pad(body, 16, 35);
    if (app.game().tahap() == GameKuis.Tahap.AKHIR) hasilAkhir(body);
    else hasilLevel(body);
    add(gulir(body), BorderLayout.CENTER);
  }

  private void hasilLevel(JPanel body) {
    var g = app.game();
    JPanel card = kartu(permukaan(), 26);
    pad(card, 28, 28);
    JPanel isi = kolom();
    tambah(isi, label(g.level().label(), 16, "Medium", redup()), 0);
    tambah(
        isi,
        label(
            g.lulus() ? "Level lulus!" : "Level belum lulus",
            32,
            "Bold",
            g.lulus() ? benar() : salah()),
        8);
    tambah(isi, label(g.benar() + " dari 5 jawaban benar", 19, "Medium", teks()), 12);
    tambah(
        isi,
        label(
            g.lulus()
                ? "Poin level ini masuk ke total sesi."
                : "Minimal 3 jawaban benar untuk lulus.",
            15,
            "Regular",
            redup()),
        5);
    JPanel statistik = kosong(new GridLayout(1, 2, 10, 0));
    statistik.add(angka("Skor percobaan", String.valueOf(g.skorPercobaan())));
    statistik.add(angka("Skor total", g.total() + " / 450"));
    tambah(isi, statistik, 18);
    JPanel actions = baris();
    if (g.lulus()) {
      actions.add(
          tombol(
              "lanjutLevel",
              g.level().nomor() == 3 ? "Kembali ke dashboard" : "Lanjut ke level berikutnya",
              true,
              () -> {
                g.lanjutLevel();
                app.ikutiGame();
              }));
    } else {
      actions.add(
          tombol(
              "ulang",
              "Coba lagi",
              true,
              () -> {
                g.cobaLagi();
                app.ikutiGame();
              }));
      actions.add(
          tombol(
              "akhiriGagal",
              "Akhiri",
              false,
              () -> {
                g.akhiri();
                app.ikutiGame();
              }));
    }
    if (!g.lulus() || g.level().nomor() != 3)
      actions.add(tombol("dashboard", "Kembali ke dashboard", false, app::kembaliKeDashboard));
    tambah(isi, actions, 20);
    card.add(isi, BorderLayout.CENTER);
    tambah(body, card, 0);
  }

  private JPanel angka(String judul, String nilai) {
    JPanel p = kartu(lembut(), 16);
    p.add(label(judul, 14, "Medium", redup()), BorderLayout.NORTH);
    p.add(label(nilai, 23, "Bold", aksen()), BorderLayout.CENTER);
    return p;
  }

  private void hasilAkhir(JPanel body) {
    var g = app.game();
    tambah(
        body,
        label(g.tamat() ? "Seluruh level selesai!" : "Permainan diakhiri", 30, "Bold", teks()),
        0);
    tambah(body, label("Ringkasan sesi " + g.nama(), 16, "Regular", redup()), 6);
    JPanel stats = kosong(new GridLayout(1, 2, 12, 0));
    stats.add(angka("Skor akhir", g.total() + " / 450"));
    stats.add(angka("Level lulus", g.hasil().size() + " / 9"));
    tambah(body, stats, 17);
    JPanel ringkas = kosong(new GridLayout(1, 3, 10, 0));
    for (Kesulitan k : Kesulitan.values()) {
      JPanel card = kartu(permukaan(), 18);
      JPanel isi = kolom();
      tambah(isi, label(k.label(), 19, "Bold", aksen()), 0);
      for (int n = 1; n <= 3; n++) {
        Level l = new Level(k, n);
        String hasil =
            g.hasil().containsKey(l)
                ? g.hasil().get(l) + " poin"
                : g.percobaan(l) > 0 ? "Belum lulus" : "Belum dimainkan";
        tambah(isi, label("Level " + n + " · " + hasil, 14, "Regular", teks()), 10);
      }
      card.add(isi, BorderLayout.CENTER);
      ringkas.add(card);
    }
    tambah(body, ringkas, 16);
    JPanel actions = baris();
    actions.add(tombol("mainLagi", "Bermain kembali", true, app::mainLagi));
    actions.add(tombol("dashboard", "Kembali ke dashboard", false, app::kembaliKeDashboard));
    tambah(body, actions, 18);
  }
}
