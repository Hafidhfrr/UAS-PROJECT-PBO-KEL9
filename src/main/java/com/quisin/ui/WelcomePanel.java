package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;

final class WelcomePanel extends HalamanBase {
  private final JTextField nama = new JTextField(18);
  private String pesan = "";

  WelcomePanel(TampilanKuis app) {
    super(app);
    nama.setName("nama");
  }

  void reset() {
    nama.setText("");
    pesan = "";
  }

  @Override
  protected void muatUlang() {
    add(kepala(app::gantiTema), BorderLayout.NORTH);
    JPanel luar = kosong(new GridBagLayout());
    pad(luar, 20, 32);
    JPanel dua = kosong(new GridLayout(1, 2, 18, 0));
    JPanel kiri = kartu(warna("#E9E3FF"), 32);
    kiri.add(new Ilustrasi(315, 220), BorderLayout.CENTER);
    JPanel des = kolom();
    tambah(des, label("Kuis pengetahuan umum", 23, "Bold", warna("#393047")), 0);
    tambah(des, label("9 level   /   45 soal   /   450 poin", 15, "Medium", warna("#645A7C")), 8);
    kiri.add(des, BorderLayout.SOUTH);
    dua.add(kiri);
    JPanel kanan = kartu(permukaan(), 32);
    pad(kanan, 32, 28);
    JPanel form = kolom();
    tambah(form, label("Selamat datang!", 31, "Bold", teks()), 0);
    tambah(form, label("Masukkan nama untuk mulai bermain.", 14, "Regular", redup()), 9);
    JLabel namaLabel = label("Nama pemain", 15, "Medium", teks());
    namaLabel.setLabelFor(nama);
    tambah(form, namaLabel, 28);
    nama.putClientProperty("JTextField.placeholderText", "Nama panggilan");
    nama.setFont(font("Regular", 16));
    nama.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    nama.setPreferredSize(new Dimension(240, 44));
    tambah(form, nama, 8);
    JLabel error =
        label(
            pesan.isEmpty() ? "Maksimal 30 karakter." : pesan,
            13,
            "Regular",
            pesan.isEmpty() ? redup() : salah());
    error.setName("pesanNama");
    tambah(form, error, 7);
    Runnable mulai =
        () -> {
          try {
            app.mulaiSesi(nama.getText());
            pesan = "";
          } catch (IllegalArgumentException ex) {
            pesan = ex.getMessage();
            error.setText(pesan);
            error.setForeground(salah());
            nama.requestFocusInWindow();
          }
        };
    JButton main = tombol("mulai", "Mulai bermain", true, mulai);
    for (var l : nama.getActionListeners()) nama.removeActionListener(l);
    nama.addActionListener(e -> mulai.run());
    tambah(form, main, 22);
    kanan.add(form, BorderLayout.CENTER);
    dua.add(kanan);
    GridBagConstraints c = new GridBagConstraints();
    c.weightx = 1;
    c.fill = GridBagConstraints.HORIZONTAL;
    luar.add(dua, c);
    add(gulir(luar), BorderLayout.CENTER);
  }
}
