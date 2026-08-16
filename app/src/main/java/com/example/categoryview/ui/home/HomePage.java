package com.example.categoryview.ui.home;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import com.example.categoryview.R;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.databinding.ActivityHomePageBinding;
import com.example.categoryview.ui.cart.CartActivity;
import com.example.categoryview.ui.catalog.CategoryView;
import com.example.categoryview.ui.catalog.SearchProduct;
import com.example.categoryview.ui.profile.ProfileDash;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.google.android.material.navigation.NavigationBarView;

/** Customer home screen with a rotating banner and bottom navigation. */
public class HomePage extends AppCompatActivity
    implements NavigationBarView.OnItemSelectedListener {

  private final int[] bannerImages =
      new int[] {R.drawable.art6, R.drawable.art2, R.drawable.art5, R.drawable.art1};
  private final Handler bannerHandler = new Handler(Looper.getMainLooper());
  private ActivityHomePageBinding binding;
  private int bannerIndex;
  private final Runnable bannerAdvance =
      new Runnable() {
        @Override
        public void run() {
          if (binding == null || bannerImages.length == 0) {
            return;
          }
          bannerIndex = (bannerIndex + 1) % bannerImages.length;
          binding.carouselView.setCurrentItem(bannerIndex, true);
          bannerHandler.postDelayed(this, AppConfig.BANNER_SLIDE_INTERVAL_MS);
        }
      };

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityHomePageBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.carouselView.setAdapter(
        new BannerAdapter(bannerImages, position -> Toasts.shortMessage(this, "BUZZ-SPARK")));
    binding.btmNav.setOnItemSelectedListener(this);
    binding.btmNav.setSelectedItemId(R.id.home);
  }

  @Override
  protected void onStart() {
    super.onStart();
    bannerHandler.removeCallbacks(bannerAdvance);
    bannerHandler.postDelayed(bannerAdvance, AppConfig.BANNER_SLIDE_INTERVAL_MS);
  }

  @Override
  protected void onStop() {
    bannerHandler.removeCallbacks(bannerAdvance);
    super.onStop();
  }

  @Override
  public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
    int id = menuItem.getItemId();
    if (id == R.id.home) {
      HomeFragment fragment = new HomeFragment();
      FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
      fragmentTransaction.replace(R.id.frame_layout, fragment);
      fragmentTransaction.commit();
      return true;
    }
    if (id == R.id.categories) {
      Navigator.open(this, CategoryView.class);
      return false;
    }
    if (id == R.id.cart) {
      Navigator.open(this, CartActivity.class);
      return false;
    }
    if (id == R.id.searchFunction) {
      Navigator.open(this, SearchProduct.class);
      return false;
    }
    if (id == R.id.profile) {
      Navigator.open(this, ProfileDash.class);
      return false;
    }
    return true;
  }
}
