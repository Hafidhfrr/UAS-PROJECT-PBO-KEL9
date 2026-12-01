package com.quisin.logic;

import com.quisin.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class BankSoal {
  private final Map<Level, List<Pertanyaan>> perLevel = new HashMap<>();

  // Format UTF-8: id | kesulitan | nomor level | pertanyaan | kunci | tiga pengecoh.
  public BankSoal() {
    Set<String> ids = new HashSet<>();
    Set<String> teks = new HashSet<>();
    var stream =
        Objects.requireNonNull(
            getClass().getResourceAsStream("/data/soal.txt"), "Bank soal hilang.");
    try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
      for (String line; (line = reader.readLine()) != null; ) {
        if (line.isBlank() || line.startsWith("#")) continue;
        String[] f = line.split("\\|", -1);
        if (f.length != 8) throw new IllegalArgumentException("Baris soal tidak lengkap: " + line);
        Level level = new Level(Kesulitan.valueOf(f[1]), Integer.parseInt(f[2]));
        var soal = new Pertanyaan(f[0], level, f[3], List.of(f[4], f[5], f[6], f[7]), f[4]);
        if (!ids.add(soal.id()) || !teks.add(soal.teks()))
          throw new IllegalArgumentException("Soal duplikat: " + soal.id());
        perLevel.computeIfAbsent(level, k -> new ArrayList<>()).add(soal);
      }
    } catch (IOException e) {
      throw new UncheckedIOException("Bank soal gagal dibaca.", e);
    }
    for (Level level : Level.SEMUA) {
      if (soal(level).size() != 5) throw new IllegalStateException("Periksa soal " + level.label());
    }
  }

  public List<Pertanyaan> soal(Level level) {
    return List.copyOf(perLevel.getOrDefault(level, List.of()));
  }
}
