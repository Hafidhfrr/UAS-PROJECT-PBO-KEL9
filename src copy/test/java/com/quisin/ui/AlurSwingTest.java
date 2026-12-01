package com.quisin.ui;

import static org.junit.jupiter.api.Assertions.*;

import com.quisin.logic.*;
import com.quisin.model.*;
import com.quisin.utils.ThemeManager;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;
import org.junit.jupiter.api.*;

/** Uji melalui kontrol Swing di EDT; layar virtual atau desktop grafis diperlukan. */
class AlurSwingTest {
  private TampilanKuis app;
  private final BankSoal bank = new BankSoal();

  @Test
  void delapanBelasSkenarioMelaluiKontrolSwing() throws Exception {
    Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Memerlukan display grafis.");
    SwingUtilities.invokeAndWait(
        () -> {
          ThemeManager.terapkan(false);
          app = new TampilanKuis();
          app.setVisible(true);
          try {
            jalankan();
          } finally {
            app.dispose();
          }
        });
  }

  @Test
  void keluarTutupDanUkuranMinimum() throws Exception {
    Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Memerlukan display grafis.");
    SwingUtilities.invokeAndWait(
        () -> {
          ThemeManager.terapkan(false);
          app = new TampilanKuis();
          app.setSize(app.getMinimumSize());
          app.setVisible(true);
          try {
            ((JTextField) cari("nama")).setText("Nara");
            klik("mulai");
            klik("level0");
            JButton keluar = (JButton) cari("keluar");
            jawabDialog("Kembali");
            keluar.doClick(0);
            assertTrue(adaTeks("Soal 1 dari 5"));
            jawabDialog("Kembali");
            app.dispatchEvent(
                new java.awt.event.WindowEvent(app, java.awt.event.WindowEvent.WINDOW_CLOSING));
            assertTrue(app.isShowing());
            klik("pilihan0");
            klik("konfirmasi");
            assertTrue(tombol("lanjut").isEnabled());
            jawabDialog("Akhiri sesi");
            klik("keluar");
            assertTrue(adaTeks("Permainan diakhiri"));
            assertTrue(adaTeks("0 / 9"));
            assertTrue(adaTeks("0 / 450"));
          } finally {
            app.dispose();
          }
        });
  }

  @Test
  void dashboardMempertahankanSoalDanSkor() throws Exception {
    Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "Memerlukan display grafis.");
    SwingUtilities.invokeAndWait(
        () -> {
          ThemeManager.terapkan(false);
          app = new TampilanKuis();
          try {
            app.setSize(app.getMinimumSize());
            app.setVisible(true);
            ((JTextField) cari("nama")).setText("Noir");
            klik("mulai");
            klik("pengaturan");
            klik("suara");
            klik("tema");
            klik("beranda");
            klik("level0");
            jawab(true);
            var soal = soalAktif();
            int opsi = pilihan(soal, true);
            klik("pilihan" + opsi);
            klik("dashboard");
            assertTrue(adaTeks("Halo, Noir!"));
            assertTrue(adaTeks("0 / 450 poin"));
            klik("mulaiAktif");
            assertEquals(soal, soalAktif());
            assertTrue(adaTeks("Soal 2 dari 5"));
            assertTrue(((JToggleButton) cari("pilihan" + opsi)).isSelected());
            klik("konfirmasi");
            klik("dashboard");
            klik("level0");
            assertFalse(tombol("konfirmasi").isEnabled());
            assertTrue(adaTeks("Benar!  +10 poin"));
            klik("lanjut");
            for (int i = 0; i < 3; i++) jawab(true);
            klik("dashboard");
            assertTrue(adaTeks("50 / 450 poin"));
            klik("level1");
            for (int i = 0; i < 5; i++) jawab(false);
            klik("dashboard");
            assertTrue(adaTeks("50 / 450 poin"));
            assertFalse(tombol("level2").isEnabled());
            klik("level1");
            assertTrue(adaTeks("Soal 1 dari 5"));
            jawabDialog("Akhiri sesi");
            klik("keluar");
            assertTrue(adaTeks("1 / 9"));
            klik("dashboard");
            assertTrue(adaTeks("50 / 450 poin"));
            klik("mulaiAktif");
            assertTrue(adaTeks("Easy · Level 2"));
            assertTrue(adaTeks("Soal 1 dari 5"));
          } finally {
            app.dispose();
          }
        });
  }

  private void jawabDialog(String jawaban) {
    javax.swing.Timer t =
        new javax.swing.Timer(
            100,
            e -> {
              for (Window w : Window.getWindows()) {
                if (w instanceof JDialog && w.isShowing()) {
                  List<Component> isi = new ArrayList<>();
                  kumpul(w, isi);
                  for (Component c : isi)
                    if (c instanceof JButton b && jawaban.equals(b.getText())) {
                      b.doClick(0);
                      return;
                    }
                  w.dispose();
                  throw new AssertionError("Tombol dialog hilang: " + jawaban);
                }
              }
            });
    t.setRepeats(false);
    t.start();
  }

  private void jalankan() {
    foto("01-selamat-datang");
    klik("mulai");
    assertTrue(adaTeks("Gunakan nama sepanjang 1–30 karakter.")); // 01
    ((JTextField) cari("nama")).setText("Nara");
    klik("mulai");
    assertTrue(adaTeks("Halo, Nara!"));
    foto("02-dashboard"); // 02
    assertFalse(tombol("level1").isEnabled());
    assertFalse(tombol("level3").isEnabled()); // 11
    klik("panduan");
    assertTrue(adaTeks("Panduan permainan"));
    klik("pengaturan");
    klik("suara");
    klik("tema");
    assertTrue(adaTeks("Tema aktif: gelap"));
    klik("levelMenu");
    klik("level0");
    assertFalse(tombol("konfirmasi").isEnabled());
    assertFalse(tombol("lanjut").isEnabled()); // 03
    var p = soalAktif();
    int i = pilihan(p, true);
    klik("pilihan" + i);
    klik("tema");
    assertTrue(((JToggleButton) cari("pilihan" + i)).isSelected());
    foto("03-kuis");
    klik("konfirmasi");
    assertTrue(adaTeks("Benar!  +10 poin")); // 04
    assertFalse(tombol("konfirmasi").isEnabled());
    tombol("konfirmasi").doClick(0); // 06
    klik("tema");
    assertTrue(adaTeks("Benar!  +10 poin"));
    assertTrue(tombol("lanjut").isEnabled()); // 14
    foto("07-mode-gelap");
    klik("tema");
    klik("lanjut");
    for (int n = 0; n < 4; n++) jawab(n == 0);
    assertTrue(adaTeks("Level belum lulus"));
    assertTrue(adaTeks("20"));
    assertTrue(adaTeks("0 / 450")); // 08
    foto("05-level-gagal");
    klik("ulang");
    assertTrue(adaTeks("Soal 1 dari 5")); // 09
    for (int n = 0; n < 5; n++) jawab(n < 3);
    assertTrue(adaTeks("Level lulus!"));
    assertTrue(adaTeks("30 / 450")); // 07, 17
    foto("04-level-lulus");
    klik("lanjutLevel");
    for (int n = 0; n < 5; n++) jawab(false);
    assertTrue(adaTeks("30 / 450"));
    klik("akhiriGagal");
    assertTrue(adaTeks("Permainan diakhiri"));
    assertTrue(adaTeks("1 / 9")); // 18
    klik("mainLagi");
    ((JTextField) cari("nama")).setText("Nara");
    klik("mulai");
    assertTrue(adaTeks("0 / 450 poin"));
    assertTrue(tombol("level0").isEnabled()); // 15
    klik("mulaiAktif");
    for (Level l : Level.SEMUA) {
      assertTrue(adaTeks(l.label()));
      for (int n = 0; n < 5; n++) jawab(true);
      if (l.indeks() == 8) break;
      klik("lanjutLevel");
      if (l.nomor() == 3) {
        assertTrue(tombol("level" + (l.indeks() + 1)).isEnabled()); // 12, 13
        assertFalse(tombol("level" + l.indeks()).isEnabled()); // 17
        assertTrue(adaTeks(((l.indeks() + 1) * 50) + " / 450 poin"));
        klik("level" + (l.indeks() + 1));
      }
    }
    assertTrue(adaTeks("Seluruh level selesai!"));
    assertTrue(adaTeks("9 / 9")); // 10
    assertTrue(adaTeks("450 / 450"));
    foto("06-hasil-akhir"); // 16
    klik("dashboard");
    assertTrue(adaTeks("450 / 450 poin"));
    assertFalse(tombol("level8").isEnabled());
    klik("ringkasan");
    assertTrue(adaTeks("Seluruh level selesai!"));
  }

  private void jawab(boolean benar) {
    var p = soalAktif();
    klik("pilihan" + pilihan(p, benar));
    klik("konfirmasi");
    if (!benar) assertTrue(adaTeks("Salah. Jawaban yang benar: " + p.kunci())); // 05
    klik("lanjut");
  }

  private Pertanyaan soalAktif() {
    return Level.SEMUA.stream()
        .flatMap(l -> bank.soal(l).stream())
        .filter(p -> adaTeks(p.teks()))
        .findFirst()
        .orElseThrow();
  }

  private int pilihan(Pertanyaan p, boolean benar) {
    for (int i = 0; i < 4; i++)
      if (p.periksa(tombol("pilihan" + i).getText().substring(4)) == benar) return i;
    throw new AssertionError("Pilihan soal hilang.");
  }

  private List<Component> terlihat() {
    List<Component> daftar = new ArrayList<>();
    kumpul(app, daftar);
    return daftar;
  }

  private void kumpul(Component c, List<Component> daftar) {
    if (!c.isShowing()) return;
    daftar.add(c);
    if (c instanceof Container k) for (Component anak : k.getComponents()) kumpul(anak, daftar);
  }

  private Component cari(String nama) {
    return terlihat().stream().filter(c -> nama.equals(c.getName())).findFirst().orElseThrow();
  }

  private AbstractButton tombol(String nama) {
    return (AbstractButton) cari(nama);
  }

  private void klik(String nama) {
    var b = tombol(nama);
    assertTrue(b.isEnabled(), nama);
    b.doClick(0);
    app.validate();
  }

  private boolean adaTeks(String teks) {
    return terlihat().stream()
        .anyMatch(
            c ->
                c instanceof JLabel l && teks.equals(l.getText())
                    || c instanceof JTextArea a && teks.equals(a.getText()));
  }

  private void foto(String nama) {
    try {
      app.validate();
      JRootPane root = app.getRootPane();
      var img = new BufferedImage(root.getWidth(), root.getHeight(), BufferedImage.TYPE_INT_RGB);
      var graphics = img.createGraphics();
      root.printAll(graphics);
      graphics.dispose();
      Path dir = Files.createDirectories(Path.of("target", "bukti-gui"));
      ImageIO.write(img, "png", dir.resolve(nama + ".png").toFile());
    } catch (Exception e) {
      throw new AssertionError(e);
    }
  }
}
