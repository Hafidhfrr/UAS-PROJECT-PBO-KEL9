package com.quisin;

import com.quisin.ui.TampilanKuis;
import com.quisin.utils.ThemeManager;
import javax.swing.SwingUtilities;

public final class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          ThemeManager.terapkan(false);
          new TampilanKuis().buka();
        });
  }
}
