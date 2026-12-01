package com.quisin.model;

public enum Kesulitan {
  EASY("Easy"),
  MEDIUM("Medium"),
  HARD("Hard");
  private final String label;

  Kesulitan(String label) {
    this.label = label;
  }

  public String label() {
    return label;
  }
}
