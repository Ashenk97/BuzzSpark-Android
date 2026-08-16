package com.example.categoryview.config;

/**
 * Centralized application constants. Values match the original Firebase schema and intent extras so
 * existing backend data continues to work unchanged.
 */
public final class AppConfig {

  public static final String NODE_USERS = "Users";
  public static final String NODE_ADMINS = "Admins";
  public static final String NODE_PRODUCTS = "Products";
  public static final String NODE_CART_LIST = "Cart List";
  public static final String NODE_USER_VIEW = "User View";
  public static final String NODE_ADMIN_VIEW = "Admin View";
  public static final String NODE_ORDERS = "Orders";
  public static final String NODE_MESSAGES = "Messages";
  public static final String NODE_PROFILE = "Profile";
  public static final String NODE_PROFILES = "Profiles";
  public static final String STORAGE_PRODUCT_IMAGES = "Product Images";

  public static final String EXTRA_CATEGORY = "category";
  public static final String EXTRA_PID = "pid";
  public static final String EXTRA_ADMIN = "Admin";
  public static final String EXTRA_TOTAL_PRICE = "Total Price";
  public static final String EXTRA_USER_NAME = "user_name";
  public static final String EXTRA_ITEM_NO = "item_no";

  public static final String FIELD_NAME = "Name";
  public static final String FIELD_PHONE = "Phone";
  public static final String FIELD_PASSWORD = "Password";
  public static final String FIELD_PID = "pid";
  public static final String FIELD_PNAME = "pname";
  public static final String FIELD_PRICE = "price";
  public static final String FIELD_DESCRIPTION = "description";
  public static final String FIELD_IMAGE = "image";
  public static final String FIELD_CATEGORY = "category";
  public static final String FIELD_DATE = "date";
  public static final String FIELD_TIME = "time";
  public static final String FIELD_DISCOUNT = "discount";
  public static final String FIELD_BIRTHDAY = "Birthday";
  public static final String FIELD_ADDRESS = "Address";
  public static final String FIELD_GENDER = "Gender";
  public static final String FIELD_TOTAL_AMOUNT = "totalAmount";
  public static final String FIELD_CITY = "city";
  public static final String FIELD_STATE = "state";
  public static final String FIELD_MSG = "msg";
  public static final String FIELD_CHAT_NAME = "name";

  public static final String DATE_PATTERN = "MMM dd, yyyy";
  public static final String TIME_PATTERN = "HH:mm:ss a";

  /** Preserves the original cart total calculation, which ignored per-item prices. */
  public static final String CART_LINE_PRICE = "20000";

  public static final String ORDER_STATE_NOT_DELIVERED = "Not delivered";
  public static final String ADMIN_TYPE = "Admin";

  public static final int BANNER_SLIDE_INTERVAL_MS = 3000;

  private AppConfig() {}
}
