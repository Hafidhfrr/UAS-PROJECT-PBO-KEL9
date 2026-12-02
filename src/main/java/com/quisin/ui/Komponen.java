package com.quisin.ui;

import static com.quisin.utils.ThemeManager.*;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

final class Komponen {
  private Komponen() {}

  static JLabel label(String s, int size, String weight, Color color) {
    JLabel l = new JLabel();
    l.putClientProperty("html.disable", true);
    l.setText(s);
    l.setFont(font(weight, size));
    l.setForeground(color);
    return l;
  }

  static JPanel kosong(LayoutManager layout) {
    JPanel p = new JPanel(layout);
    p.setOpaque(false);
    return p;
  }

  static JPanel kolom() {
    JPanel p = kosong(null);
    p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
    return p;
  }

  static JPanel baris() {
    return kosong(new FlowLayout(FlowLayout.LEFT, 8, 0));
  }

  static void pad(JComponent c, int y, int x) {
    c.setBorder(new EmptyBorder(y, x, y, x));
  }

  static void tambah(JPanel p, JComponent c, int jarak) {
    if (jarak > 0) p.add(Box.createVerticalStrut(jarak));
    c.setAlignmentX(Component.LEFT_ALIGNMENT);
    p.add(c);
  }

  static JPanel kartu(Color bg, int radius) {
    JPanel p =
        new JPanel() {
          @Override
          protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(bg);
            g.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g.dispose();
            super.paintComponent(graphics);
          }
        };
    p.setOpaque(false);
    p.setLayout(new BorderLayout(12, 12));
    pad(p, 20, 20);
    return p;
  }

  static JButton tombol(String id, String text, boolean primer, Runnable aksi) {
    JButton b = new JButton(text);
    b.setName(id);
    b.setFont(font("Medium", 15));
    b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    b.putClientProperty("JButton.buttonType", "roundRect");
    b.putClientProperty("JComponent.minimumHeight", 40);
    b.setBackground(primer ? utama() : permukaan());
    b.setForeground(primer ? atasUtama() : teks());
    b.addActionListener(e -> aksi.run());
    return b;
  }

  static JTextArea paragraf(String text, int size, String weight, Color color, int columns) {
    JTextArea t = new JTextArea(text);
    t.setColumns(columns);
    t.setFont(font(weight, size));
    t.setForeground(color);
    t.setOpaque(false);
    t.setEditable(false);
    t.setFocusable(false);
    t.setLineWrap(true);
    t.setWrapStyleWord(true);
    t.setBorder(null);
    return t;
  }

  static JScrollPane gulir(JComponent isi) {
    JPanel tampilan = new AreaGulir();
    tampilan.add(
        isi, isi.getLayout() instanceof GridBagLayout ? BorderLayout.CENTER : BorderLayout.NORTH);
    JScrollPane scroll =
        new JScrollPane(
            tampilan,
            ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    scroll.setBorder(null);
    scroll.getViewport().setBackground(latar());
    scroll.getVerticalScrollBar().setUnitIncrement(18);
    return scroll;
  }

  /** Lebar isi selalu mengikuti viewport agar tombol tidak terpotong ketika jendela diperkecil. */
  private static final class AreaGulir extends JPanel implements Scrollable {
    AreaGulir() {
      super(new BorderLayout());
      setOpaque(false);
    }

    public Dimension getPreferredScrollableViewportSize() {
      return getPreferredSize();
    }

    public int getScrollableUnitIncrement(Rectangle r, int arah, int tanda) {
      return 18;
    }

    public int getScrollableBlockIncrement(Rectangle r, int arah, int tanda) {
      return Math.max(18, r.height - 18);
    }

    public boolean getScrollableTracksViewportWidth() {
      return true;
    }

    public boolean getScrollableTracksViewportHeight() {
      return getParent() != null && getPreferredSize().height < getParent().getHeight();
    }
  }

  static JLabel merek() {
    return label("QuisIn", 28, "Bold", aksen());
  }

  static void temaTombol(JPanel p, Runnable aksi) {
    p.add(tombol("tema", gelap() ? "Mode terang" : "Mode gelap", false, aksi));
  }

  static JPanel kepala(Runnable tema) {
    JPanel h = kosong(new BorderLayout());
    h.add(merek(), BorderLayout.WEST);
    JPanel actions = baris();
    temaTombol(actions, tema);
    h.add(actions, BorderLayout.EAST);
    pad(h, 14, 26);
    return h;
  }
}
