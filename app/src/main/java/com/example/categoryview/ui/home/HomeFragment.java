package com.example.categoryview.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.categoryview.databinding.FragmentHomeBinding;

/** Placeholder fragment shown when the Home tab is selected. */
public class HomeFragment extends Fragment {

  public HomeFragment() {}

  @Override
  public View onCreateView(
      @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    return FragmentHomeBinding.inflate(inflater, container, false).getRoot();
  }
}
