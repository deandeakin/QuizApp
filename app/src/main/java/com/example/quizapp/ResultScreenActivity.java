package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class ResultScreenActivity extends AppCompatActivity {

    private TextView textResultName;
    private TextView textScore;
    private Button buttonNewQuiz;
    private Button buttonFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_screen);

        textResultName = findViewById(R.id.textResultName);
        textScore = findViewById(R.id.textScore);
        buttonNewQuiz = findViewById(R.id.buttonNewQuiz);
        buttonFinish = findViewById(R.id.buttonFinish);

        String userName = getIntent().getStringExtra("USER_NAME");
        int score = getIntent().getIntExtra("SCORE", 0);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);

        if (userName == null || userName.isEmpty()) {
            userName = "Player";
        }

        textResultName.setText("Congratulations " + userName + "!");
        textScore.setText(score + "/" + totalQuestions);

        String finalUserName = userName;

        buttonNewQuiz.setOnClickListener(v -> {
            Toast.makeText(this, "Starting a new quiz", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ResultScreenActivity.this, MainActivity.class);
            intent.putExtra("USER_NAME", finalUserName);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        buttonFinish.setOnClickListener(v -> {
            Toast.makeText(this, "Quiz finished", Toast.LENGTH_SHORT).show();
            finishAffinity(); // Close all activities
        });
    }
}
