package com.example.categoryview.ui.catalog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.R;
import com.example.categoryview.databinding.ActivityCategoryViewBinding;
import com.example.categoryview.ui.cart.CartActivity;
import com.example.categoryview.util.Navigator;

/** Customer category grid. Each tile opens the product list, matching the original navigation. */
public class CategoryView extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityCategoryViewBinding binding = ActivityCategoryViewBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.textView.setText(R.string.category);
    View.OnClickListener openList = view -> Navigator.open(this, ProductListView.class);
    for (ImageView image :
        new ImageView[] {
          binding.PaintingsImage,
          binding.SculputresImage,
          binding.DrawingsImage,
          binding.PhotographsImage,
          binding.PostersImage,
          binding.PrintsImage
        }) {
      image.setOnClickListener(openList);
    }
    binding.cart.setOnClickListener(view -> Navigator.open(this, CartActivity.class));
  }

  /** Called from XML {@code android:onClick}. */
  public void catDetailView(View view) {
    Navigator.open(this, ProductListView.class);
  }
}
