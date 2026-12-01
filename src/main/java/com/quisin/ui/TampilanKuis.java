package com.quisin.ui;

import com.quisin.logic.*;
import com.quisin.utils.ThemeManager;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public final class TampilanKuis extends JFrame {
  enum Layar {
    SAMBUTAN,
    DASHBOARD,
    KUIS,
    HASIL,
    PANDUAN,
    PENGATURAN
  }

  private final BankSoal bank = new BankSoal();
  private final CardLayout navigasi = new CardLayout();
  private final JPanel isi = new JPanel(navigasi);
  private final Map<Layar, HalamanBase> halaman = new EnumMap<>(Layar.class);
  private GameKuis game;
  private Layar aktif = Layar.SAMBUTAN;
  private boolean suara = true;

  public TampilanKuis() {
    super("QuisIn — Kuis Pengetahuan Umum");
    setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
    setMinimumSize(new Dimension(820, 580));
    setSize(1100, 700);
    setLocationRelativeTo(null);
    halaman.put(Layar.SAMBUTAN, new WelcomePanel(this));
    halaman.put(Layar.DASHBOARD, new DashboardPanel(this));
    halaman.put(Layar.KUIS, new QuizPanel(this));
    halaman.put(Layar.HASIL, new ResultPanel(this));
    halaman.put(Layar.PANDUAN, new PanduanPanel(this));
    halaman.put(Layar.PENGATURAN, new SettingsPanel(this));
    halaman.forEach((key, p) -> isi.add(p, key.name()));
    setContentPane(isi);
    addWindowListener(
        new WindowAdapter() {
          @Override
          public void windowClosing(WindowEvent e) {
            if (game == null
                || game.tahap() == GameKuis.Tahap.AKHIR
                || konfirmasi(
                    "Tutup QuisIn?",
                    "Data sesi akan hilang saat jendela ditutup.",
                    "Tutup aplikasi")) dispose();
          }
        });
    tampil(Layar.SAMBUTAN);
  }

  public void buka() {
    JWindow splash = new JWindow(this);
    JPanel kartu = Komponen.kartu(ThemeManager.lembut(), 24);
    kartu.add(new Ilustrasi(200, 104), BorderLayout.CENTER);
    JLabel judul = Komponen.merek();
    judul.setHorizontalAlignment(SwingConstants.CENTER);
    kartu.add(judul, BorderLayout.SOUTH);
    splash.setContentPane(kartu);
    splash.pack();
    splash.setLocationRelativeTo(null);
    splash.setVisible(true);
    javax.swing.Timer waktu =
        new javax.swing.Timer(
            650,
            e -> {
              splash.dispose();
              setVisible(true);
            });
    waktu.setRepeats(false);
    waktu.start();
  }

  void mulaiSesi(String nama) {
    game = new GameKuis(nama, bank, new Random());
    tampil(Layar.DASHBOARD);
  }

  GameKuis game() {
    return game;
  }

  boolean suara() {
    return suara;
  }

  void suara(boolean aktif) {
    suara = aktif;
  }

  void tampil(Layar tujuan) {
    aktif = tujuan;
    halaman.get(tujuan).tampil();
    navigasi.show(isi, tujuan.name());
  }

  void kembaliKeDashboard() {
    game.kembaliKeBeranda();
    tampil(Layar.DASHBOARD);
  }

  void bukaDaftarLevel() {
    tampil(Layar.DASHBOARD);
    ((DashboardPanel) halaman.get(Layar.DASHBOARD)).fokusLevel();
  }

  void ikutiGame() {
    tampil(
        switch (game.tahap()) {
          case BERANDA -> Layar.DASHBOARD;
          case KUIS -> Layar.KUIS;
          case HASIL_LEVEL, AKHIR -> Layar.HASIL;
        });
  }

  void mainLagi() {
    game = null;
    ((WelcomePanel) halaman.get(Layar.SAMBUTAN)).reset();
    tampil(Layar.SAMBUTAN);
  }

  void gantiTema() {
    ThemeManager.terapkan(!ThemeManager.gelap());
    SwingUtilities.updateComponentTreeUI(this);
    tampil(aktif);
  }

  private boolean konfirmasi(String judul, String pesan, String ya) {
    Object[] opsi = {"Kembali", ya};
    return JOptionPane.showOptionDialog(
            this,
            pesan,
            judul,
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opsi,
            opsi[0])
        == 1;
  }

  void mintaAkhiri() {
    if (konfirmasi(
        "Akhiri sesi?",
        "Hanya skor dari level yang sudah lulus yang masuk hasil akhir.",
        "Akhiri sesi")) {
      game.akhiri();
      ikutiGame();
    }
  }
}
