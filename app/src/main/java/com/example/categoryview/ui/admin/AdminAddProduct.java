package com.example.categoryview.ui.admin;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ActivityAdminAddProductBinding;
import com.example.categoryview.util.DateFormats;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.LoadingDialog;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import java.util.HashMap;
import java.util.Map;

/** Admin flow to pick an image, upload it to Storage, and write a Products document. */
public class AdminAddProduct extends AppCompatActivity {

  private ActivityAdminAddProductBinding binding;
  private LoadingDialog loadingBar;
  private String categoryName;
  private String description;
  private String price;
  private String pname;
  private String saveCurrentDate;
  private String saveCurrentTime;
  private Uri imageUri;
  private String productRandomKey;
  private String downloadImageURL;
  private StorageReference productImagesRef;
  private DatabaseReference productsRef;

  private final ActivityResultLauncher<Intent> galleryLauncher =
      registerForActivityResult(
          new ActivityResultContracts.StartActivityForResult(),
          result -> {
            if (result.getResultCode() == RESULT_OK
                && result.getData() != null
                && result.getData().getData() != null) {
              imageUri = result.getData().getData();
              binding.selectProductImage.setImageURI(imageUri);
            }
          });

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityAdminAddProductBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    categoryName = getIntent().getExtras().get(AppConfig.EXTRA_CATEGORY).toString();
    productImagesRef = FirebasePaths.productImages();
    productsRef = FirebasePaths.products();
    loadingBar = new LoadingDialog(this);

    binding.selectProductImage.setOnClickListener(view -> openGallery());
    binding.addNewProduct.setOnClickListener(view -> validateProductData());
  }

  private void openGallery() {
    Intent galleryIntent = new Intent();
    galleryIntent.setAction(Intent.ACTION_GET_CONTENT);
    galleryIntent.setType("image/*");
    galleryLauncher.launch(galleryIntent);
  }

  private void validateProductData() {
    description = binding.productDescription.getText().toString();
    price = binding.productPrice.getText().toString();
    pname = binding.productName.getText().toString();

    if (imageUri == null) {
      Toasts.shortMessage(this, "Product Image is mandatory.");
    } else if (InputValidator.isEmpty(description)) {
      Toasts.shortMessage(this, "Please Enter Product Description.");
    } else if (InputValidator.isEmpty(price)) {
      Toasts.shortMessage(this, "Please Enter Product Price.");
    } else if (InputValidator.isEmpty(pname)) {
      Toasts.shortMessage(this, "Please Enter Product Name.");
    } else {
      storeImageInformation();
    }
  }

  private void storeImageInformation() {
    loadingBar.show("Adding New Product", "Please wait while we are adding new Product.");
    saveCurrentDate = DateFormats.nowDate();
    saveCurrentTime = DateFormats.nowTime();
    productRandomKey = saveCurrentDate + saveCurrentTime;

    StorageReference filePath =
        productImagesRef.child(imageUri.getLastPathSegment() + productRandomKey + ".jpg");
    UploadTask uploadTask = filePath.putFile(imageUri);

    uploadTask
        .addOnFailureListener(
            e -> {
              Toasts.shortMessage(AdminAddProduct.this, "Error : " + e.toString());
              loadingBar.dismiss();
            })
        .addOnSuccessListener(
            taskSnapshot -> {
              Toasts.shortMessage(AdminAddProduct.this, "Product Image uploaded Successfully.");
              uploadTask
                  .continueWithTask(
                      task -> {
                        if (!task.isSuccessful()) {
                          throw task.getException();
                        }
                        downloadImageURL = filePath.getDownloadUrl().toString();
                        return filePath.getDownloadUrl();
                      })
                  .addOnCompleteListener(
                      task -> {
                        if (task.isSuccessful()) {
                          downloadImageURL = task.getResult().toString();
                          Toasts.shortMessage(
                              AdminAddProduct.this, "Got Product image URL successfully.");
                          saveProductInfoToDataBase();
                        }
                      });
            });
  }

  private void saveProductInfoToDataBase() {
    Map<String, Object> productMap = new HashMap<>();
    productMap.put(AppConfig.FIELD_PID, productRandomKey);
    productMap.put(AppConfig.FIELD_DATE, saveCurrentDate);
    productMap.put(AppConfig.FIELD_TIME, saveCurrentTime);
    productMap.put(AppConfig.FIELD_DESCRIPTION, description);
    productMap.put(AppConfig.FIELD_IMAGE, downloadImageURL);
    productMap.put(AppConfig.FIELD_CATEGORY, categoryName);
    productMap.put(AppConfig.FIELD_PRICE, price);
    productMap.put(AppConfig.FIELD_PNAME, pname);

    productsRef
        .child(productRandomKey)
        .updateChildren(productMap)
        .addOnCompleteListener(
            task -> {
              if (task.isSuccessful()) {
                Navigator.open(AdminAddProduct.this, AdminCategoryView.class);
                loadingBar.dismiss();
                Toasts.shortMessage(AdminAddProduct.this, "Product Added Successfully");
              } else {
                loadingBar.dismiss();
                Toasts.shortMessage(
                    AdminAddProduct.this, "Error :" + task.getException().toString());
              }
            });
  }
}
