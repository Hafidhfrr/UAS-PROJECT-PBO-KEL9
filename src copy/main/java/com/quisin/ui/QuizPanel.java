package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import com.quisin.utils.Suara;
import java.awt.*;
import javax.swing.*;

final class QuizPanel extends HalamanBase {
  QuizPanel(TampilanKuis app) {
    super(app);
  }

  @Override
  protected void muatUlang() {
    var g = app.game();
    JPanel head = kepala(app::gantiTema);
    JPanel tools = (JPanel) ((BorderLayout) head.getLayout()).getLayoutComponent(BorderLayout.EAST);
    tools.add(tombol("dashboard", "Kembali ke dashboard", false, app::kembaliKeDashboard));
    tools.add(tombol("keluar", "Keluar", false, app::mintaAkhiri));
    add(head, BorderLayout.NORTH);
    JPanel body = kolom();
    pad(body, 12, 34);
    JPanel meta = kosong(new BorderLayout());
    meta.add(label(g.level().label(), 22, "Bold", teks()), BorderLayout.WEST);
    meta.add(label("Soal " + g.nomorSoal() + " dari 5", 15, "Medium", redup()), BorderLayout.EAST);
    tambah(body, meta, 0);
    JProgressBar progress = new JProgressBar(0, 5);
    progress.setValue(g.nomorSoal());
    progress.setForeground(utama());
    progress.setMaximumSize(new Dimension(Integer.MAX_VALUE, 8));
    tambah(body, progress, 10);

    JPanel card = kartu(permukaan(), 26);
    pad(card, 25, 26);
    JPanel content = kolom();
    tambah(content, paragraf(g.soal().teks(), 25, "SemiBold", teks(), 32), 0);
    JPanel opsi = kosong(new GridLayout(2, 2, 12, 12));
    ButtonGroup group = new ButtonGroup();
    JButton konfirmasi =
        tombol(
            "konfirmasi",
            "Konfirmasi",
            true,
            () -> {
              if (g.konfirmasiJawaban()) {
                if (app.suara()) Suara.putar(g.soal().periksa(g.terpilih()));
                app.ikutiGame();
              }
            });
    konfirmasi.setEnabled(g.terpilih() != null && !g.dikunci());
    for (int i = 0; i < g.pilihan().size(); i++) {
      String jawab = g.pilihan().get(i);
      boolean selected = jawab.equals(g.terpilih());
      String awalan = String.valueOf((char) ('A' + i)) + "   ";
      if (g.dikunci()) {
        boolean tepat = g.soal().periksa(jawab);
        JPanel hasil = kartu(lembut(), 16);
        pad(hasil, 9, 14);
        hasil.setPreferredSize(new Dimension(225, 60));
        hasil.add(
            label(awalan + jawab, 16, "Medium", tepat ? benar() : selected ? salah() : teks()),
            BorderLayout.CENTER);
        if (tepat || selected) {
          String status = tepat ? "Jawaban benar" : "Pilihan Anda";
          hasil.add(label(status, 12, "Medium", tepat ? benar() : salah()), BorderLayout.SOUTH);
        }
        opsi.add(hasil);
        continue;
      }
      JToggleButton b = new JToggleButton(awalan + jawab);
      b.setName("pilihan" + i);
      b.setFont(font("Medium", 16));
      b.putClientProperty("JButton.buttonType", "roundRect");
      b.putClientProperty(
          "FlatLaf.style", "selectedBackground: #6253A8; selectedForeground: #FFFFFF");
      b.setHorizontalAlignment(SwingConstants.LEFT);
      b.setMargin(new Insets(9, 14, 9, 14));
      b.setPreferredSize(new Dimension(225, 60));
      b.setForeground(teks());
      b.setBackground(lembut());
      b.setSelected(selected);
      group.add(b);
      opsi.add(b);
      b.addActionListener(
          e -> {
            g.pilih(jawab);
            konfirmasi.setEnabled(true);
          });
    }
    tambah(content, opsi, 22);
    String ket = "Pilih satu jawaban, lalu tekan Konfirmasi.";
    Color tinta = redup();
    if (g.dikunci()) {
      boolean tepat = g.soal().periksa(g.terpilih());
      ket = tepat ? "Benar!  +10 poin" : "Salah. Jawaban yang benar: " + g.soal().kunci();
      tinta = tepat ? benar() : salah();
    }
    JTextArea feedback = paragraf(ket, 16, "Medium", tinta, 25);
    feedback.setName("feedback");
    tambah(content, feedback, 16);
    JPanel aksi = baris();
    aksi.add(konfirmasi);
    JButton lanjut =
        tombol(
            "lanjut",
            g.nomorSoal() == 5 ? "Lihat hasil" : "Lanjut",
            g.dikunci(),
            () -> {
              g.lanjutSoal();
              app.ikutiGame();
            });
    lanjut.setEnabled(g.dikunci());
    aksi.add(lanjut);
    tambah(content, aksi, 16);
    card.add(content, BorderLayout.CENTER);
    tambah(body, card, 20);
    add(gulir(body), BorderLayout.CENTER);
  }
}
