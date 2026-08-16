package com.example.categoryview.ui.common;

import android.view.View;

/** Click contract used by RecyclerView holders. */
public interface ItemClickListener {

  void onClick(View view, int position, boolean isLongClick);
}
