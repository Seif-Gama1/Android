package com.example.explciitintent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView resultText;
    Button backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        resultText = findViewById(R.id.resultText);
        backBtn = findViewById(R.id.backBtn);

        Intent intent = getIntent();

        String name = intent.getStringExtra("username");

        if (name == null || name.isEmpty()) {
            name = "User";
        }

        backBtn.setOnClickListener(v -> {
            finish();
        });

        resultText.setText("Hello " + name + "!");
    }
}