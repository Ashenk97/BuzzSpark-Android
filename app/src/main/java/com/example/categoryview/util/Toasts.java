package com.example.categoryview.util;

import android.content.Context;
import android.widget.Toast;

/** Shared toast helpers to avoid repeating {@link Toast#makeText} boilerplate. */
public final class Toasts {

  private Toasts() {}

  public static void shortMessage(Context context, String message) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
  }
}
