package com.quisin.ui;

import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;

final class IkonLevel extends JComponent {
  private final int jumlah;

  IkonLevel(int jumlah) {
    this.jumlah = jumlah;
    setPreferredSize(new Dimension(35, 23));
  }

  @Override
  protected void paintComponent(Graphics graphics) {
    Graphics2D g = (Graphics2D) graphics.create();
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    for (int i = 0; i < 3; i++) {
      int tinggi = 7 + i * 5;
      g.setColor(i < jumlah ? warna("#9087E5") : garis());
      g.fillRoundRect(i * 10, 21 - tinggi, 7, tinggi, 4, 4);
    }
    g.dispose();
  }
}
