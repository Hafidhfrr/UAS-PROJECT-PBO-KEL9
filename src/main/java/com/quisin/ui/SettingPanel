package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;

final class SettingsPanel extends SidebarPanel {
  SettingsPanel(TampilanKuis app) {
    super(app);
  }

  @Override
  protected void muatUlang() {
    JPanel isi = konten("Pengaturan");
    JPanel panel = kartu(permukaan(), 20);
    JPanel kol = kolom();
    tambah(kol, label("Tampilan", 19, "SemiBold", teks()), 0);
    tambah(
        kol,
        label(gelap() ? "Tema aktif: gelap" : "Tema aktif: terang", 15, "Regular", redup()),
        6);
    tambah(
        kol,
        tombol("tema", "Ganti ke mode " + (gelap() ? "terang" : "gelap"), true, app::gantiTema),
        10);
    tambah(kol, label("Audio", 19, "SemiBold", teks()), 24);
    JCheckBox sound = new JCheckBox("Bunyikan efek jawaban benar dan salah", app.suara());
    sound.setName("suara");
    sound.setOpaque(false);
    sound.setForeground(teks());
    sound.addActionListener(e -> app.suara(sound.isSelected()));
    tambah(kol, sound, 8);
    panel.add(kol, BorderLayout.CENTER);
    tambah(isi, panel, 15);
    denganSidebar(isi, TampilanKuis.Layar.PENGATURAN);
  }
}
