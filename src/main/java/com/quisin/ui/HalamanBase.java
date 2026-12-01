package com.quisin.ui;

import static com.quisin.utils.ThemeManager.latar;

import java.awt.*;
import javax.swing.*;

public abstract class HalamanBase extends JPanel {
  protected final TampilanKuis app;

  protected HalamanBase(TampilanKuis app) {
    super(new BorderLayout());
    this.app = app;
  }

  public final void tampil() {
    removeAll();
    setBackground(latar());
    muatUlang();
    revalidate();
    repaint();
  }

  // Setiap halaman menyediakan susunan sendiri melalui pemanggilan polimorfik.
  protected abstract void muatUlang();
}
