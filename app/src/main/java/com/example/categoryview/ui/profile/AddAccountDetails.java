package com.example.categoryview.ui.profile;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ActivityAddAccountDetailsBinding;
import com.example.categoryview.ui.admin.AdminProductDashBoard;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

/** Writes a profile document under the Profile node keyed by name. */
public class AddAccountDetails extends AppCompatActivity {

  private ActivityAddAccountDetailsBinding binding;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityAddAccountDetailsBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    binding.save.setOnClickListener(view -> createProfile());
  }

  private void createProfile() {
    String name = binding.nameTxt.getText().toString();
    String birthday = binding.birthday.getText().toString();
    String address = binding.address.getText().toString();
    String phone = binding.phone.getText().toString();
    String gender = binding.gender.getText().toString();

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
            if (!(dataSnapshot.child(AppConfig.NODE_PROFILE).child(name).exists())) {
              Map<String, Object> userdataMap = new HashMap<>();
              userdataMap.put(AppConfig.FIELD_NAME, name);
              userdataMap.put(AppConfig.FIELD_BIRTHDAY, birthday);
              userdataMap.put(AppConfig.FIELD_ADDRESS, address);
              userdataMap.put(AppConfig.FIELD_PHONE, phone);
              userdataMap.put(AppConfig.FIELD_GENDER, gender);

              ref.child(AppConfig.NODE_PROFILE)
                  .child(name)
                  .updateChildren(userdataMap)
                  .addOnCompleteListener(
                      task -> {
                        if (task.isSuccessful()) {
                          Toasts.shortMessage(
                              AddAccountDetails.this,
                              "Your Profile Detail has added Successfully..");
                          Navigator.open(AddAccountDetails.this, AdminProductDashBoard.class);
                        } else {
                          Toasts.shortMessage(AddAccountDetails.this, "Network error..");
                        }
                      });
            } else {
              Navigator.open(AddAccountDetails.this, AdminProductDashBoard.class);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }
}
