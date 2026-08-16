package com.example.categoryview.config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

public class AppConfigTest {

  @Test
  public void firebaseNodesMatchLegacySchema() {
    assertEquals("Users", AppConfig.NODE_USERS);
    assertEquals("Admins", AppConfig.NODE_ADMINS);
    assertEquals("Products", AppConfig.NODE_PRODUCTS);
    assertEquals("Cart List", AppConfig.NODE_CART_LIST);
    assertEquals("User View", AppConfig.NODE_USER_VIEW);
    assertEquals("Admin View", AppConfig.NODE_ADMIN_VIEW);
    assertEquals("Orders", AppConfig.NODE_ORDERS);
    assertEquals("Messages", AppConfig.NODE_MESSAGES);
    assertEquals("Profile", AppConfig.NODE_PROFILE);
    assertEquals("Profiles", AppConfig.NODE_PROFILES);
    assertEquals("Product Images", AppConfig.STORAGE_PRODUCT_IMAGES);
  }

  @Test
  public void intentExtrasMatchLegacyKeys() {
    assertEquals("category", AppConfig.EXTRA_CATEGORY);
    assertEquals("pid", AppConfig.EXTRA_PID);
    assertEquals("Admin", AppConfig.EXTRA_ADMIN);
    assertEquals("Total Price", AppConfig.EXTRA_TOTAL_PRICE);
    assertEquals("20000", AppConfig.CART_LINE_PRICE);
    assertEquals(3000, AppConfig.BANNER_SLIDE_INTERVAL_MS);
    assertFalse(AppConfig.DATE_PATTERN.isEmpty());
  }
}
