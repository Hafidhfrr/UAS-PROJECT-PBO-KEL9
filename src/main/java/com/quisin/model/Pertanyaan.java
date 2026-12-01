package com.quisin.model;

import java.util.HashSet;
import java.util.List;

public record Pertanyaan(String id, Level level, String teks, List<String> pilihan, String kunci) {
  public Pertanyaan {
    pilihan = List.copyOf(pilihan);
    if (level == null
        || id.isBlank()
        || teks.isBlank()
        || pilihan.size() != 4
        || pilihan.stream().anyMatch(String::isBlank)
        || new HashSet<>(pilihan).size() != 4
        || !pilihan.contains(kunci)) {
      throw new IllegalArgumentException("Data soal tidak valid: " + id);
    }
  }

  public boolean periksa(String jawaban) {
    return kunci.equals(jawaban);
  }
}
