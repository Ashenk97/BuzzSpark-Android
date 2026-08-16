package com.example.categoryview.util;

import com.example.categoryview.config.AppConfig;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Date helpers that reproduce the original formatting, including the legacy "time" field that used
 * the date pattern on cart and order writes.
 */
public final class DateFormats {

  private DateFormats() {}

  public static String nowDate() {
    return format(AppConfig.DATE_PATTERN, Calendar.getInstance().getTime());
  }

  public static String nowTime() {
    return format(AppConfig.TIME_PATTERN, Calendar.getInstance().getTime());
  }

  /**
   * Legacy cart/order "time" value: formatted with {@link AppConfig#DATE_PATTERN} rather than the
   * time pattern. Kept so existing records stay consistent.
   */
  public static String nowTimeUsingDatePattern() {
    return nowDate();
  }

  public static String format(String pattern, Date date) {
    return new SimpleDateFormat(pattern, Locale.US).format(date);
  }
}
