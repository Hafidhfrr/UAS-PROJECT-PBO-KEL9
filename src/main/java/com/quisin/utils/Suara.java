package com.quisin.utils;

import java.io.BufferedInputStream;
import javax.sound.sampled.*;

public final class Suara {
  private Suara() {}

  public static void putar(boolean benar) {
    Thread pemutar =
        new Thread(
            () -> {
              String path = benar ? "/audio/benar.wav" : "/audio/salah.wav";
              try (var bytes = Suara.class.getResourceAsStream(path);
                  var audio = AudioSystem.getAudioInputStream(new BufferedInputStream(bytes))) {
                Clip clip = AudioSystem.getClip();
                clip.addLineListener(
                    e -> {
                      if (e.getType() == LineEvent.Type.STOP) clip.close();
                    });
                try {
                  clip.open(audio);
                  clip.start();
                } catch (Exception e) {
                  clip.close();
                  throw e;
                }
              } catch (Exception ex) {
                // Umpan balik teks tetap berfungsi pada komputer tanpa keluaran audio.
                System.err.println("Audio tidak tersedia: " + ex.getMessage());
              }
            },
            "quisin-audio");
    pemutar.setDaemon(true);
    pemutar.start();
  }
}
