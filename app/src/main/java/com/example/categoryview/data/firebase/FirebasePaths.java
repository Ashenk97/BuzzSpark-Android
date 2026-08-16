package com.example.categoryview.data.firebase;

import com.example.categoryview.config.AppConfig;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

/** Single entry point for Firebase Realtime Database and Storage paths used by the app. */
public final class FirebasePaths {

  private FirebasePaths() {}

  public static DatabaseReference root() {
    return FirebaseDatabase.getInstance().getReference();
  }

  public static DatabaseReference users() {
    return root().child(AppConfig.NODE_USERS);
  }

  public static DatabaseReference products() {
    return root().child(AppConfig.NODE_PRODUCTS);
  }

  public static DatabaseReference cartList() {
    return root().child(AppConfig.NODE_CART_LIST);
  }

  public static DatabaseReference userCart(String phone) {
    return cartList().child(AppConfig.NODE_USER_VIEW).child(phone).child(AppConfig.NODE_PRODUCTS);
  }

  public static DatabaseReference adminCart(String phone) {
    return cartList().child(AppConfig.NODE_ADMIN_VIEW).child(phone).child(AppConfig.NODE_PRODUCTS);
  }

  public static DatabaseReference orders(String phone) {
    return root().child(AppConfig.NODE_ORDERS).child(phone);
  }

  public static DatabaseReference messages() {
    return root().child(AppConfig.NODE_MESSAGES);
  }

  public static DatabaseReference profile() {
    return root().child(AppConfig.NODE_PROFILE);
  }

  public static DatabaseReference profiles() {
    return root().child(AppConfig.NODE_PROFILES);
  }

  public static StorageReference productImages() {
    return FirebaseStorage.getInstance().getReference().child(AppConfig.STORAGE_PRODUCT_IMAGES);
  }
}
