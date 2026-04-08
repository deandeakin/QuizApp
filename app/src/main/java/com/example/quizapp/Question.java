package com.example.quizapp;

// Class that represents a question in the quiz.
public class Question {

    private final String questionText;
    private final String option1;
    private final String option2;
    private final String option3;
    private final int correctAnswer;

    public Question(String questionText, String option1, String option2, String option3, int correctAnswer) {
        this.questionText = questionText;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOption1() {
        return option1;
    }

    public String getOption2() {
        return option2;
    }

    public String getOption3() {
        return option3;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}