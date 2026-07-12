package com.example.explciitintent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameEdit;
    Button openBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nameEdit = findViewById(R.id.nameEdit);
        openBtn = findViewById(R.id.openBtn);

        openBtn.setOnClickListener(v -> {

            String name = nameEdit.getText().toString();

            Intent intent = new Intent(MainActivity.this,
                    SecondActivity.class);

            intent.putExtra("username", name);

            startActivity(intent);

        });
    }
}