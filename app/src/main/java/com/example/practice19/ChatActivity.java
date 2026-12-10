package com.example.practice19;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    public static final String EXTRA_TARGET_USER_ID = "targetUserId";

    private RecyclerView messagesRecyclerView;
    private EditText messageEditText;
    private Button sendButton;

    private final List<Message> messages = new ArrayList<>();
    private MessageAdapter adapter;
    private DatabaseReference chatRef;
    private ValueEventListener messagesListener;
    private String currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        currentUserId = getCurrentUserId();

        // Единая ветка "general" для всех пользователей и устройств
        chatRef = FirebaseDatabase.getInstance()
                .getReference("chats")
                .child("general");

        messagesRecyclerView = findViewById(R.id.messagesRecyclerView);
        messageEditText = findViewById(R.id.messageEditText);
        sendButton = findViewById(R.id.sendButton);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);
        messagesRecyclerView.setLayoutManager(layoutManager);

        adapter = new MessageAdapter(messages);
        messagesRecyclerView.setAdapter(adapter);

        sendButton.setOnClickListener(v -> sendMessage());
        listenForMessages();
    }

    private String getCurrentUserId() {
        try {
            Object rawId = UserStaticInfo.profileId;
            if (rawId != null && !String.valueOf(rawId).trim().isEmpty()) {
                return String.valueOf(rawId).trim();
            }
        } catch (Exception ignored) {
        }
        return "anonymous_user";
    }

    private void sendMessage() {
        String text = messageEditText.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            Toast.makeText(this, "Введите текст сообщения", Toast.LENGTH_SHORT).show();
            return;
        }

        DatabaseReference newMsgRef = chatRef.push();
        String msgId = newMsgRef.getKey();
        long now = System.currentTimeMillis();

        Message message = new Message(msgId, currentUserId, text, now);
        newMsgRef.setValue(message)
                .addOnSuccessListener(unused -> messageEditText.setText(""))
                .addOnFailureListener(e -> Toast.makeText(
                        ChatActivity.this,
                        "Ошибка отправки: " + e.getMessage(),
                        Toast.LENGTH_SHORT
                ).show());
    }

    private void listenForMessages() {
        messagesListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messages.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Message msg = child.getValue(Message.class);
                    if (msg != null) {
                        messages.add(msg);
                    }
                }
                adapter.notifyDataSetChanged();
                if (!messages.isEmpty()) {
                    messagesRecyclerView.scrollToPosition(messages.size() - 1);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(
                        ChatActivity.this,
                        "Ошибка чтения чата: " + error.getMessage(),
                        Toast.LENGTH_SHORT
                ).show();
            }
        };
        chatRef.addValueEventListener(messagesListener);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (chatRef != null && messagesListener != null) {
            chatRef.removeEventListener(messagesListener);
        }
    }
}