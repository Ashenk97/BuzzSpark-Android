package com.example.categoryview.util;

/** Input checks shared by auth, profile, product, and checkout screens. */
public final class InputValidator {

  private InputValidator() {}

  public static boolean isEmpty(String value) {
    return value == null || value.length() == 0;
  }
}
