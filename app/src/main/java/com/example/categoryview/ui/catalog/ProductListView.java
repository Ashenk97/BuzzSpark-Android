package com.example.categoryview.ui.catalog;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.data.model.Products;
import com.example.categoryview.databinding.ActivityProductListViewBinding;
import com.example.categoryview.databinding.ActivityProductViewBinding;
import com.example.categoryview.ui.admin.AdminMaintainProducts;
import com.example.categoryview.ui.viewholder.ProductViewHolder;
import com.example.categoryview.util.ImageLoader;
import com.example.categoryview.util.Navigator;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

/** Lists all products. Admin extra routes taps to product maintenance; otherwise opens details. */
public class ProductListView extends AppCompatActivity {

  private ActivityProductListViewBinding binding;
  private String type = "";

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityProductListViewBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    Intent intent = getIntent();
    Bundle bundle = intent.getExtras();
    if (bundle != null) {
      type = getIntent().getExtras().get(AppConfig.EXTRA_ADMIN).toString();
    }

    binding.recyclerMenu.setHasFixedSize(true);
    binding.recyclerMenu.setLayoutManager(new LinearLayoutManager(this));
  }

  @Override
  protected void onStart() {
    super.onStart();
    FirebaseRecyclerOptions<Products> options =
        new FirebaseRecyclerOptions.Builder<Products>()
            .setQuery(FirebasePaths.products(), Products.class)
            .build();

    FirebaseRecyclerAdapter<Products, ProductViewHolder> adapter =
        new FirebaseRecyclerAdapter<Products, ProductViewHolder>(options) {
          @Override
          protected void onBindViewHolder(
              @NonNull ProductViewHolder holder, int position, @NonNull Products model) {
            holder.binding.productName.setText(model.getPname());
            holder.binding.productDescription.setText(model.getDescription());
            holder.binding.productPrice.setText("Price = Rs." + model.getPrice());
            ImageLoader.load(model.getImage(), holder.binding.productImage);
            holder.itemView.setOnClickListener(
                view -> {
                  if (type.equals(AppConfig.ADMIN_TYPE)) {
                    Navigator.open(
                        ProductListView.this,
                        AdminMaintainProducts.class,
                        AppConfig.EXTRA_PID,
                        model.getPid());
                  } else {
                    Navigator.open(
                        ProductListView.this,
                        ProductDetailView.class,
                        AppConfig.EXTRA_PID,
                        model.getPid());
                  }
                });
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
    binding.recyclerMenu.setAdapter(adapter);
    adapter.startListening();
  }
}
