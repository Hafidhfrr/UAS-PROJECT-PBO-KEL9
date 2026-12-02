package com.quisin.ui;

import static com.quisin.utils.ThemeManager.*;

import com.quisin.logic.GameKuis.Status;
import java.awt.*;
import javax.swing.*;

final class IkonStatus implements Icon {
  private final Status status;

  IkonStatus(Status status) {
    this.status = status;
  }

  public int getIconWidth() {
    return 16;
  }

  public int getIconHeight() {
    return 16;
  }

  public void paintIcon(Component c, Graphics graphics, int x, int y) {
    Graphics2D g = (Graphics2D) graphics.create();
    g.translate(x, y);
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
    switch (status) {
      case TERBUKA -> {
        g.setColor(aksen());
        g.fillPolygon(new int[] {4, 13, 4}, new int[] {2, 8, 14}, 3);
      }
      case TERKUNCI -> {
        g.setColor(redup());
        g.drawArc(5, 2, 6, 8, 0, 180);
        g.drawRoundRect(3, 6, 10, 8, 3, 3);
      }
      case SELESAI -> {
        g.setColor(benar());
        g.drawLine(2, 8, 6, 12);
        g.drawLine(6, 12, 14, 3);
      }
    }
    g.dispose();
  }
}
