package com.quisin.logic;

import com.quisin.model.*;
import java.util.*;

public final class GameKuis {
  public enum Tahap {
    BERANDA,
    KUIS,
    HASIL_LEVEL,
    AKHIR
  }

  public enum Status {
    TERBUKA,
    TERKUNCI,
    SELESAI
  }

  private final BankSoal bank;
  private final Random acak;
  private final Pemain pemain;
  private Tahap tahap = Tahap.BERANDA;
  private Level level;
  private List<Pertanyaan> urutan = List.of();
  private List<String> pilihan = List.of();
  private int indeks, benar;
  private String terpilih;
  private boolean dikunci;
  private final Map<Level, Integer> percobaan = new HashMap<>();

  public GameKuis(String nama, BankSoal bank, Random acak) {
    this.bank = bank;
    this.acak = acak;
    pemain = new Pemain(nama);
  }

  public String nama() {
    return pemain.nama();
  }

  public int total() {
    return pemain.skorTotal();
  }

  public Map<Level, Integer> hasil() {
    return pemain.hasil();
  }

  public int percobaan(Level l) {
    return percobaan.getOrDefault(l, 0);
  }

  public Tahap tahap() {
    return tahap;
  }

  public Level level() {
    return level;
  }

  public int nomorSoal() {
    return indeks + 1;
  }

  public int benar() {
    return benar;
  }

  public int skorPercobaan() {
    return benar * 10;
  }

  public boolean lulus() {
    return benar >= 3;
  }

  public boolean tamat() {
    return hasil().size() == Level.SEMUA.size();
  }

  public Pertanyaan soal() {
    return urutan.get(indeks);
  }

  public List<String> pilihan() {
    return pilihan;
  }

  public String terpilih() {
    return terpilih;
  }

  public boolean dikunci() {
    return dikunci;
  }

  public Status status(Level l) {
    var hasil = pemain.hasil();
    if (hasil.containsKey(l)) return Status.SELESAI;
    if (l.indeks() == 0 || hasil.containsKey(Level.SEMUA.get(l.indeks() - 1)))
      return Status.TERBUKA;
    return Status.TERKUNCI;
  }

  public void mulai(Level tujuan) {
    if (tahap != Tahap.BERANDA || status(tujuan) != Status.TERBUKA)
      throw new IllegalStateException("Level belum dapat dimulai.");
    level = tujuan;
    urutan = new ArrayList<>(bank.soal(level));
    Collections.shuffle(urutan, acak);
    percobaan.merge(level, 1, Integer::sum);
    indeks = 0;
    benar = 0;
    tahap = Tahap.KUIS;
    siapkanSoal();
  }

  private void siapkanSoal() {
    var daftar = new ArrayList<>(soal().pilihan());
    Collections.shuffle(daftar, acak);
    pilihan = List.copyOf(daftar);
    terpilih = null;
    dikunci = false;
  }

  public void pilih(String jawaban) {
    if (tahap == Tahap.KUIS && !dikunci && pilihan.contains(jawaban)) terpilih = jawaban;
  }

  public boolean konfirmasiJawaban() {
    if (tahap != Tahap.KUIS || dikunci || terpilih == null) return false;
    dikunci = true;
    if (soal().periksa(terpilih)) benar++;
    return true;
  }

  public void lanjutSoal() {
    if (tahap != Tahap.KUIS || !dikunci) return;
    if (indeks < urutan.size() - 1) {
      indeks++;
      siapkanSoal();
      return;
    }
    if (lulus()) pemain.catatKelulusan(level, benar);
    tahap = tamat() ? Tahap.AKHIR : Tahap.HASIL_LEVEL;
  }

  public void cobaLagi() {
    if (tahap != Tahap.HASIL_LEVEL || lulus()) return;
    tahap = Tahap.BERANDA;
    mulai(level);
  }

  public void lanjutLevel() {
    if (tahap != Tahap.HASIL_LEVEL || !lulus()) return;
    tahap = Tahap.BERANDA;
    if (level.nomor() < 3) mulai(Level.SEMUA.get(level.indeks() + 1));
  }

  /** Setelah hasil ditampilkan, level yang terbuka dapat dipilih lagi dari dashboard. */
  public void kembaliKeBeranda() {
    if (tahap == Tahap.HASIL_LEVEL || (tahap == Tahap.AKHIR && !tamat())) {
      tahap = Tahap.BERANDA;
    }
    // Selama kuis, hanya layar yang berpindah. Percobaan tetap berada pada soal aktif.
  }

  public void akhiri() {
    tahap = Tahap.AKHIR;
  }
}
