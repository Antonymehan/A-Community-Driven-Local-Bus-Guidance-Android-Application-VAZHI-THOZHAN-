package com.vazhithozhan;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.FrameLayout;

public class ChatActivity extends AppCompatActivity {

    private LinearLayout chatContainer;
    private ScrollView scrollView;
    private EditText etMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        scrollView     = findViewById(R.id.scrollView);
        chatContainer  = findViewById(R.id.chatContainer);
        etMessage      = findViewById(R.id.etMessage);

        ImageButton btnSend = findViewById(R.id.btnSend);
        ImageButton btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        btnSend.setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!TextUtils.isEmpty(text)) {
                addUserMessage(text);
                etMessage.setText("");
                // Echo a mock reply
                addBotMessage("Thank you for your feedback! 🙏");
            }
        });

        // Seed with the demo messages shown in Figma
        addBotMessage("Tell us your Experience");
        addUserMessage("Bus timings are Accurate 👍");
        addBotMessage("Yes i do feel the same, the app is very useful ✔️");
    }

    private void addUserMessage(String text) {
        TextView tv = buildBubble(text, true);
        chatContainer.addView(tv);
        scrollToBottom();
    }

    private void addBotMessage(String text) {
        TextView tv = buildBubble(text, false);
        chatContainer.addView(tv);
        scrollToBottom();
    }

    private TextView buildBubble(String text, boolean isUser) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(13f);
        tv.setPadding(dp(12), dp(8), dp(12), dp(8));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(dp(8), dp(6), dp(8), dp(6));
        params.weight = 0;

        if (isUser) {
            tv.setTextColor(Color.WHITE);
            tv.setBackgroundResource(R.drawable.bg_chat_bubble_user);
            params.gravity = Gravity.END;
        } else {
            tv.setTextColor(Color.BLACK);
            tv.setBackgroundResource(R.drawable.bg_chat_bubble_bot);
            params.gravity = Gravity.START;
        }

        tv.setLayoutParams(params);
        return tv;
    }

    private void scrollToBottom() {
        scrollView.post(() -> scrollView.fullScroll(View.FOCUS_DOWN));
    }

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }
}
