package com.example.categoryview.util;

import android.widget.ImageView;
import com.squareup.picasso.Picasso;

/** Loads remote product images through Picasso. */
public final class ImageLoader {

  private ImageLoader() {}

  public static void load(String url, ImageView target) {
    Picasso.get().load(url).into(target);
  }
}
