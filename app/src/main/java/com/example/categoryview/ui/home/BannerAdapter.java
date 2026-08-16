package com.example.categoryview.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.categoryview.databinding.ItemBannerBinding;

/** Simple image pager used on the home screen in place of the unmaintained CarouselView library. */
public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

  private final int[] images;
  private final OnBannerClickListener clickListener;

  public interface OnBannerClickListener {
    void onBannerClick(int position);
  }

  public BannerAdapter(int[] images, OnBannerClickListener clickListener) {
    this.images = images;
    this.clickListener = clickListener;
  }

  @NonNull
  @Override
  public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    ItemBannerBinding binding =
        ItemBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
    return new BannerViewHolder(binding);
  }

  @Override
  public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
    holder.image.setImageResource(images[position]);
    holder.image.setOnClickListener(v -> clickListener.onBannerClick(position));
  }

  @Override
  public int getItemCount() {
    return images.length;
  }

  static final class BannerViewHolder extends RecyclerView.ViewHolder {
    final ImageView image;

    BannerViewHolder(ItemBannerBinding binding) {
      super(binding.getRoot());
      image = binding.bannerImage;
    }
  }
}
