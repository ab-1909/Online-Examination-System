package com.example.onlineexamsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView scoreText, messageText;
    Button retryBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        scoreText = findViewById(R.id.scoreText);
        messageText = findViewById(R.id.messageText);
        retryBtn = findViewById(R.id.retryBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        // ✅ Get score sent from ExamActivity
        Intent intent = getIntent();
        int score = intent.getIntExtra("score", 0);
        int total = intent.getIntExtra("total", 0);

        scoreText.setText("Your Score: " + score + " / " + total);

        if (score >= total * 0.6)
            messageText.setText("🎉 Excellent! You Passed.");
        else
            messageText.setText("😔 Try Again! Better Luck Next Time.");

        retryBtn.setOnClickListener(v -> {
            Intent i = new Intent(ResultActivity.this, ExamActivity.class);
            startActivity(i);
            finish();
        });

        logoutBtn.setOnClickListener(v -> {
            Intent i = new Intent(ResultActivity.this, LoginActivity.class);
            startActivity(i);
            finish();
        });
    }
}