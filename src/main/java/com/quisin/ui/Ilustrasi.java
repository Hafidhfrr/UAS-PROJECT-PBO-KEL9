package com.quisin.ui;

import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

/** Ilustrasi kartu kuis orisinal, digambar ulang mengikuti ukuran panel. */
final class Ilustrasi extends JComponent {
  private int angkat;
  private int tujuan;
  private final Timer animasi =
      new Timer(
          20,
          e -> {
            if (angkat == tujuan) {
              ((Timer) e.getSource()).stop();
              return;
            }
            angkat += Integer.signum(tujuan - angkat);
            repaint();
          });

  Ilustrasi(int lebar, int tinggi) {
    setPreferredSize(new Dimension(lebar, tinggi));
    setMinimumSize(new Dimension(90, 80));
    addMouseListener(
        new java.awt.event.MouseAdapter() {
          @Override
          public void mouseEntered(java.awt.event.MouseEvent e) {
            tujuan = 5;
            animasi.start();
          }

          @Override
          public void mouseExited(java.awt.event.MouseEvent e) {
            tujuan = 0;
            animasi.start();
          }
        });
  }

  @Override
  protected void paintComponent(Graphics graphics) {
    Graphics2D g = (Graphics2D) graphics.create();
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    double s = Math.min(getWidth() / 300.0, getHeight() / 210.0);
    g.translate((getWidth() - 300 * s) / 2, (getHeight() - 210 * s) / 2);
    g.scale(s, s);
    g.translate(0, -angkat);
    g.setColor(warna("#BDB2F4"));
    g.drawOval(20, 32, 263, 143);
    g.drawOval(31, 26, 242, 157);
    for (int i = 0; i < 3; i++) {
      Graphics2D card = (Graphics2D) g.create();
      int x = 85 + i * 9, y = 36 - i * 2;
      card.rotate(Math.toRadians(-19 + i * 14), x + 56, y + 67);
      card.setColor(warna(new String[] {"#4E437D", "#B5A8F2", "#FCFAFF"}[i]));
      card.fillRoundRect(x, y, 110, 143, 19, 19);
      card.setColor(warna("#403758"));
      card.setStroke(new BasicStroke(2.5f));
      card.drawRoundRect(x, y, 110, 143, 19, 19);
      if (i == 2) {
        card.setColor(warna("#E8E2FF"));
        card.fillRoundRect(x + 10, y + 10, 90, 98, 12, 12);
        card.setFont(font("Bold", 83));
        card.setColor(warna("#6253A8"));
        card.drawString("?", x + 32, y + 87);
        card.fillRoundRect(x + 15, y + 119, 44, 5, 5, 5);
        card.setColor(warna("#C5B9EB"));
        card.fillRoundRect(x + 15, y + 130, 70, 4, 4, 4);
      }
      card.dispose();
    }
    bintang(g, 58, 60, 16);
    bintang(g, 249, 145, 19);
    bintang(g, 224, 30, 8);
    g.setColor(warna("#9184CD"));
    g.fillOval(55, 144, 8, 8);
    g.fillOval(248, 72, 5, 5);
    g.dispose();
  }

  private static void bintang(Graphics2D g, int x, int y, int r) {
    var p = new Path2D.Double();
    p.moveTo(x, y - r);
    p.lineTo(x + r * .26, y - r * .26);
    p.lineTo(x + r, y);
    p.lineTo(x + r * .26, y + r * .26);
    p.lineTo(x, y + r);
    p.lineTo(x - r * .26, y + r * .26);
    p.lineTo(x - r, y);
    p.lineTo(x - r * .26, y - r * .26);
    p.closePath();
    g.setColor(warna("#F9CE70"));
    g.fill(p);
    g.setColor(warna("#55446E"));
    g.setStroke(new BasicStroke(1.7f));
    g.draw(p);
  }
}
