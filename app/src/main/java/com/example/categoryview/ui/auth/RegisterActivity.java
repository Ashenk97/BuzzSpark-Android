package com.example.categoryview.ui.auth;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.databinding.ActivityRegister2Binding;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.LoadingDialog;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

/** Creates a customer account under the Users node keyed by phone number. */
public class RegisterActivity extends AppCompatActivity {

  private ActivityRegister2Binding binding;
  private LoadingDialog loadingBar;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityRegister2Binding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    loadingBar = new LoadingDialog(this);
    binding.registerBtn.setOnClickListener(view -> createAccount());
  }

  private void createAccount() {
    String name = binding.registerNameInput.getText().toString();
    String phone = binding.registerPhoneInput.getText().toString();
    String password = binding.registerPasswordInput.getText().toString();

    if (InputValidator.isEmpty(name)) {
      Toasts.shortMessage(this, "Please write your name...");
    } else if (InputValidator.isEmpty(phone)) {
      Toasts.shortMessage(this, "Please write your phone number...");
    } else if (InputValidator.isEmpty(password)) {
      Toasts.shortMessage(this, "Please write your password...");
    } else {
      loadingBar.show("Create Account", "Please wait, while we are checking the credentials.");
      validatePhoneNumber(name, phone, password);
    }
  }

  private void validatePhoneNumber(String name, String phone, String password) {
    DatabaseReference rootRef = FirebaseDatabase.getInstance().getReference();
    rootRef.addListenerForSingleValueEvent(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            if (!(dataSnapshot.child(AppConfig.NODE_USERS).child(phone).exists())) {
              Map<String, Object> userdataMap = new HashMap<>();
              userdataMap.put(AppConfig.FIELD_PHONE, phone);
              userdataMap.put(AppConfig.FIELD_PASSWORD, password);
              userdataMap.put(AppConfig.FIELD_NAME, name);

              rootRef
                  .child(AppConfig.NODE_USERS)
                  .child(phone)
                  .updateChildren(userdataMap)
                  .addOnCompleteListener(
                      task -> {
                        if (task.isSuccessful()) {
                          Toasts.shortMessage(
                              RegisterActivity.this,
                              "Congratulations, your account has been created.");
                          loadingBar.dismiss();
                          Navigator.open(RegisterActivity.this, LoginActivity.class);
                        } else {
                          loadingBar.dismiss();
                          Toasts.shortMessage(
                              RegisterActivity.this,
                              "Network Error: Please try again after some time...");
                        }
                      });
            } else {
              Toasts.shortMessage(RegisterActivity.this, "This " + phone + " already exists.");
              loadingBar.dismiss();
              Toasts.shortMessage(
                  RegisterActivity.this, "Please try again using another Phone Number.");
              Navigator.open(RegisterActivity.this, LoginHome.class);
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }
}
