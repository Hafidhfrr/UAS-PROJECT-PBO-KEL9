package com.quisin.model;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public record Level(Kesulitan kesulitan, int nomor) {
  public Level {
    Objects.requireNonNull(kesulitan);
    if (nomor < 1 || nomor > 3) throw new IllegalArgumentException("Nomor level harus 1–3.");
  }

  public static final List<Level> SEMUA =
      java.util.Arrays.stream(Kesulitan.values())
          .flatMap(k -> IntStream.rangeClosed(1, 3).mapToObj(n -> new Level(k, n)))
          .toList();

  public String label() {
    return kesulitan.label() + " · Level " + nomor;
  }

  public int indeks() {
    return kesulitan.ordinal() * 3 + nomor - 1;
  }
}
