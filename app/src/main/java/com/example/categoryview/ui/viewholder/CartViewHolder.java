package com.example.categoryview.ui.viewholder;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.categoryview.databinding.CartItemsLayoutBinding;
import com.example.categoryview.ui.common.ItemClickListener;

/** View holder for cart line items. */
public class CartViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

  public final CartItemsLayoutBinding binding;
  private ItemClickListener itemClickListener;

  public CartViewHolder(@NonNull CartItemsLayoutBinding binding) {
    super(binding.getRoot());
    this.binding = binding;
  }

  @Override
  public void onClick(View view) {
    itemClickListener.onClick(view, getBindingAdapterPosition(), false);
  }

  public void setItemClickListener(ItemClickListener itemClickListener) {
    this.itemClickListener = itemClickListener;
  }
}
