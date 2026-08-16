package com.example.categoryview.ui.catalog;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.data.model.Products;
import com.example.categoryview.data.session.SessionManager;
import com.example.categoryview.databinding.ActivityProductDetailViewBinding;
import com.example.categoryview.ui.cart.CartActivity;
import com.example.categoryview.ui.chat.ChatHome;
import com.example.categoryview.util.DateFormats;
import com.example.categoryview.util.ImageLoader;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

/** Product detail, add-to-cart, and shortcuts into chat and the cart. */
public class ProductDetailView extends AppCompatActivity {

  private ActivityProductDetailViewBinding binding;
  private String productID = "";

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityProductDetailViewBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    productID = getIntent().getStringExtra(AppConfig.EXTRA_PID);
    getProductDetails(productID);

    binding.pdAddToCartButton.setOnClickListener(view -> addingToCartList());
    binding.button2.setOnClickListener(view -> Navigator.open(this, ChatHome.class));
    binding.cart.setOnClickListener(view -> Navigator.open(this, CartActivity.class));
  }

  /** Legacy method name is intentional: it was never an {@code onStart} override. */
  public void OnStart() {
    super.onStart();
  }

  private void addingToCartList() {
    String saveCurrentDate = DateFormats.nowDate();
    String saveCurrentTime = DateFormats.nowTimeUsingDatePattern();

    DatabaseReference cartListRef = FirebasePaths.cartList();
    Map<String, Object> cartMap = new HashMap<>();
    cartMap.put(AppConfig.FIELD_PID, productID);
    cartMap.put(AppConfig.FIELD_PNAME, binding.productNameDetails.getText().toString());
    cartMap.put(AppConfig.FIELD_PRICE, binding.productPriceDetails.getText().toString());
    cartMap.put(AppConfig.FIELD_DATE, saveCurrentDate);
    cartMap.put(AppConfig.FIELD_TIME, saveCurrentTime);
    cartMap.put(AppConfig.FIELD_DISCOUNT, "");

    String phone = SessionManager.currentOnlineUser.getPhone();
    cartListRef
        .child(AppConfig.NODE_USER_VIEW)
        .child(phone)
        .child(AppConfig.NODE_PRODUCTS)
        .child(productID)
        .updateChildren(cartMap)
        .addOnCompleteListener(
            task -> {
              if (task.isSuccessful()) {
                cartListRef
                    .child(AppConfig.NODE_ADMIN_VIEW)
                    .child(phone)
                    .child(AppConfig.NODE_PRODUCTS)
                    .child(productID)
                    .updateChildren(cartMap)
                    .addOnCompleteListener(
                        adminTask -> {
                          if (adminTask.isSuccessful()) {
                            Toasts.shortMessage(ProductDetailView.this, "Add To Cart List");
                            Navigator.open(ProductDetailView.this, ProductListView.class);
                          }
                        });
              }
            });
  }

  private void getProductDetails(String productId) {
    FirebasePaths.products()
        .child(productId)
        .addValueEventListener(
            new ValueEventListener() {
              @Override
              public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                  Products products = dataSnapshot.getValue(Products.class);
                  binding.productNameDetails.setText("Name : " + products.getPname());
                  binding.productPriceDetails.setText("Price : Rs." + products.getPrice());
                  binding.productDescriptionDetails.setText(
                      "Description: " + products.getDescription());
                  ImageLoader.load(products.getImage(), binding.productImageDetail);
                }
              }

              @Override
              public void onCancelled(@NonNull DatabaseError databaseError) {}
            });
  }
}
