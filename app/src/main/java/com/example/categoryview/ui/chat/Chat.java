package com.example.categoryview.ui.chat;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.example.categoryview.config.AppConfig;
import com.example.categoryview.data.firebase.FirebasePaths;
import com.example.categoryview.databinding.ChatactivityBinding;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** Per-item chat thread stored under Messages/{item_no}. */
public class Chat extends AppCompatActivity {

  private ChatactivityBinding binding;
  private DatabaseReference root;
  private String tempKey;
  private long messageCounter;
  private String chatMsg;
  private String chatUserName;

  @Override
  protected void onCreate(@Nullable Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ChatactivityBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    String userName = getIntent().getExtras().get(AppConfig.EXTRA_USER_NAME).toString();
    String itemNo = getIntent().getExtras().get(AppConfig.EXTRA_ITEM_NO).toString();
    setTitle(" ITEM - " + itemNo);

    root = FirebasePaths.messages().child(itemNo);

    binding.btnSend.setOnClickListener(
        view -> {
          Map<String, Object> map = new HashMap<>();
          tempKey = root.push().getKey();
          root.updateChildren(map);

          DatabaseReference messageRoot = root.child(tempKey);
          Map<String, Object> map2 = new HashMap<>();
          map2.put(AppConfig.FIELD_CHAT_NAME, userName);
          map2.put(AppConfig.FIELD_MSG, binding.editTypeText.getText().toString());
          messageRoot.updateChildren(map2);
          binding.editTypeText.setText("");
        });

    root.addChildEventListener(
        new ChildEventListener() {
          @Override
          public void onChildAdded(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {
            appendChatConversation(dataSnapshot);
          }

          @Override
          public void onChildChanged(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {
            appendChatConversation(dataSnapshot);
          }

          @Override
          public void onChildRemoved(@NonNull DataSnapshot dataSnapshot) {}

          @Override
          public void onChildMoved(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {}

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });

    root.addValueEventListener(
        new ValueEventListener() {
          @Override
          public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
            messageCounter = dataSnapshot.getChildrenCount();
          }

          @Override
          public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
  }

  private void appendChatConversation(DataSnapshot dataSnapshot) {
    Iterator<DataSnapshot> iterator = dataSnapshot.getChildren().iterator();
    while (iterator.hasNext()) {
      chatMsg = (String) iterator.next().getValue();
      chatUserName = (String) iterator.next().getValue();
      binding.textViewConvo.append(chatUserName + " : " + chatMsg + "\n");
      --messageCounter;
    }
    if (messageCounter == 1) {
      System.out.println("Last Message is " + chatMsg);
    }
  }
}
