package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    private EditText editTextName;
    private Button buttonStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements
        editTextName = findViewById(R.id.editTextName);
        buttonStart = findViewById(R.id.buttonStart);

        // If returning from ResultActivity, restore name
        String returnedName = getIntent().getStringExtra("USER_NAME");
        if (returnedName != null) {
            editTextName.setText(returnedName);
        }

        // Start button logic
        buttonStart.setOnClickListener(v -> {

            String name = editTextName.getText().toString().trim();

            // Validate name
            if (name.isEmpty()) {
                editTextName.setError("Please enter your name");

                Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            // Go to QuizActivity
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("USER_NAME", name);
            startActivity(intent);
        });
    }
}