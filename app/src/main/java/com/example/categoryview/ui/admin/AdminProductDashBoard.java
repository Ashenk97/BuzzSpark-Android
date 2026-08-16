package com.example.categoryview.ui.admin;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.databinding.ActivityAdminProductDashBoardBinding;
import com.example.categoryview.ui.auth.LoginActivity;
import com.example.categoryview.ui.catalog.ProductListView;
import com.example.categoryview.util.Navigator;

/** Admin landing dashboard for adding, maintaining, and signing out. */
public class AdminProductDashBoard extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityAdminProductDashBoardBinding binding =
        ActivityAdminProductDashBoardBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.maintainBtn.setOnClickListener(
        view -> {
          Navigator.open(this, ProductListView.class, AppConfig.EXTRA_ADMIN, AppConfig.ADMIN_TYPE);
          finish();
        });
    binding.logoutBtn.setOnClickListener(view -> Navigator.open(this, LoginActivity.class));
  }

  /** Called from XML {@code android:onClick}. */
  public void AdminCategoryView(View view) {
    Navigator.open(this, AdminCategoryView.class);
  }
}
