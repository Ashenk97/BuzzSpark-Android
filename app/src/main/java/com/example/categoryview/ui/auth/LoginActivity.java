package com.example.categoryview.ui.auth;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.model.Users;
import com.example.categoryview.data.session.SessionManager;
import com.example.categoryview.databinding.ActivityLoginBinding;
import com.example.categoryview.ui.admin.AdminProductDashBoard;
import com.example.categoryview.ui.home.HomePage;
import com.example.categoryview.util.InputValidator;
import com.example.categoryview.util.LoadingDialog;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

/** Phone/password login against the Users or Admins Firebase nodes. */
public class LoginActivity extends AppCompatActivity {

  private ActivityLoginBinding binding;
  private LoadingDialog loadingBar;
  private String parentDbName = AppConfig.NODE_USERS;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityLoginBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    loadingBar = new LoadingDialog(this);

    binding.loginBtn.setOnClickListener(view -> loginUser());
    binding.adminPanelLink.setOnClickListener(
        view -> {
          binding.loginBtn.setText("Login Admin");
          binding.adminPanelLink.setVisibility(View.INVISIBLE);
          binding.notAdminPanelLink.setVisibility(View.VISIBLE);
          parentDbName = AppConfig.NODE_ADMINS;
        });
    binding.notAdminPanelLink.setOnClickListener(
        view -> {
          binding.loginBtn.setText("Login");
          binding.adminPanelLink.setVisibility(View.VISIBLE);
          binding.notAdminPanelLink.setVisibility(View.INVISIBLE);
          parentDbName = AppConfig.NODE_USERS;
        });
  }

  private void loginUser() {
    String phone = binding.loginPhoneInput.getText().toString();
    String password = binding.loginPasswordInput.getText().toString();

    if (InputValidator.isEmpty(phone)) {
      Toasts.shortMessage(this, "Please enter your phone number...");
    } else if (InputValidator.isEmpty(password)) {
      Toasts.shortMessage(this, "Please enter your password...");
    } else {
      loadingBar.show("Login Account", "Please wait, while we are checking the credentials.");
      allowAccessToAccount(phone, password);
    }
  }

  private void allowAccessToAccount(String phone, String password) {
    DatabaseReference rootRef = FirebaseDatabase.getInstance().getReference();
    rootRef.addListenerForSingleValueEvent(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            if (dataSnapshot.child(parentDbName).child(phone).exists()) {
              Users usersData = dataSnapshot.child(parentDbName).child(phone).getValue(Users.class);
              if (usersData.getPhone().equals(phone)) {
                if (usersData.getPassword().equals(password)) {
                  if (parentDbName.equals(AppConfig.NODE_ADMINS)) {
                    Toasts.shortMessage(
                        LoginActivity.this, "Welcome Admin, you are logged in Successfully...");
                    loadingBar.dismiss();
                    Navigator.open(LoginActivity.this, AdminProductDashBoard.class);
                  } else if (parentDbName.equals(AppConfig.NODE_USERS)) {
                    Toasts.shortMessage(LoginActivity.this, "logged in Successfully...");
                    loadingBar.dismiss();
                    SessionManager.currentOnlineUser = usersData;
                    Navigator.open(LoginActivity.this, HomePage.class);
                  }
                } else {
                  loadingBar.dismiss();
                  Toasts.shortMessage(LoginActivity.this, "Password is incorrect.");
                }
              }
            } else {
              Toasts.shortMessage(
                  LoginActivity.this, "Account with this " + phone + " number do not exists.");
              loadingBar.dismiss();
            }
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }
}
