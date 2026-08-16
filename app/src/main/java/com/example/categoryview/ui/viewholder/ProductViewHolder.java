package com.example.categoryview.ui.viewholder;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.categoryview.databinding.ActivityProductViewBinding;
import com.example.categoryview.ui.common.ItemClickListener;

/** View holder for product cards in catalog and search lists. */
public class ProductViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

  public final ActivityProductViewBinding binding;
  public ItemClickListener listener;

  public ProductViewHolder(@NonNull ActivityProductViewBinding binding) {
    super(binding.getRoot());
    this.binding = binding;
  }

  public void setItemClickListener(ItemClickListener listener) {
    this.listener = listener;
  }

  @Override
  public void onClick(View view) {
    listener.onClick(view, getBindingAdapterPosition(), false);
  }
}
