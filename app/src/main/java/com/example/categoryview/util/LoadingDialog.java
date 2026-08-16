package com.example.categoryview.util;

import android.app.ProgressDialog;
import android.content.Context;

/**
 * Thin wrapper around {@link ProgressDialog} so loading UX stays identical to the original screens.
 */
public final class LoadingDialog {

  private final ProgressDialog dialog;

  public LoadingDialog(Context context) {
    dialog = new ProgressDialog(context);
    dialog.setCanceledOnTouchOutside(false);
  }

  /**
   * Shows a blocking progress dialog with the given title and message.
   *
   * @param title dialog title
   * @param message dialog body
   */
  public void show(String title, String message) {
    dialog.setTitle(title);
    dialog.setMessage(message);
    dialog.show();
  }

  /** Dismisses the dialog if it is currently visible. */
  public void dismiss() {
    dialog.dismiss();
  }
}
