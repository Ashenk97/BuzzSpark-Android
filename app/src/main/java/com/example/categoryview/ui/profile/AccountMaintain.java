package com.example.categoryview.ui.profile;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ActivityAccountMaintainBinding;
import com.example.categoryview.ui.admin.AdminProductDashBoard;
import com.example.categoryview.ui.auth.LoginActivity;
import com.example.categoryview.ui.catalog.CategoryView;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

/** Updates profile data under the Profiles node. Delete uses the original uninitialized ref. */
public class AccountMaintain extends AppCompatActivity {

  private ActivityAccountMaintainBinding binding;
  private DatabaseReference userRef;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityAccountMaintainBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.updateProfileBtn.setOnClickListener(view -> updateProfile());
    binding.deleteProfileBtn.setOnClickListener(view -> deleteProfile());
  }

  private void deleteProfile() {
    userRef
        .removeValue()
        .addOnCompleteListener(
            task -> {
              Navigator.open(AccountMaintain.this, AdminProductDashBoard.class);
              finish();
              Toasts.shortMessage(
                  AccountMaintain.this, "The Product has been Deleted Successfully");
            });
  }

  private void updateProfile() {
    String name = binding.updateNameTxt.getText().toString();
    String birthday = binding.updateBirthday.getText().toString();
    String address = binding.updateAddress.getText().toString();
    String phone = binding.updatePhone.getText().toString();
    String gender = binding.updateGender.getText().toString();

    if (InputValidator.isEmpty(name)) {
      Toasts.shortMessage(this, "Please Enter Your Name..");
    } else if (InputValidator.isEmpty(birthday)) {
      Toasts.shortMessage(this, "Please Enter Your Birthday..");
    } else if (InputValidator.isEmpty(address)) {
      Toasts.shortMessage(this, "Please Enter Your Address..");
    } else if (InputValidator.isEmpty(phone)) {
      Toasts.shortMessage(this, "Please Enter Your Phone..");
    } else if (InputValidator.isEmpty(gender)) {
      Toasts.shortMessage(this, "Please Enter Your Gender..");
    } else {
      validateDetails(name, birthday, address, phone, gender);
    }
  }

  private void validateDetails(
      String name, String birthday, String address, String phone, String gender) {
    DatabaseReference ref = FirebasePaths.root();
    ref.addListenerForSingleValueEvent(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            if (!(dataSnapshot.child(AppConfig.NODE_PROFILES).child(name).exists())) {
              Map<String, Object> userdataMap = new HashMap<>();
              userdataMap.put(AppConfig.FIELD_NAME, name);
              userdataMap.put(AppConfig.FIELD_BIRTHDAY, birthday);
              userdataMap.put(AppConfig.FIELD_ADDRESS, address);
              userdataMap.put(AppConfig.FIELD_PHONE, phone);
              userdataMap.put(AppConfig.FIELD_GENDER, gender);

              ref.child(AppConfig.NODE_PROFILES)
                  .child(name)
                  .updateChildren(userdataMap)
                  .addOnCompleteListener(
                      task -> {
                        if (task.isSuccessful()) {
                          Toasts.shortMessage(
                              AccountMaintain.this, "Your Profile Detail has added Successfully..");
                          Navigator.open(AccountMaintain.this, CategoryView.class);
                        } else {
                          Toasts.shortMessage(AccountMaintain.this, "Network error..");
                        }
                      });
            } else {
              Navigator.open(AccountMaintain.this, LoginActivity.class);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }
}
