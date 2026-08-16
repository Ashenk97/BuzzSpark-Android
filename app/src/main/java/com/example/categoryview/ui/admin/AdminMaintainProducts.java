package com.example.categoryview.ui.admin;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ActivityAdminMaintainProductsBinding;
import com.example.categoryview.util.ImageLoader;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

/** Admin edit/delete screen for a single product keyed by pid. */
public class AdminMaintainProducts extends AppCompatActivity {

  private ActivityAdminMaintainProductsBinding binding;
  private String productID = "";
  private DatabaseReference productRef;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityAdminMaintainProductsBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    productID = getIntent().getStringExtra(AppConfig.EXTRA_PID);
    productRef = FirebasePaths.products().child(productID);

    displaySpecificProductInfo();
    binding.applyChangesBtn.setOnClickListener(view -> applyChanges());
    binding.deleteProductBtn.setOnClickListener(view -> deleteThisProduct());
  }

  private void deleteThisProduct() {
    productRef
        .removeValue()
        .addOnCompleteListener(
            task -> {
              Navigator.open(AdminMaintainProducts.this, AdminProductDashBoard.class);
              finish();
              Toasts.shortMessage(
                  AdminMaintainProducts.this, "The Product has been Deleted Successfully");
            });
  }

  private void applyChanges() {
    String pName = binding.productNameMaintain.getText().toString();
    String pDescription = binding.productDescriptionMaintain.getText().toString();
    String pPrice = binding.productPriceMaintain.getText().toString();

    if (pName.equals("")) {
      Toasts.shortMessage(this, "Enter Product Name");
    } else if (pPrice.equals("")) {
      Toasts.shortMessage(this, "Enter Product Price");
    } else if (pDescription.equals("")) {
      Toasts.shortMessage(this, "Enter Product Description");
    } else {
      Map<String, Object> productMap = new HashMap<>();
      productMap.put(AppConfig.FIELD_PID, productID);
      productMap.put(AppConfig.FIELD_DESCRIPTION, pDescription);
      productMap.put(AppConfig.FIELD_PRICE, pPrice);
      productMap.put(AppConfig.FIELD_PNAME, pName);

      productRef
          .updateChildren(productMap)
          .addOnCompleteListener(
              task -> {
                if (task.isSuccessful()) {
                  Toasts.shortMessage(AdminMaintainProducts.this, "Changes Applied Successfully");
                  Navigator.open(AdminMaintainProducts.this, AdminProductDashBoard.class);
                  finish();
                }
              });
    }
  }

  private void displaySpecificProductInfo() {
    productRef.addValueEventListener(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            if (dataSnapshot.exists()) {
              String pName = dataSnapshot.child(AppConfig.FIELD_PNAME).getValue().toString();
              String pPrice = dataSnapshot.child(AppConfig.FIELD_PRICE).getValue().toString();
              String pDescription =
                  dataSnapshot.child(AppConfig.FIELD_DESCRIPTION).getValue().toString();
              String pImage = dataSnapshot.child(AppConfig.FIELD_IMAGE).getValue().toString();

              binding.productNameMaintain.setText(pName);
              binding.productDescriptionMaintain.setText(pDescription);
              binding.productPriceMaintain.setText(pPrice);
              ImageLoader.load(pImage, binding.productImageMaintain);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }
}
