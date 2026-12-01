package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import com.quisin.logic.GameKuis;
import com.quisin.model.*;
import java.awt.*;
import javax.swing.*;

final class DashboardPanel extends SidebarPanel {
  private JPanel daftar;
  private JButton levelAktif;

  DashboardPanel(TampilanKuis app) {
    super(app);
  }

  @Override
  protected void muatUlang() {
    var game = app.game();
    JPanel body = konten("Beranda");
    JPanel hero = kartu(lembut(), 24);
    JPanel info = kolom();
    tambah(info, label("Halo, " + game.nama() + "!", 23, "Bold", teks()), 0);
    tambah(info, label("Skor sesi", 14, "Medium", redup()), 14);
    tambah(info, label(game.total() + " / 450 poin", 26, "Bold", aksen()), 2);
    levelAktif = null;
    if (game.tamat()) {
      tambah(info, tombol("ringkasan", "Lihat hasil akhir", true, app::ikutiGame), 13);
    } else {
      Level berikut =
          Level.SEMUA.stream()
              .filter(l -> game.status(l) == GameKuis.Status.TERBUKA)
              .findFirst()
              .orElseThrow();
      String aksi = game.tahap() == GameKuis.Tahap.KUIS ? "Lanjutkan " : "Main ";
      tambah(info, tombol("mulaiAktif", aksi + berikut.label(), true, () -> mulai(berikut)), 13);
    }
    hero.add(info, BorderLayout.CENTER);
    hero.add(new Ilustrasi(230, 155), BorderLayout.EAST);
    tambah(body, hero, 15);
    JPanel header = kosong(new BorderLayout());
    header.add(label("Level kesulitan", 21, "Bold", teks()), BorderLayout.WEST);
    header.add(
        label(game.hasil().size() + " dari 9 selesai", 14, "Medium", redup()), BorderLayout.EAST);
    tambah(body, header, 22);
    daftar = kosong(new GridLayout(1, 3, 10, 0));
    for (Kesulitan k : Kesulitan.values()) daftar.add(kartuLevel(k));
    tambah(body, daftar, 10);
    denganSidebar(body, TampilanKuis.Layar.DASHBOARD);
  }

  private void mulai(Level l) {
    if (app.game().tahap() != GameKuis.Tahap.KUIS) app.game().mulai(l);
    app.ikutiGame();
  }

  private JPanel kartuLevel(Kesulitan k) {
    JPanel card = kartu(permukaan(), 20);
    pad(card, 15, 12);
    JPanel isi = kolom();
    JPanel judul = kosong(new BorderLayout());
    judul.add(label(k.label(), 20, "Bold", aksen()), BorderLayout.WEST);
    judul.add(new IkonLevel(k.ordinal() + 1), BorderLayout.EAST);
    tambah(isi, judul, 0);
    tambah(isi, label("3 level · 15 soal", 13, "Regular", redup()), 3);
    for (int n = 1; n <= 3; n++) {
      Level l = new Level(k, n);
      var status = app.game().status(l);
      String tanda =
          switch (status) {
            case SELESAI -> "Selesai";
            case TERKUNCI -> "Terkunci";
            case TERBUKA -> app.game().tahap() == GameKuis.Tahap.KUIS ? "Lanjutkan" : "Terbuka";
          };
      JButton b = tombol("level" + l.indeks(), "L" + n + " · " + tanda, false, () -> mulai(l));
      b.setEnabled(status == GameKuis.Status.TERBUKA);
      b.setIcon(new IkonStatus(status));
      b.setDisabledIcon(b.getIcon());
      b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 39));
      if (b.isEnabled()) {
        b.setBackground(lembut());
        b.setForeground(aksen());
        levelAktif = b;
      }
      if (status == GameKuis.Status.TERKUNCI)
        b.setToolTipText("Lulus " + Level.SEMUA.get(l.indeks() - 1).label() + " dahulu.");
      tambah(isi, b, n == 1 ? 12 : 6);
    }
    Level pertama = new Level(k, 1);
    String alasan =
        app.game().status(pertama) == GameKuis.Status.TERKUNCI
            ? "Lulus " + Level.SEMUA.get(pertama.indeks() - 1).label() + " dahulu."
            : "Lulus dengan 3 dari 5 benar.";
    tambah(isi, paragraf(alasan, 12, "Regular", redup(), 12), 10);
    card.add(isi, BorderLayout.CENTER);
    return card;
  }

  void fokusLevel() {
    SwingUtilities.invokeLater(
        () -> {
          daftar.scrollRectToVisible(new Rectangle(0, 0, daftar.getWidth(), daftar.getHeight()));
          if (levelAktif != null) levelAktif.requestFocusInWindow();
        });
  }
}
