package com.example.categoryview.ui.admin;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.databinding.ActivityAdminCategoryViewBinding;
import com.example.categoryview.util.Navigator;

/** Admin category picker that opens add-product with the selected category extra. */
public class AdminCategoryView extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityAdminCategoryViewBinding binding =
        ActivityAdminCategoryViewBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    bindCategory(binding.PaintingsImage, "Paintings");
    bindCategory(binding.Sculptres, "Sculptures");
    bindCategory(binding.DrawingsImage, "Drawings");
    bindCategory(binding.PhotographsImage, "Photographs");
    bindCategory(binding.PostersImage, "Posters");
    bindCategory(binding.PrintsImage, "Prints");
  }

  private void bindCategory(ImageView image, String category) {
    image.setOnClickListener(
        (View view) ->
            Navigator.open(this, AdminAddProduct.class, AppConfig.EXTRA_CATEGORY, category));
  }
}
