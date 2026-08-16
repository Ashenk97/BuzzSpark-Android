package com.example.categoryview.ui.catalog;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.R;
import com.example.categoryview.databinding.ActivityCategoryDetailedViewBinding;
import com.example.categoryview.util.Navigator;

/** Static category detail labels from string resources. */
public class CategoryDetailedView extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityCategoryDetailedViewBinding binding =
        ActivityCategoryDetailedViewBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.textView8.setText(R.string.type);
    binding.textView9.setText(R.string.desc);
    binding.textView10.setText(R.string.price);
    binding.textView11.setText(R.string.desc);
    binding.textView12.setText(R.string.price);
    binding.textView13.setText(R.string.desc);
    binding.textView14.setText(R.string.price);
    binding.textView15.setText(R.string.desc);
    binding.textView16.setText(R.string.price);
  }

  /** Called from XML {@code android:onClick}. */
  public void ItemView(View view) {
    Navigator.open(this, ProductListView.class);
  }
}
