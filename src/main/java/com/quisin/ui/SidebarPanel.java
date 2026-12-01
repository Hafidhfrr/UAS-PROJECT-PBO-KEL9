package com.quisin.ui;

import static com.quisin.ui.Komponen.*;
import static com.quisin.ui.TampilanKuis.Layar.*;
import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;

abstract class SidebarPanel extends HalamanBase {
  SidebarPanel(TampilanKuis app) {
    super(app);
  }

  protected void denganSidebar(JComponent konten, TampilanKuis.Layar aktif) {
    JPanel sidebar = new JPanel(new BorderLayout(0, 14));
    sidebar.setBackground(permukaan());
    pad(sidebar, 24, 14);
    sidebar.setPreferredSize(new Dimension(176, 0));
    JPanel atas = kolom();
    tambah(atas, merek(), 0);
    JPanel menu = kolom();
    nav(menu, "beranda", "Beranda", aktif == DASHBOARD, () -> app.tampil(DASHBOARD));
    nav(
        menu,
        "levelMenu",
        "Level kesulitan",
        false,
        () -> {
          app.bukaDaftarLevel();
        });
    nav(menu, "panduan", "Panduan", aktif == PANDUAN, () -> app.tampil(PANDUAN));
    nav(menu, "pengaturan", "Pengaturan", aktif == PENGATURAN, () -> app.tampil(PENGATURAN));
    tambah(atas, menu, 30);
    sidebar.add(atas, BorderLayout.NORTH);
    JButton aksiSesi =
        app.game().tamat()
            ? tombol("mainLagi", "Bermain kembali", false, app::mainLagi)
            : tombol("akhiri", "Akhiri sesi", false, app::mintaAkhiri);
    sidebar.add(aksiSesi, BorderLayout.SOUTH);
    add(sidebar, BorderLayout.WEST);
    add(gulir(konten), BorderLayout.CENTER);
  }

  private void nav(JPanel menu, String id, String text, boolean selected, Runnable action) {
    JButton b = tombol(id, text, false, action);
    b.setHorizontalAlignment(SwingConstants.LEFT);
    b.setBackground(selected ? lembut() : permukaan());
    b.setForeground(selected ? aksen() : redup());
    b.putClientProperty("JButton.buttonType", "borderless");
    b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    tambah(menu, b, 6);
  }

  JPanel konten(String judul) {
    JPanel body = kolom();
    pad(body, 24, 24);
    tambah(body, label(judul, 29, "Bold", teks()), 0);
    return body;
  }
}
