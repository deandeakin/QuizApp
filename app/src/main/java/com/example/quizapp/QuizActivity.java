package com.example.quizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class QuizActivity extends AppCompatActivity {

    private TextView textProgress;
    private TextView textWelcome;
    private TextView textQuestionTitle;
    private TextView textQuestion;

    private ProgressBar progressBar;

    private Button buttonAnswer1;
    private Button buttonAnswer2;
    private Button buttonAnswer3;
    private Button buttonSubmit;

    private ArrayList<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int selectedAnswer = 0;
    private boolean hasSubmitted = false;

    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        textProgress = findViewById(R.id.textProgress);
        textWelcome = findViewById(R.id.textWelcome);
        textQuestionTitle = findViewById(R.id.textQuestionTitle);
        textQuestion = findViewById(R.id.textQuestion);

        progressBar = findViewById(R.id.progressBar);

        buttonAnswer1 = findViewById(R.id.buttonAnswer1);
        buttonAnswer2 = findViewById(R.id.buttonAnswer2);
        buttonAnswer3 = findViewById(R.id.buttonAnswer3);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        userName = getIntent().getStringExtra("USER_NAME");
        if (userName == null || userName.isEmpty()) {
            userName = "Player";
        }

        textWelcome.setText("Welcome " + userName + "!");

        questions = new ArrayList<>();

        // Loads static quiz questions.
        loadQuestions();

        progressBar.setMax(questions.size());

        // Displays the current question and resets UI state.
        displayQuestion();

        buttonAnswer1.setOnClickListener(v -> selectAnswer(1));
        buttonAnswer2.setOnClickListener(v -> selectAnswer(2));
        buttonAnswer3.setOnClickListener(v -> selectAnswer(3));

        buttonSubmit.setOnClickListener(v -> {
            if (!hasSubmitted) {
                submitAnswer();
            } else {
                moveToNext();
            }
        });
    }

    // Function to load questions using the Question class.
    private void loadQuestions() {
        questions.add(new Question(
                "Which actor recommended Hugh Jackman for the role of Wolverine, launching him into stardom?",
                "Christian Bale",
                "Russell Crowe",
                "Tom Cruise",
                2
        ));

        questions.add(new Question(
                "What is the highest grossing horror film of all time?",
                "IT (2017)",
                "The Exorcist (1973)",
                "The Nun (2018)",
                1
        ));

        questions.add(new Question(
                "Which film includes the quote 'I am your father'?",
                "Star Trek",
                "The Matrix",
                "Star Wars: The Empire Strikes Back",
                3
        ));

        questions.add(new Question(
                "What was the first feature film to be fully computer animated?",
                "Antz",
                "Toy Story",
                "Shrek",
                2
        ));

        questions.add(new Question(
                "In the movie The Matrix, what is Neo's real name?",
                "Lenny Williams",
                "Thomas Anderson",
                "Paul Atreides",
                2
        ));
    }

    // Function to display the current question
    private void displayQuestion() {
        Question currentQuestion = questions.get(currentQuestionIndex);

        textQuestionTitle.setText("Movie Trivia - Question " + (currentQuestionIndex + 1));
        textQuestion.setText(currentQuestion.getQuestionText());

        buttonAnswer1.setText(currentQuestion.getOption1());
        buttonAnswer2.setText(currentQuestion.getOption2());
        buttonAnswer3.setText(currentQuestion.getOption3());

        textProgress.setText((currentQuestionIndex + 1) + "/" + questions.size());
        progressBar.setProgress(currentQuestionIndex + 1);

        selectedAnswer = 0;
        hasSubmitted = false;

        buttonSubmit.setEnabled(true);
        buttonSubmit.setText("Submit");

        resetAnswerButtons();
        enableAnswerButtons(true);
    }

    // Function to handle user selecting an answer
    private void selectAnswer(int answerNumber) {
        if (hasSubmitted) {
            return;
        }

        selectedAnswer = answerNumber;
        resetAnswerButtons();
        highlightSelectedAnswer(answerNumber);
    }

    // Function to highlight the selected answer.
    private void highlightSelectedAnswer(int answerNumber) {
        int selectedColour = Color.parseColor("#D9D9D9");

        if (answerNumber == 1) {
            buttonAnswer1.setBackgroundTintList(android.content.res.ColorStateList.valueOf(selectedColour));
        } else if (answerNumber == 2) {
            buttonAnswer2.setBackgroundTintList(android.content.res.ColorStateList.valueOf(selectedColour));
        } else if (answerNumber == 3) {
            buttonAnswer3.setBackgroundTintList(android.content.res.ColorStateList.valueOf(selectedColour));
        }
    }

    // Function to handle user submitting their answer.
    private void submitAnswer() {
        if (hasSubmitted) {
            Toast.makeText(this, "You have already submitted this question", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedAnswer == 0) {
            Toast.makeText(this, "Please select an answer before submitting", Toast.LENGTH_SHORT).show();
            return;
        }

        hasSubmitted = true;
        buttonSubmit.setEnabled(true);
        enableAnswerButtons(false);
        buttonSubmit.setText("Next");

        Question currentQuestion = questions.get(currentQuestionIndex);
        int correctAnswer = currentQuestion.getCorrectAnswer();

        if (selectedAnswer == correctAnswer) {
            score++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Incorrect!", Toast.LENGTH_SHORT).show();
        }

        showFeedback(correctAnswer, selectedAnswer);
    }

    // Function to show the feedback for the answer. Colour changes based on correctness.
    private void showFeedback(int correctAnswer, int selectedAnswer) {
        int correctColour = Color.parseColor("#4CAF55");
        int incorrectColour = Color.parseColor("#F44330");

        if (correctAnswer == 1) {
            buttonAnswer1.setBackgroundTintList(android.content.res.ColorStateList.valueOf(correctColour));
        } else if (correctAnswer == 2) {
            buttonAnswer2.setBackgroundTintList(android.content.res.ColorStateList.valueOf(correctColour));
        } else if (correctAnswer == 3) {
            buttonAnswer3.setBackgroundTintList(android.content.res.ColorStateList.valueOf(correctColour));
        }

        if (selectedAnswer != correctAnswer) {
            if (selectedAnswer == 1) {
                buttonAnswer1.setBackgroundTintList(android.content.res.ColorStateList.valueOf(incorrectColour));
            } else if (selectedAnswer == 2) {
                buttonAnswer2.setBackgroundTintList(android.content.res.ColorStateList.valueOf(incorrectColour));
            } else if (selectedAnswer == 3) {
                buttonAnswer3.setBackgroundTintList(android.content.res.ColorStateList.valueOf(incorrectColour));
            }
        }
    }

    // Function to go to the next question.
    private void moveToNext() {
        if (!hasSubmitted) {
            Toast.makeText(this, "Please submit your answer first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentQuestionIndex < questions.size() - 1) {
            currentQuestionIndex++;
            displayQuestion();
        } else {
            Intent intent = new Intent(QuizActivity.this, ResultScreenActivity.class);
            intent.putExtra("USER_NAME", userName);
            intent.putExtra("SCORE", score);
            intent.putExtra("TOTAL_QUESTIONS", questions.size());
            startActivity(intent);
            finish();
        }
    }

    // Function to reset the answer buttons to default colours.
    private void resetAnswerButtons() {
        int defaultColour = Color.parseColor("#FFFFFF");

        buttonAnswer1.setBackgroundTintList(android.content.res.ColorStateList.valueOf(defaultColour));
        buttonAnswer2.setBackgroundTintList(android.content.res.ColorStateList.valueOf(defaultColour));
        buttonAnswer3.setBackgroundTintList(android.content.res.ColorStateList.valueOf(defaultColour));

        buttonAnswer1.setTextColor(Color.BLACK);
        buttonAnswer2.setTextColor(Color.BLACK);
        buttonAnswer3.setTextColor(Color.BLACK);
    }

    // Function to enable answer buttons.
    private void enableAnswerButtons(boolean enabled) {
        buttonAnswer1.setEnabled(enabled);
        buttonAnswer2.setEnabled(enabled);
        buttonAnswer3.setEnabled(enabled);
    }
}
