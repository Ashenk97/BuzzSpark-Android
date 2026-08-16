package com.example.categoryview.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/** Intent navigation helpers used across screens. */
public final class Navigator {

  private Navigator() {}

  public static void open(Context context, Class<?> target) {
    context.startActivity(new Intent(context, target));
  }

  public static void open(Context context, Class<?> target, String extraKey, String extraValue) {
    Intent intent = new Intent(context, target);
    intent.putExtra(extraKey, extraValue);
    context.startActivity(intent);
  }

  public static String extraString(Activity activity, String key) {
    return activity.getIntent().getStringExtra(key);
  }

  public static String extraFromBundle(Activity activity, String key) {
    Bundle extras = activity.getIntent().getExtras();
    return extras.get(key).toString();
  }
}
