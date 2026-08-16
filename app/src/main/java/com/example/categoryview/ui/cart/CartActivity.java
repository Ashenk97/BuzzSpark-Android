package com.example.categoryview.ui.cart;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.data.model.Cart;
import com.example.categoryview.data.session.SessionManager;
import com.example.categoryview.databinding.ActivityCartBinding;
import com.example.categoryview.databinding.CartItemsLayoutBinding;
import com.example.categoryview.ui.catalog.CategoryView;
import com.example.categoryview.ui.catalog.ProductDetailView;
import com.example.categoryview.ui.viewholder.CartViewHolder;
import com.example.categoryview.util.Navigator;
import com.example.categoryview.util.Toasts;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;

/** Customer cart list, line-item actions, and checkout hand-off. */
public class CartActivity extends AppCompatActivity {

  private ActivityCartBinding binding;
  private final String getPrice = AppConfig.CART_LINE_PRICE;
  private int overTotalPrice = 0;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityCartBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    binding.cartList.setHasFixedSize(true);
    binding.cartList.setLayoutManager(new LinearLayoutManager(this));

    binding.nextProcessBtn.setOnClickListener(
        view -> {
          binding.totalPrice.setText("Total Price = LKR " + String.valueOf(overTotalPrice));
          Intent intent = new Intent(CartActivity.this, ConfirmFinalOrderActivity.class);
          intent.putExtra(AppConfig.EXTRA_TOTAL_PRICE, String.valueOf(overTotalPrice));
          startActivity(intent);
          finish();
        });
  }

  @Override
  protected void onStart() {
    super.onStart();
    DatabaseReference cartListRef = FirebasePaths.cartList();
    FirebaseRecyclerOptions<Cart> options =
        new FirebaseRecyclerOptions.Builder<Cart>()
            .setQuery(
                cartListRef
                    .child(AppConfig.NODE_USER_VIEW)
                    .child(SessionManager.currentOnlineUser.getPhone())
                    .child(AppConfig.NODE_PRODUCTS),
                Cart.class)
            .build();

    FirebaseRecyclerAdapter<Cart, CartViewHolder> adapter =
        new FirebaseRecyclerAdapter<Cart, CartViewHolder>(options) {
          @Override
          protected void onBindViewHolder(
              @NonNull CartViewHolder holder, int position, @NonNull Cart model) {
            holder.binding.cartProductPrice.setText("LKR " + model.getPrice());
            holder.binding.cartProductName.setText(model.getPname());

            int oneTypeProductPrice = Integer.valueOf(getPrice);
            overTotalPrice = overTotalPrice + oneTypeProductPrice;

            holder.itemView.setOnClickListener(
                view -> {
                  CharSequence[] dialogOptions = new CharSequence[] {"Product Details", "Remove"};
                  AlertDialog.Builder builder = new AlertDialog.Builder(CartActivity.this);
                  builder.setTitle("Cart Options: ");
                  builder.setItems(
                      dialogOptions,
                      (dialogInterface, i) -> {
                        if (i == 0) {
                          Navigator.open(
                              CartActivity.this,
                              ProductDetailView.class,
                              AppConfig.EXTRA_PID,
                              model.getPid());
                        }
                        if (i == 1) {
                          cartListRef
                              .child(AppConfig.NODE_USER_VIEW)
                              .child(SessionManager.currentOnlineUser.getPhone())
                              .child(AppConfig.NODE_PRODUCTS)
                              .child(model.getPid())
                              .removeValue()
                              .addOnCompleteListener(
                                  task -> {
                                    if (task.isSuccessful()) {
                                      Toasts.shortMessage(
                                          CartActivity.this, "Item removed successfully.");
                                      Navigator.open(CartActivity.this, CategoryView.class);
                                    }
                                  });
                        }
                      });
                  builder.show();
                });
          }

          @NonNull
          @Override
          public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            CartItemsLayoutBinding itemBinding =
                CartItemsLayoutBinding.inflate(
                    LayoutInflater.from(parent.getContext()), parent, false);
            return new CartViewHolder(itemBinding);
          }
        };
    binding.cartList.setAdapter(adapter);
    adapter.startListening();
  }
}
