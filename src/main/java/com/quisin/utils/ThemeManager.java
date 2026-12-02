package com.quisin.utils;

import com.formdev.flatlaf.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public final class ThemeManager {
  private static boolean gelap;
  private static final Map<String, Font> fonts = new HashMap<>();

  private ThemeManager() {}

  public static void terapkan(boolean dark) {
    gelap = dark;
    if (dark) FlatDarkLaf.setup();
    else FlatLightLaf.setup();
    UIManager.put("defaultFont", font("Regular", 15));
    UIManager.put("Button.arc", 16);
    UIManager.put("Component.arc", 14);
    UIManager.put("TextComponent.arc", 14);
    UIManager.put("Component.focusColor", aksen());
    UIManager.put("ScrollBar.width", 9);
  }

  public static Font font(String bobot, int ukuran) {
    Font dasar =
        fonts.computeIfAbsent(
            bobot,
            key -> {
              try (InputStream in =
                  ThemeManager.class.getResourceAsStream("/fonts/Rubik-" + key + ".ttf")) {
                if (in != null) return Font.createFont(Font.TRUETYPE_FONT, in);
              } catch (IOException | FontFormatException ex) {
                System.err.println("Rubik gagal dimuat: " + ex.getMessage());
              }
              return new Font("SansSerif", key.equals("Regular") ? Font.PLAIN : Font.BOLD, ukuran);
            });
    return dasar.deriveFont((float) ukuran);
  }

  public static boolean gelap() {
    return gelap;
  }

  public static Color warna(String hex) {
    return Color.decode(hex);
  }

  private static Color pasangan(String terang, String dark) {
    return warna(gelap ? dark : terang);
  }

  public static Color latar() {
    return pasangan("#F8F7FC", "#191724");
  }

  public static Color permukaan() {
    return pasangan("#FFFFFF", "#302B48");
  }

  public static Color lembut() {
    return pasangan("#F1EDFF", "#403958");
  }

  public static Color teks() {
    return pasangan("#343044", "#F4F1FF");
  }

  public static Color redup() {
    return pasangan("#655F74", "#C1BBD2");
  }

  public static Color garis() {
    return pasangan("#E4E0ED", "#4D4661");
  }

  public static Color aksen() {
    return pasangan("#57499E", "#C8BCFF");
  }

  public static Color utama() {
    return pasangan("#6253A8", "#A89AF4");
  }

  public static Color atasUtama() {
    return pasangan("#FFFFFF", "#211A38");
  }

  public static Color benar() {
    return pasangan("#206847", "#9EE3BE");
  }

  public static Color salah() {
    return pasangan("#943A47", "#FFB1C0");
  }
}
