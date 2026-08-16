package com.example.categoryview.ui.catalog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.data.model.Products;
import com.example.categoryview.databinding.ActivityProductViewBinding;
import com.example.categoryview.databinding.ActivitySearchProductBinding;
import com.example.categoryview.ui.admin.AdminMaintainProducts;
import com.example.categoryview.ui.viewholder.ProductViewHolder;
import com.example.categoryview.util.ImageLoader;
import com.example.categoryview.util.Navigator;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

/**
 * Product name prefix search. Result taps still open admin maintenance, matching original behavior.
 */
public class SearchProduct extends AppCompatActivity {

  private ActivitySearchProductBinding binding;
  private String searchInput;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivitySearchProductBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.searchList.setLayoutManager(new LinearLayoutManager(this));
    binding.searchBtn.setOnClickListener(
        view -> {
          searchInput = binding.searchProductName.getText().toString();
          onStart();
        });
  }

  @Override
  protected void onStart() {
    super.onStart();
    FirebaseRecyclerOptions<Products> options =
        new FirebaseRecyclerOptions.Builder<Products>()
            .setQuery(
                FirebasePaths.products().orderByChild(AppConfig.FIELD_PNAME).startAt(searchInput),
                Products.class)
            .build();

    FirebaseRecyclerAdapter<Products, ProductViewHolder> adapter =
        new FirebaseRecyclerAdapter<Products, ProductViewHolder>(options) {
          @Override
          protected void onBindViewHolder(
              @NonNull ProductViewHolder holder, int i, Products model) {
            holder.binding.productName.setText(model.getPname());
            holder.binding.productDescription.setText(model.getDescription());
            holder.binding.productPrice.setText("Price = Rs." + model.getPrice());
            ImageLoader.load(model.getImage(), holder.binding.productImage);
            holder.itemView.setOnClickListener(
                view ->
                    Navigator.open(
                        SearchProduct.this,
                        AdminMaintainProducts.class,
                        AppConfig.EXTRA_PID,
                        model.getPid()));
          }

          @NonNull
          @Override
          public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ActivityProductViewBinding itemBinding =
                ActivityProductViewBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new ProductViewHolder(itemBinding);
          }
        };
    binding.searchList.setAdapter(adapter);
    adapter.startListening();
  }
}
