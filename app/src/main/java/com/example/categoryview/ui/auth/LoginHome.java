package com.example.categoryview.ui.auth;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.databinding.ActivityLoginHomeBinding;
import com.example.categoryview.util.Navigator;

/** Landing screen that routes users to login or registration. */
public class LoginHome extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityLoginHomeBinding binding = ActivityLoginHomeBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.mainLoginBtn.setOnClickListener(view -> Navigator.open(this, LoginActivity.class));
    binding.mainJoinNowBtn.setOnClickListener(view -> Navigator.open(this, RegisterActivity.class));
  }
}
