package com.quisin.logic;

import static org.junit.jupiter.api.Assertions.*;

import com.quisin.model.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GameKuisTest {
  private final BankSoal bank = new BankSoal();
  private final GameKuis game = new GameKuis("  Rani  ", bank, new Random(27));
  private final Level awal = Level.SEMUA.get(0);

  @Test
  void namaDanBank() {
    for (String input : List.of("", "   ", "x".repeat(31)))
      assertThrows(IllegalArgumentException.class, () -> new Pemain(input));
    assertEquals("Rani", game.nama());
    assertEquals(30, new Pemain("A".repeat(30)).nama().length());
    assertEquals(45, Level.SEMUA.stream().flatMap(l -> bank.soal(l).stream()).distinct().count());
    for (Level l : Level.SEMUA)
      for (Pertanyaan p : bank.soal(l)) {
        assertEquals(4, p.pilihan().size());
        assertEquals(1, p.pilihan().stream().filter(p::periksa).count());
      }
  }

  @Test
  void tolakAksesTerkunciDanKonfirmasiGanda() {
    assertThrows(IllegalStateException.class, () -> game.mulai(Level.SEMUA.get(1)));
    game.mulai(awal);
    assertFalse(game.konfirmasiJawaban());
    game.lanjutSoal();
    assertEquals(1, game.nomorSoal());
    String kunci = game.soal().kunci();
    game.pilih(kunci);
    assertTrue(game.konfirmasiJawaban());
    game.pilih("Jawaban lain");
    assertEquals(kunci, game.terpilih());
    assertFalse(game.konfirmasiJawaban());
    assertEquals(10, game.skorPercobaan());
    game.lanjutSoal();
    game.lanjutSoal();
    assertEquals(2, game.nomorSoal());
  }

  @ParameterizedTest
  @ValueSource(ints = {0, 1, 2, 3, 4, 5})
  void ambangLulusDanSkor(int benar) {
    game.mulai(awal);
    jawabLevel(benar);
    assertEquals(benar >= 3, game.lulus());
    assertEquals(benar * 10, game.skorPercobaan());
    assertEquals(benar >= 3 ? benar * 10 : 0, game.total());
    assertEquals(
        benar >= 3 ? GameKuis.Status.TERBUKA : GameKuis.Status.TERKUNCI,
        game.status(Level.SEMUA.get(1)));
  }

  private void jawabLevel(int jumlahBenar) {
    for (int i = 0; i < 5; i++) {
      var p = game.soal();
      String salah = game.pilihan().stream().filter(s -> !p.periksa(s)).findFirst().orElseThrow();
      game.pilih(i < jumlahBenar ? p.kunci() : salah);
      game.konfirmasiJawaban();
      game.lanjutSoal();
    }
  }

  @Test
  void ulangTidakMengubahTotalLama() {
    game.mulai(awal);
    jawabLevel(4);
    game.lanjutLevel();
    jawabLevel(2);
    assertEquals(40, game.total());
    game.cobaLagi();
    assertEquals(0, game.benar());
    assertEquals(1, game.nomorSoal());
    assertNull(game.terpilih());
    assertEquals(2, game.percobaan(game.level()));
    jawabLevel(5);
    game.lanjutSoal();
    assertEquals(90, game.total());
  }

  @Test
  void sembilanLevelDanSkorMaksimum() {
    for (Level l : Level.SEMUA) {
      if (game.tahap() == GameKuis.Tahap.BERANDA) game.mulai(l);
      assertEquals(l, game.level());
      jawabLevel(5);
      game.lanjutLevel();
    }
    assertEquals(450, game.total());
    assertTrue(game.tamat());
    assertEquals(GameKuis.Tahap.AKHIR, game.tahap());
    for (Level l : Level.SEMUA) assertEquals(GameKuis.Status.SELESAI, game.status(l));
  }

  @Test
  void keluarMembuangSkorPercobaan() {
    game.mulai(awal);
    game.pilih(game.soal().kunci());
    game.konfirmasiJawaban();
    game.akhiri();
    assertFalse(game.tamat());
    assertEquals(0, game.total());
    assertFalse(game.konfirmasiJawaban());
  }
}
