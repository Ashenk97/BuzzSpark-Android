package com.example.categoryview.ui.chat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.R;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ActivityChatHomeBinding;
import com.example.categoryview.ui.catalog.ProductDetailView;
import com.example.categoryview.util.Toasts;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/** Lists chat threads under Messages and creates new item rooms. */
public class ChatHome extends AppCompatActivity {

  private final ArrayList<String> listOfItems = new ArrayList<>();
  private final DatabaseReference root = FirebasePaths.messages();
  private ArrayAdapter<String> arrayAdapter;
  private String name;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    ActivityChatHomeBinding binding = ActivityChatHomeBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listOfItems);
    binding.itemListView.setAdapter(arrayAdapter);
    requestUserName();

    binding.btnCreate.setOnClickListener(
        view -> {
          Map<String, Object> map = new HashMap<>();
          map.put(binding.EditAddItem.getText().toString(), "");
          root.updateChildren(map);
          binding.EditAddItem.setText("");
        });

    root.addValueEventListener(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            Set<String> set = new HashSet<>();
            Iterator<DataSnapshot> iterator = dataSnapshot.getChildren().iterator();
            while (iterator.hasNext()) {
              set.add(iterator.next().getKey());
            }
            listOfItems.clear();
            listOfItems.addAll(set);
            arrayAdapter.notifyDataSetChanged();
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });

    binding.itemListView.setOnItemClickListener(
        (adapterView, view, i, l) -> {
          Intent intent = new Intent(getApplicationContext(), Chat.class);
          intent.putExtra(AppConfig.EXTRA_ITEM_NO, ((TextView) view).getText().toString());
          intent.putExtra(AppConfig.EXTRA_USER_NAME, name);
          startActivity(intent);
        });

    binding.itemListView.setOnItemLongClickListener(
        (adapterView, view, i, l) -> {
          int dltItem = i;
          new AlertDialog.Builder(ChatHome.this)
              .setIcon(R.drawable.deletebin)
              .setTitle("This will delete the entire chat list")
              .setMessage("Are you sure to proceed?")
              .setPositiveButton(
                  "YES",
                  (dialogInterface, which) -> {
                    listOfItems.remove(dltItem);
                    arrayAdapter.notifyDataSetChanged();
                    root.removeValue();
                    Toasts.shortMessage(ChatHome.this, "CHAT LIST DELETED SUCCESSFULLY");
                  })
              .setNegativeButton("NO", null)
              .show();
          return true;
        });
  }

  private void requestUserName() {
    AlertDialog.Builder builder = new AlertDialog.Builder(this);
    builder.setTitle("Enter Name: ");
    EditText inputField = new EditText(this);
    builder.setView(inputField);
    builder.setPositiveButton(
        "OK",
        (dialogInterface, i) -> {
          name = inputField.getText().toString();
          if (name.equals("")) {
            Toasts.shortMessage(ChatHome.this, "Enter Valid Name");
            requestUserName();
          } else {
            Toasts.shortMessage(getApplicationContext(), "WELCOME " + name);
          }
        });
    builder.setNegativeButton(
        "Cancel",
        (dialogInterface, i) -> {
          dialogInterface.cancel();
          startActivity(new Intent(ChatHome.this, ProductDetailView.class));
        });
    builder.show();
  }
}
