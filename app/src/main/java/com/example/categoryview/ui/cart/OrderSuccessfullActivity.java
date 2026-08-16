package com.example.categoryview.ui.cart;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.databinding.ActivityOrderSuccessfullBinding;
import com.example.categoryview.ui.home.HomePage;
import com.example.categoryview.util.Navigator;

/** Confirmation screen shown after the buy shortcut on checkout. */
public class OrderSuccessfullActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityOrderSuccessfullBinding binding =
        ActivityOrderSuccessfullBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    binding.backHomeBtn.setOnClickListener(view -> Navigator.open(this, HomePage.class));
  }
}
