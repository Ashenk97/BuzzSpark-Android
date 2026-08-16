package com.example.categoryview.ui.cart;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.data.session.SessionManager;
import com.example.categoryview.databinding.ActivityConfirmFinalOrderBinding;
import com.example.categoryview.ui.catalog.ProductListView;
import com.example.categoryview.util.DateFormats;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.HashMap;
import java.util.Map;

/** Collects shipment details and writes the order, then clears the user cart view. */
public class ConfirmFinalOrderActivity extends AppCompatActivity {

  private ActivityConfirmFinalOrderBinding binding;
  private String totalAmount = "";

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityConfirmFinalOrderBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    totalAmount = getIntent().getStringExtra(AppConfig.EXTRA_TOTAL_PRICE);
    Toasts.shortMessage(this, "Total Price = LKR " + totalAmount);

    binding.confirmFinalOrderBtn.setOnClickListener(view -> check());
    binding.buyBtn.setOnClickListener(view -> Navigator.open(this, OrderSuccessfullActivity.class));
  }

  private void check() {
    if (InputValidator.isEmpty(binding.shipmentName.getText().toString())) {
      Toasts.shortMessage(this, "Please provide your full name.");
    } else if (InputValidator.isEmpty(binding.shipmentPhoneNumber.getText().toString())) {
      Toasts.shortMessage(this, "Please provide your phone number.");
    } else if (InputValidator.isEmpty(binding.shipmentAddress.getText().toString())) {
      Toasts.shortMessage(this, "Please provide your address.");
    } else if (InputValidator.isEmpty(binding.shipmentCity.getText().toString())) {
      Toasts.shortMessage(this, "Please provide your city.");
    } else {
      confirmOrder();
    }
  }

  private void confirmOrder() {
    String saveCurrentDate = DateFormats.nowDate();
    String saveCurrentTime = DateFormats.nowTimeUsingDatePattern();
    DatabaseReference ordersRef = FirebasePaths.orders(SessionManager.currentOnlineUser.getPhone());

    Map<String, Object> ordersMap = new HashMap<>();
    ordersMap.put(AppConfig.FIELD_TOTAL_AMOUNT, totalAmount);
    ordersMap.put(AppConfig.FIELD_CHAT_NAME, binding.shipmentName.getText().toString());
    ordersMap.put("phone", binding.shipmentPhoneNumber.getText().toString());
    ordersMap.put("address", binding.shipmentAddress.getText().toString());
    ordersMap.put(AppConfig.FIELD_CITY, binding.shipmentCity.getText().toString());
    ordersMap.put(AppConfig.FIELD_DATE, saveCurrentDate);
    ordersMap.put(AppConfig.FIELD_TIME, saveCurrentTime);
    ordersMap.put(AppConfig.FIELD_STATE, AppConfig.ORDER_STATE_NOT_DELIVERED);

    ordersRef
        .updateChildren(ordersMap)
        .addOnCompleteListener(
            task -> {
              if (task.isSuccessful()) {
                FirebaseDatabase.getInstance()
                    .getReference()
                    .child(AppConfig.NODE_CART_LIST)
                    .child(AppConfig.NODE_USER_VIEW)
                    .child(SessionManager.currentOnlineUser.getPhone())
                    .removeValue()
                    .addOnCompleteListener(
                        cartTask -> {
                          if (cartTask.isSuccessful()) {
                            Toasts.shortMessage(
                                ConfirmFinalOrderActivity.this,
                                "Your final order has been placed successfully.");
                            Intent intent =
                                new Intent(ConfirmFinalOrderActivity.this, ProductListView.class);
                            intent.addFlags(
                                Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                          }
                        });
              }
            });
  }
}
