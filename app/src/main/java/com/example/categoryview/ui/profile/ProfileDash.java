package com.example.categoryview.ui.profile;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.databinding.ActivityProfileDashBinding;
import com.example.categoryview.util.Navigator;

/** Profile hub for adding or updating account details. */
public class ProfileDash extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityProfileDashBinding binding = ActivityProfileDashBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.addProfileDetailsBtn.setOnClickListener(
        view -> Navigator.open(this, AddAccountDetails.class));
    binding.profileDetailsMaintainBtn.setOnClickListener(
        view -> Navigator.open(this, AccountMaintain.class));
  }
}
