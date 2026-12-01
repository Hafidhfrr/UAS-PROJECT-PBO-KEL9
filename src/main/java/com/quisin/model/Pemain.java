package com.quisin.model;

import java.util.HashMap;
import java.util.Map;

public final class Pemain {
  public static final int BATAS_NAMA = 30;
  private final String nama;
  private final Map<Level, Integer> hasilLulus = new HashMap<>();

  public Pemain(String masukan) {
    nama = masukan == null ? "" : masukan.strip();
    if (nama.isBlank() || nama.codePointCount(0, nama.length()) > BATAS_NAMA)
      throw new IllegalArgumentException("Gunakan nama sepanjang 1–30 karakter.");
  }

  public String nama() {
    return nama;
  }

  public int skorTotal() {
    return hasilLulus.values().stream().mapToInt(Integer::intValue).sum();
  }

  public Map<Level, Integer> hasil() {
    return Map.copyOf(hasilLulus);
  }

  public void catatKelulusan(Level level, int jumlahBenar) {
    if (jumlahBenar < 3 || jumlahBenar > 5)
      throw new IllegalArgumentException("Hasil belum lulus.");
    hasilLulus.putIfAbsent(level, jumlahBenar * 10);
  }
}
