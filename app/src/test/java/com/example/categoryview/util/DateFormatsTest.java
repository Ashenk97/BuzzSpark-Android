package com.example.categoryview.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.categoryview.config.AppConfig;
import java.util.Date;
import org.junit.Test;

public class DateFormatsTest {

  @Test
  public void formatUsesConfiguredDatePattern() {
    assertEquals("MMM dd, yyyy", AppConfig.DATE_PATTERN);
    String formatted = DateFormats.format("yyyy", new Date(0));
    assertTrue(formatted.matches("19(69|70)"));
  }

  @Test
  public void nowTimeUsingDatePatternMatchesNowDate() {
    String date = DateFormats.nowDate();
    String legacyTime = DateFormats.nowTimeUsingDatePattern();
    assertEquals(date, legacyTime);
    assertTrue(date.contains(","));
  }
}
